package com.smartcity.repository;

import com.smartcity.domain.ParkingLot;
import com.smartcity.domain.ParkingTicket;
import com.smartcity.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingLotRepository extends JpaRepository<ParkingLot, Long> {
    List<ParkingLot> findByStatus(String status);
}

@Repository
interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    Optional<ParkingTicket> findByTicketNumber(String ticketNumber);
    List<ParkingTicket> findByIssuedTo(User user);
    List<ParkingTicket> findByStatus(String status);
}
