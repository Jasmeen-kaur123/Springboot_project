package com.example.HotelReservationSystem.repository;

import com.example.HotelReservationSystem.model.RoomChangeHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomChangeRepository extends JpaRepository<RoomChangeHistory, Integer> {
    List<RoomChangeHistory> findByReservationId(int reservationId);
}
