package com.example.HotelReservationSystem.repository;


import com.example.HotelReservationSystem.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer>{

    boolean existsByRoomNo(int roomNo);

    @Query("SELECT MAX(r.reservationId) FROM Hotel r")
    Integer getMaxReservationId();

    @Modifying
    @Query(value = "ALTER TABLE reservation AUTO_INCREMENT = :nextId", nativeQuery = true)
    void resetAutoIncrement(@Param("nextId") int nextId);

}
