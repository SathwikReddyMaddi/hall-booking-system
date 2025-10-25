package com.hallbooking.system.service;

import com.hallbooking.system.dto.SearchRequest;
import com.hallbooking.system.entity.FunctionHall;
import com.hallbooking.system.repository.FunctionHallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class FunctionHallService {

    @Autowired
    private FunctionHallRepository functionHallRepository;

    public List<FunctionHall> getAllHalls() {
        return functionHallRepository.findByAvailableTrue();
    }

    public Optional<FunctionHall> getHallById(Long id) {
        return functionHallRepository.findById(id);
    }

    public List<FunctionHall> searchHalls(SearchRequest searchRequest) {
        // If no date range is selected, show all available halls with filters
        if (searchRequest.getStartDate() == null || searchRequest.getEndDate() == null) {
            return functionHallRepository.findByAvailableTrue().stream()
                    .filter(hall ->
                            (searchRequest.getCity() == null ||
                                    hall.getCity().toLowerCase().contains(searchRequest.getCity().toLowerCase())) &&
                                    (searchRequest.getMinCapacity() == null ||
                                            hall.getCapacity() >= searchRequest.getMinCapacity()) &&
                                    (searchRequest.getHasAC() == null ||
                                            hall.getHasAC() == searchRequest.getHasAC())
                    )
                    .toList();
        }

        // Calculate buffer times (1 hour before and after)
        LocalTime bufferStartTime = searchRequest.getStartTime().minusHours(1);
        LocalTime bufferEndTime = searchRequest.getEndTime().plusHours(1);

        return functionHallRepository.findAvailableHallsWithDateTimeRange(
                searchRequest.getStartDate(),
                searchRequest.getEndDate(),
                bufferStartTime,
                bufferEndTime,
                searchRequest.getCity(),
                searchRequest.getMinCapacity(),
                searchRequest.getHasAC()
        );
    }

    public FunctionHall saveHall(FunctionHall hall) {
        return functionHallRepository.save(hall);
    }

    public void deleteHall(Long id) {
        functionHallRepository.deleteById(id);
    }
}