package com.example.HotelReservationSystem.service;

import com.example.HotelReservationSystem.model.Hotel;
import com.example.HotelReservationSystem.model.RoomChangeHistory;
import com.example.HotelReservationSystem.repository.HotelRepository;
import com.example.HotelReservationSystem.repository.RoomChangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HotelService{

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomChangeRepository historyRepository;

    public Hotel addGuest(Hotel h){
        h.setReservationDate(LocalDateTime.now());
        if (hotelRepository.existsByRoomNo(h.getRoomNo())) {
            throw new RuntimeException("Room " + h.getRoomNo() + " is already booked!");
        }
        return hotelRepository.save(h);
    }

    public List<Hotel> getAll(){
        return hotelRepository.findAll();
    }

    public Hotel findGuest(int id){
        return hotelRepository.findById(id).orElse(null);
    }

    public long getTotalGuests() {
        return hotelRepository.count();
    }

    private static final int totalRooms = 100;
    public long getAvailableRooms(){
        return totalRooms - getTotalGuests();
    }

    @Transactional
    public boolean deleteGuest(int id){
        if(hotelRepository.existsById(id)){
            hotelRepository.deleteById(id);

            // Reset auto-increment only if needed
            Integer maxId = hotelRepository.getMaxReservationId();
            int nextId = (maxId != null) ? maxId + 1 : 1;
            hotelRepository.resetAutoIncrement(nextId);

            return true;
        }
        return false;
    }


    @Transactional
    public Hotel changeRoom(int guestId, int newRoomNo) {
        Hotel guest = hotelRepository.findById(guestId)
                .orElseThrow(() -> new RuntimeException("Guest not found!"));

        if (hotelRepository.existsByRoomNo(newRoomNo)) {
            throw new RuntimeException("Room " + newRoomNo + " is already occupied!");
        }

        int oldRoomNo = guest.getRoomNo();
        guest.setRoomNo(newRoomNo);

        // Save guest
        Hotel updatedGuest = hotelRepository.save(guest);

        // Save history
        RoomChangeHistory history = new RoomChangeHistory(
                guestId, oldRoomNo, newRoomNo, LocalDateTime.now()
        );
        historyRepository.save(history);

        return updatedGuest;
    }


    public Hotel saveReservation(Hotel reservation) {
        reservation.setReservationDate(LocalDateTime.now());
        return hotelRepository.save(reservation);
    }

}