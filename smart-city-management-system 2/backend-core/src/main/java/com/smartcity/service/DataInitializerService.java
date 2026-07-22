package com.smartcity.service;

import com.smartcity.domain.*;
import com.smartcity.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializerService implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializerService.class);

    private final UserRepository userRepository;
    private final ComplaintRepository complaintRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final WasteBinRepository wasteBinRepository;
    private final TrafficIntersectionRepository trafficRepository;
    private final EmergencySosRepository emergencyRepository;
    private final StreetLightGridRepository lightRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializerService(UserRepository userRepository, ComplaintRepository complaintRepository,
                                  ParkingLotRepository parkingLotRepository, WasteBinRepository wasteBinRepository,
                                  TrafficIntersectionRepository trafficRepository, EmergencySosRepository emergencyRepository,
                                  StreetLightGridRepository lightRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.complaintRepository = complaintRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.wasteBinRepository = wasteBinRepository;
        this.trafficRepository = trafficRepository;
        this.emergencyRepository = emergencyRepository;
        this.lightRepository = lightRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return; // Data already initialized
        }

        logger.info("🏙️ Initializing Enterprise Smart City Platform Seed Data...");

        // 1. Users & Roles
        User admin = userRepository.save(new User(null, "admin", "admin@smartcity.gov", passwordEncoder.encode("admin123"), "City Administrator", "+15550001111", Role.ROLE_ADMIN, "Executive Office"));
        User manager1 = userRepository.save(new User(null, "manager_sanitation", "sanitation@smartcity.gov", passwordEncoder.encode("manager123"), "Elena Rostova", "+15550002222", Role.ROLE_DEPT_MANAGER, "Sanitation Dept"));
        User manager2 = userRepository.save(new User(null, "manager_transport", "transport@smartcity.gov", passwordEncoder.encode("manager123"), "Marcus Vance", "+15550003333", Role.ROLE_DEPT_MANAGER, "Transportation Dept"));
        User worker1 = userRepository.save(new User(null, "worker_dave", "dave@smartcity.gov", passwordEncoder.encode("worker123"), "Dave Miller", "+15550004444", Role.ROLE_WORKER, "Sanitation Dept"));
        User worker2 = userRepository.save(new User(null, "worker_sarah", "sarah@smartcity.gov", passwordEncoder.encode("worker123"), "Sarah Jenkins", "+15550005555", Role.ROLE_WORKER, "Transportation Dept"));
        User citizen1 = userRepository.save(new User(null, "citizen_alice", "alice@gmail.com", passwordEncoder.encode("citizen123"), "Alice Cooper", "+15550006666", Role.ROLE_CITIZEN, null));
        User citizen2 = userRepository.save(new User(null, "citizen_bob", "bob@gmail.com", passwordEncoder.encode("citizen123"), "Bob Dylan", "+15550007777", Role.ROLE_CITIZEN, null));

        // 2. Complaints
        Complaint c1 = new Complaint();
        c1.setTitle("Overflowing Garbage Bin near City Park");
        c1.setDescription("The main waste bin near the park south entrance has been overflowing for 2 days causing odor issues.");
        c1.setCategory("Sanitation");
        c1.setSeverity(Complaint.Severity.HIGH);
        c1.setDepartment("Sanitation Dept");
        c1.setSubmittedBy(citizen1);
        c1.setAssignedTo(worker1);
        c1.setStatus(Complaint.Status.IN_PROGRESS);
        c1.setLocationAddress("104 Park Avenue, Zone 4");
        c1.setLatitude(40.7128);
        c1.setLongitude(-74.0060);
        complaintRepository.save(c1);

        Complaint c2 = new Complaint();
        c2.setTitle("Deep Pothole on 5th Avenue Intersection");
        c2.setDescription("Hazardous pothole causing traffic slowdowns and potential vehicle axle damage.");
        c2.setCategory("Roads");
        c2.setSeverity(Complaint.Severity.CRITICAL);
        c2.setDepartment("Transportation Dept");
        c2.setSubmittedBy(citizen2);
        c2.setAssignedTo(worker2);
        c2.setStatus(Complaint.Status.ASSIGNED);
        c2.setLocationAddress("5th Ave & 23rd St Crossroad");
        c2.setLatitude(40.7418);
        c2.setLongitude(-73.9893);
        complaintRepository.save(c2);

        Complaint c3 = new Complaint();
        c3.setTitle("Broken Streetlight on Elm Street");
        c3.setDescription("Streetlight bulb flickering and unlit at night, creating unsafe pedestrian walkway.");
        c3.setCategory("Electricity");
        c3.setSeverity(Complaint.Severity.MEDIUM);
        c3.setDepartment("Electrical Grid Dept");
        c3.setSubmittedBy(citizen1);
        c3.setStatus(Complaint.Status.SUBMITTED);
        c3.setLocationAddress("88 Elm Street, West Ward");
        c3.setLatitude(40.7250);
        c3.setLongitude(-74.0020);
        complaintRepository.save(c3);

        // 3. Parking Lots
        parkingLotRepository.save(new ParkingLot(null, "Metro Central Garage", "Downtown Center Plaza", 150, 42, 4.50, "ACTIVE", 40.7135, -74.0055));
        parkingLotRepository.save(new ParkingLot(null, "Financial District Underground", "Wall St & Broadway", 300, 89, 6.00, "ACTIVE", 40.7075, -74.0112));
        parkingLotRepository.save(new ParkingLot(null, "Waterfront Deck A", "Pier 17 Esplanade", 100, 8, 3.50, "ACTIVE", 40.7061, -74.0034));
        parkingLotRepository.save(new ParkingLot(null, "Civic Center North Lot", "City Hall Square", 80, 0, 5.00, "ACTIVE", 40.7127, -74.0059));

        // 4. Smart Waste Bins
        wasteBinRepository.save(new WasteBin(null, "BIN-101", "Central Park Main Gate", 92, "CRITICAL", 200, 40.7829, -73.9654));
        wasteBinRepository.save(new WasteBin(null, "BIN-102", "Broadway & 42nd St", 78, "NEAR_FULL", 200, 40.7560, -73.9869));
        wasteBinRepository.save(new WasteBin(null, "BIN-103", "Union Square North", 45, "OK", 150, 40.7359, -73.9911));
        wasteBinRepository.save(new WasteBin(null, "BIN-104", "Grand Central Station Concourse", 30, "OK", 300, 40.7527, -73.9772));
        wasteBinRepository.save(new WasteBin(null, "BIN-105", "Hudson Yards Promenade", 95, "CRITICAL", 200, 40.7538, -74.0022));

        // 5. Traffic Intersections
        trafficRepository.save(new TrafficIntersection(null, "Times Square Crossing", "7th Ave & 45th St", "GREEN", "HIGH", 1));
        trafficRepository.save(new TrafficIntersection(null, "Grand Central Terminal Arterial", "Park Ave & 42nd St", "RED", "MODERATE", 0));
        trafficRepository.save(new TrafficIntersection(null, "Lincoln Tunnel Approach", "10th Ave & 39th St", "YELLOW", "SEVERE", 2));
        trafficRepository.save(new TrafficIntersection(null, "Brooklyn Bridge Ramp", "Centre St & Chambers", "GREEN", "LOW", 0));

        // 6. Emergency SOS Alerts
        EmergencySos sos1 = new EmergencySos();
        sos1.setSosCode("SOS-90812");
        sos1.setType(EmergencySos.Type.MEDICAL);
        sos1.setDescription("Pedestrian collapse near bus terminal. Paramedics requested.");
        sos1.setLocationAddress("Port Authority Bus Terminal Gate 3");
        sos1.setLatitude(40.7570);
        sos1.setLongitude(-73.9902);
        sos1.setStatus(EmergencySos.Status.DISPATCHED);
        sos1.setReportedBy(citizen1);
        sos1.setResponderUnit("Ambulance Unit 402");
        emergencyRepository.save(sos1);

        EmergencySos sos2 = new EmergencySos();
        sos2.setSosCode("SOS-44109");
        sos2.setType(EmergencySos.Type.FIRE);
        sos2.setDescription("Transformer spark and smoke detected behind commercial building.");
        sos2.setLocationAddress("Industrial Park Building 12");
        sos2.setLatitude(40.7300);
        sos2.setLongitude(-73.9950);
        sos2.setStatus(EmergencySos.Status.TRIGGERED);
        sos2.setReportedBy(citizen2);
        sos2.setResponderUnit("Engine Company 18 Dispatching...");
        emergencyRepository.save(sos2);

        // 7. Street Light Grids
        lightRepository.save(new StreetLightGrid(null, "GRID-DOWNTOWN-01", "Downtown Business District", 500, 498, "ON", 1240.50));
        lightRepository.save(new StreetLightGrid(null, "GRID-PARKWAY-02", "North Riverside Parkway", 350, 350, "AUTOMATIC", 890.20));
        lightRepository.save(new StreetLightGrid(null, "GRID-INDUSTRIAL-03", "East Industrial Zone", 280, 260, "FAULT", 650.00));
        lightRepository.save(new StreetLightGrid(null, "GRID-RESIDENTIAL-04", "West Maple Residential Area", 420, 0, "OFF", 0.00));

        logger.info("✅ Smart City Platform Seed Data Ready!");
        logger.info("🔑 Default Admin Credentials: username='admin', password='admin123'");
    }
}
