package com.hallbooking.system.config;

import com.hallbooking.system.entity.ERole;
import com.hallbooking.system.entity.FunctionHall;
import com.hallbooking.system.entity.Role;
import com.hallbooking.system.entity.User;
import com.hallbooking.system.repository.FunctionHallRepository;
import com.hallbooking.system.repository.RoleRepository;
import com.hallbooking.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FunctionHallRepository functionHallRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize roles
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName(ERole.ROLE_ADMIN);
            roleRepository.save(adminRole);

            Role userRole = new Role();
            userRole.setName(ERole.ROLE_USER);
            roleRepository.save(userRole);
        }

        // Initialize admin user
        if (userRepository.findByEmail("admin@hallbooking.com").isEmpty()) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@hallbooking.com");
            admin.setPassword(encoder.encode("admin123"));
            admin.setPhone("1234567890");

            Set<Role> roles = new HashSet<>();
            Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));
            roles.add(adminRole);
            admin.setRoles(roles);

            userRepository.save(admin);
        }

        // Initialize 10 sample function halls with new pricing structure
        if (functionHallRepository.count() == 0) {
            // Hall 1
            FunctionHall hall1 = new FunctionHall();
            hall1.setName("Grand Palace");
            hall1.setAddress("123 Main Street");
            hall1.setCity("City Center");
            hall1.setCapacity(500);
            hall1.setDescription("A luxurious hall perfect for weddings and corporate events");
            hall1.setBasePricePerDay(50000.0);
            hall1.setPrice3Hours(15000.0);
            hall1.setPrice4Hours(20000.0);
            hall1.setPrice6Hours(30000.0);
            hall1.setPrice8Hours(40000.0);
            hall1.setHasAC(true);
            hall1.setHasParking(true);
            hall1.setHasCatering(true);
            hall1.setHasTransport(true);
            hall1.setHasFood(true);
            hall1.setHasDecoration(true);
            hall1.setImageUrl("/images/hall1.jpg");
            hall1.setLatitude(17.3850);
            hall1.setLongitude(78.4867);
            hall1.setAvailable(true);

            // Hall 2
            FunctionHall hall2 = new FunctionHall();
            hall2.setName("Royal Convention Center");
            hall2.setAddress("456 Oak Avenue");
            hall2.setCity("Downtown");
            hall2.setCapacity(300);
            hall2.setDescription("Modern convention center with state-of-the-art facilities");
            hall2.setBasePricePerDay(35000.0);
            hall2.setPrice3Hours(10000.0);
            hall2.setPrice4Hours(14000.0);
            hall2.setPrice6Hours(21000.0);
            hall2.setPrice8Hours(28000.0);
            hall2.setHasAC(true);
            hall2.setHasParking(true);
            hall2.setHasCatering(false);
            hall2.setHasTransport(false);
            hall2.setHasFood(true);
            hall2.setHasDecoration(false);
            hall2.setImageUrl("/images/hall2.jpg");
            hall2.setLatitude(17.4500);
            hall2.setLongitude(78.3800);
            hall2.setAvailable(true);

            // Hall 3
            FunctionHall hall3 = new FunctionHall();
            hall3.setName("Green Garden Hall");
            hall3.setAddress("789 Park Road");
            hall3.setCity("Suburbia");
            hall3.setCapacity(200);
            hall3.setDescription("Beautiful garden hall with natural surroundings");
            hall3.setBasePricePerDay(25000.0);
            hall3.setPrice3Hours(8000.0);
            hall3.setPrice4Hours(10000.0);
            hall3.setPrice6Hours(15000.0);
            hall3.setPrice8Hours(20000.0);
            hall3.setHasAC(false);
            hall3.setHasParking(true);
            hall3.setHasCatering(true);
            hall3.setHasTransport(true);
            hall3.setHasFood(false);
            hall3.setHasDecoration(true);
            hall3.setImageUrl("/images/hall3.jpg");
            hall3.setLatitude(17.3600);
            hall3.setLongitude(78.5200);
            hall3.setAvailable(true);

            // Hall 4
            FunctionHall hall4 = new FunctionHall();
            hall4.setName("Elite Banquet Hall");
            hall4.setAddress("321 Elite Street");
            hall4.setCity("Business District");
            hall4.setCapacity(400);
            hall4.setDescription("Premium banquet hall for corporate events and parties");
            hall4.setBasePricePerDay(45000.0);
            hall4.setPrice3Hours(12000.0);
            hall4.setPrice4Hours(18000.0);
            hall4.setPrice6Hours(27000.0);
            hall4.setPrice8Hours(36000.0);
            hall4.setHasAC(true);
            hall4.setHasParking(true);
            hall4.setHasCatering(true);
            hall4.setHasTransport(true);
            hall4.setHasFood(true);
            hall4.setHasDecoration(true);
            hall4.setImageUrl("/images/hall4.jpg");
            hall4.setLatitude(17.4200);
            hall4.setLongitude(78.4500);
            hall4.setAvailable(true);

            // Hall 5
            FunctionHall hall5 = new FunctionHall();
            hall5.setName("Sunrise Wedding Hall");
            hall5.setAddress("654 Wedding Lane");
            hall5.setCity("Residential Area");
            hall5.setCapacity(250);
            hall5.setDescription("Perfect venue for weddings and family functions");
            hall5.setBasePricePerDay(30000.0);
            hall5.setPrice3Hours(9000.0);
            hall5.setPrice4Hours(12000.0);
            hall5.setPrice6Hours(18000.0);
            hall5.setPrice8Hours(24000.0);
            hall5.setHasAC(true);
            hall5.setHasParking(true);
            hall5.setHasCatering(true);
            hall5.setHasTransport(false);
            hall5.setHasFood(true);
            hall5.setHasDecoration(true);
            hall5.setImageUrl("/images/hall5.jpg");
            hall5.setLatitude(17.3800);
            hall5.setLongitude(78.4900);
            hall5.setAvailable(true);

            // Hall 6
            FunctionHall hall6 = new FunctionHall();
            hall6.setName("City View Convention");
            hall6.setAddress("987 Skyline Road");
            hall6.setCity("City Center");
            hall6.setCapacity(600);
            hall6.setDescription("Large convention hall with panoramic city views");
            hall6.setBasePricePerDay(60000.0);
            hall6.setPrice3Hours(18000.0);
            hall6.setPrice4Hours(24000.0);
            hall6.setPrice6Hours(36000.0);
            hall6.setPrice8Hours(48000.0);
            hall6.setHasAC(true);
            hall6.setHasParking(true);
            hall6.setHasCatering(true);
            hall6.setHasTransport(true);
            hall6.setHasFood(true);
            hall6.setHasDecoration(false);
            hall6.setImageUrl("/images/hall6.jpg");
            hall6.setLatitude(17.4300);
            hall6.setLongitude(78.4700);
            hall6.setAvailable(true);

            // Hall 7
            FunctionHall hall7 = new FunctionHall();
            hall7.setName("Heritage Mansion");
            hall7.setAddress("258 Heritage Road");
            hall7.setCity("Old City");
            hall7.setCapacity(150);
            hall7.setDescription("Historic mansion with traditional architecture");
            hall7.setBasePricePerDay(20000.0);
            hall7.setPrice3Hours(6000.0);
            hall7.setPrice4Hours(8000.0);
            hall7.setPrice6Hours(12000.0);
            hall7.setPrice8Hours(16000.0);
            hall7.setHasAC(false);
            hall7.setHasParking(false);
            hall7.setHasCatering(true);
            hall7.setHasTransport(false);
            hall7.setHasFood(true);
            hall7.setHasDecoration(true);
            hall7.setImageUrl("/images/hall7.jpg");
            hall7.setLatitude(17.4100);
            hall7.setLongitude(78.4800);
            hall7.setAvailable(true);

            // Hall 8
            FunctionHall hall8 = new FunctionHall();
            hall8.setName("Tech Park Auditorium");
            hall8.setAddress("753 Tech Park");
            hall8.setCity("IT Corridor");
            hall8.setCapacity(800);
            hall8.setDescription("Modern auditorium for tech events and conferences");
            hall8.setBasePricePerDay(70000.0);
            hall8.setPrice3Hours(21000.0);
            hall8.setPrice4Hours(28000.0);
            hall8.setPrice6Hours(42000.0);
            hall8.setPrice8Hours(56000.0);
            hall8.setHasAC(true);
            hall8.setHasParking(true);
            hall8.setHasCatering(true);
            hall8.setHasTransport(true);
            hall8.setHasFood(true);
            hall8.setHasDecoration(false);
            hall8.setImageUrl("/images/hall8.jpg");
            hall8.setLatitude(17.4400);
            hall8.setLongitude(78.3800);
            hall8.setAvailable(true);

            // Hall 9
            FunctionHall hall9 = new FunctionHall();
            hall9.setName("Riverside Pavilion");
            hall9.setAddress("159 River Side");
            hall9.setCity("Riverside");
            hall9.setCapacity(180);
            hall9.setDescription("Scenic pavilion by the river for intimate gatherings");
            hall9.setBasePricePerDay(22000.0);
            hall9.setPrice3Hours(7000.0);
            hall9.setPrice4Hours(9000.0);
            hall9.setPrice6Hours(13000.0);
            hall9.setPrice8Hours(18000.0);
            hall9.setHasAC(false);
            hall9.setHasParking(true);
            hall9.setHasCatering(true);
            hall9.setHasTransport(false);
            hall9.setHasFood(false);
            hall9.setHasDecoration(true);
            hall9.setImageUrl("/images/hall9.jpg");
            hall9.setLatitude(17.3700);
            hall9.setLongitude(78.5100);
            hall9.setAvailable(true);

            // Hall 10
            FunctionHall hall10 = new FunctionHall();
            hall10.setName("Crystal Ballroom");
            hall10.setAddress("852 Crystal Avenue");
            hall10.setCity("Uptown");
            hall10.setCapacity(350);
            hall10.setDescription("Elegant ballroom for formal events and galas");
            hall10.setBasePricePerDay(40000.0);
            hall10.setPrice3Hours(11000.0);
            hall10.setPrice4Hours(16000.0);
            hall10.setPrice6Hours(24000.0);
            hall10.setPrice8Hours(32000.0);
            hall10.setHasAC(true);
            hall10.setHasParking(true);
            hall10.setHasCatering(true);
            hall10.setHasTransport(true);
            hall10.setHasFood(true);
            hall10.setHasDecoration(true);
            hall10.setImageUrl("/images/hall10.jpg");
            hall10.setLatitude(17.3900);
            hall10.setLongitude(78.4600);
            hall10.setAvailable(true);

            functionHallRepository.save(hall1);
            functionHallRepository.save(hall2);
            functionHallRepository.save(hall3);
            functionHallRepository.save(hall4);
            functionHallRepository.save(hall5);
            functionHallRepository.save(hall6);
            functionHallRepository.save(hall7);
            functionHallRepository.save(hall8);
            functionHallRepository.save(hall9);
            functionHallRepository.save(hall10);
        }
    }
}