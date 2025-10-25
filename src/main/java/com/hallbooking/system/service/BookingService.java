package com.hallbooking.system.service;

import com.hallbooking.system.dto.*;
import com.hallbooking.system.entity.*;
import com.hallbooking.system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FunctionHallRepository functionHallRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FoodServiceRepository foodServiceRepository;

    @Autowired
    private TransportServiceRepository transportServiceRepository;

    @Transactional
    public BookingResponse createBooking(BookingRequest bookingRequest, String userEmail) {
        // Find user
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Find hall
        FunctionHall hall = functionHallRepository.findById(bookingRequest.getHallId())
                .orElseThrow(() -> new RuntimeException("Hall not found"));

        // Calculate buffer times (1 hour before and after)
        LocalTime bufferStartTime = bookingRequest.getStartTime().minusHours(1);
        LocalTime bufferEndTime = bookingRequest.getEndTime().plusHours(1);

        // Check for conflicting bookings with buffer
        boolean hasConflict = bookingRepository.existsConflictingBooking(
                hall.getId(),
                bookingRequest.getEventStartDate(),
                bookingRequest.getEventEndDate(),
                bufferStartTime,
                bufferEndTime
        );

        if (hasConflict) {
            throw new RuntimeException("Hall is already booked for the selected date/time range (including buffer time)");
        }

        // Calculate total hours
        long totalMinutes = Duration.between(bookingRequest.getStartTime(), bookingRequest.getEndTime()).toMinutes();
        int totalHours = (int) Math.ceil(totalMinutes / 60.0);

        // Calculate hall price based on hour blocks
        Double hallPrice = calculateHallPrice(hall, totalHours);

        // Calculate additional services prices
        Double foodServicesPrice = calculateFoodServicesPrice(bookingRequest.getFoodServices(), bookingRequest.getNumberOfGuests());
        Double transportPrice = calculateTransportPrice(bookingRequest.getTransportService());

        // Calculate total amount
        Double totalAmount = hallPrice + foodServicesPrice + transportPrice;

        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setHall(hall);
        booking.setEventStartDate(bookingRequest.getEventStartDate());
        booking.setEventEndDate(bookingRequest.getEventEndDate());
        booking.setStartTime(bookingRequest.getStartTime());
        booking.setEndTime(bookingRequest.getEndTime());
        booking.setTotalHours(totalHours);
        booking.setBookingDate(LocalDate.now());
        booking.setNumberOfGuests(bookingRequest.getNumberOfGuests());
        booking.setSpecialRequirements(bookingRequest.getSpecialRequirements());
        booking.setHallPrice(hallPrice);
        booking.setTotalAmount(totalAmount);
        booking.setStatus(BookingStatus.CONFIRMED);

        Booking savedBooking = bookingRepository.save(booking);

        // Save food services
        if (bookingRequest.getFoodServices() != null) {
            for (FoodServiceRequest foodServiceRequest : bookingRequest.getFoodServices()) {
                FoodService foodService = new FoodService();
                foodService.setBooking(savedBooking);
                foodService.setServiceType(foodServiceRequest.getServiceType());
                foodService.setPricePerPerson(foodServiceRequest.getPricePerPerson());
                foodServiceRepository.save(foodService);
            }
        }

        // Save transport service
        if (bookingRequest.getTransportService() != null) {
            TransportServiceRequest transportRequest = bookingRequest.getTransportService();
            int totalVehiclesNeeded = (int) Math.ceil((double) bookingRequest.getNumberOfGuests() / transportRequest.getSeatsPerVehicle());

            TransportService transportService = new TransportService();
            transportService.setBooking(savedBooking);
            transportService.setVehicleType(transportRequest.getVehicleType());
            transportService.setSeatsPerVehicle(transportRequest.getSeatsPerVehicle());
            transportService.setPricePerTrip(transportRequest.getPricePerTrip());
            transportService.setNumberOfTrips(transportRequest.getNumberOfTrips());
            transportService.setTotalVehiclesNeeded(totalVehiclesNeeded);
            transportServiceRepository.save(transportService);
        }

        return convertToResponse(savedBooking);
    }

    private Double calculateHallPrice(FunctionHall hall, int totalHours) {
        if (totalHours <= 3) {
            return hall.getPrice3Hours();
        } else if (totalHours <= 4) {
            return hall.getPrice4Hours();
        } else if (totalHours <= 6) {
            return hall.getPrice6Hours();
        } else if (totalHours <= 8) {
            return hall.getPrice8Hours();
        } else {
            // For more than 8 hours, charge daily rate + hourly rate for extra hours
            double extraHours = totalHours - 8;
            double extraCharge = extraHours * (hall.getBasePricePerDay() / 8) * 1.5; // 50% premium for extra hours
            return hall.getPrice8Hours() + extraCharge;
        }
    }

    private Double calculateFoodServicesPrice(List<FoodServiceRequest> foodServices, Integer numberOfGuests) {
        if (foodServices == null || foodServices.isEmpty()) {
            return 0.0;
        }

        return foodServices.stream()
                .mapToDouble(foodService -> foodService.getPricePerPerson() * numberOfGuests)
                .sum();
    }

    private Double calculateTransportPrice(TransportServiceRequest transportService) {
        if (transportService == null) {
            return 0.0;
        }

        return transportService.getPricePerTrip() * transportService.getNumberOfTrips();
    }

    public List<BookingResponse> getUserBookings(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Booking> bookings = bookingRepository.findByUserOrderByCreatedAtDesc(user);

        return bookings.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public Optional<BookingResponse> getBookingById(Long bookingId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Booking> booking = bookingRepository.findById(bookingId);

        if (booking.isPresent() && booking.get().getUser().getId().equals(user.getId())) {
            return Optional.of(convertToResponse(booking.get()));
        }

        return Optional.empty();
    }

    public boolean cancelBooking(Long bookingId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Booking> booking = bookingRepository.findById(bookingId);

        if (booking.isPresent() && booking.get().getUser().getId().equals(user.getId())) {
            Booking existingBooking = booking.get();
            existingBooking.setStatus(BookingStatus.CANCELLED);
            bookingRepository.save(existingBooking);
            return true;
        }

        return false;
    }

    private BookingResponse convertToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setHallId(booking.getHall().getId());
        response.setHallName(booking.getHall().getName());
        response.setHallAddress(booking.getHall().getAddress() + ", " + booking.getHall().getCity());
        response.setEventStartDate(booking.getEventStartDate());
        response.setEventEndDate(booking.getEventEndDate());
        response.setStartTime(booking.getStartTime());
        response.setEndTime(booking.getEndTime());
        response.setTotalHours(booking.getTotalHours());
        response.setBookingDate(booking.getBookingDate());
        response.setNumberOfGuests(booking.getNumberOfGuests());
        response.setSpecialRequirements(booking.getSpecialRequirements());
        response.setHallPrice(booking.getHallPrice());
        response.setTotalAmount(booking.getTotalAmount());
        response.setStatus(booking.getStatus().name());
        response.setCreatedAt(booking.getCreatedAt());

        // Convert food services
        if (booking.getFoodServices() != null && !booking.getFoodServices().isEmpty()) {
            List<FoodServiceResponse> foodServices = booking.getFoodServices().stream()
                    .map(this::convertFoodServiceToResponse)
                    .collect(Collectors.toList());
            response.setFoodServices(foodServices);
        }

        // Convert transport service
        if (booking.getTransportServices() != null && !booking.getTransportServices().isEmpty()) {
            TransportService transportService = booking.getTransportServices().get(0); // Assuming one transport service per booking
            response.setTransportService(convertTransportServiceToResponse(transportService));
        }

        return response;
    }

    private FoodServiceResponse convertFoodServiceToResponse(FoodService foodService) {
        FoodServiceResponse response = new FoodServiceResponse();
        response.setServiceType(foodService.getServiceType());
        response.setPricePerPerson(foodService.getPricePerPerson());
        // Calculate total price for this food service
        if (foodService.getBooking() != null && foodService.getBooking().getNumberOfGuests() != null) {
            response.setTotalPrice(foodService.getPricePerPerson() * foodService.getBooking().getNumberOfGuests());
        }
        return response;
    }

    private TransportServiceResponse convertTransportServiceToResponse(TransportService transportService) {
        TransportServiceResponse response = new TransportServiceResponse();
        response.setVehicleType(transportService.getVehicleType());
        response.setSeatsPerVehicle(transportService.getSeatsPerVehicle());
        response.setPricePerTrip(transportService.getPricePerTrip());
        response.setNumberOfTrips(transportService.getNumberOfTrips());
        response.setTotalVehiclesNeeded(transportService.getTotalVehiclesNeeded());
        response.setTotalPrice(transportService.getPricePerTrip() * transportService.getNumberOfTrips());
        return response;
    }
}