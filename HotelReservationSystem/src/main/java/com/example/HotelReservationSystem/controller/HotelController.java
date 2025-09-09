package com.example.HotelReservationSystem.controller;

import com.example.HotelReservationSystem.model.Hotel;
import com.example.HotelReservationSystem.model.RoomChangeHistory;
import com.example.HotelReservationSystem.repository.RoomChangeRepository;
import com.example.HotelReservationSystem.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController{

    @Autowired
    private RoomChangeRepository historyRepository;

    @Autowired
    private HotelService hotelService;

    @PostMapping
    public Hotel add(@RequestBody Hotel h){
        return hotelService.addGuest(h);
    }

    @GetMapping
    public List<Hotel> get(){
        return hotelService.getAll();
    }

    @GetMapping("/{id}")
    public Hotel find(@PathVariable int id){
        return hotelService.findGuest(id);
    }

    @GetMapping("/count")
    public long getTotalGuests(){
        return hotelService.getTotalGuests();
    }

    @GetMapping("/rooms")
    public long getAvailableRooms(){
        return hotelService.getAvailableRooms();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        boolean removed = hotelService.deleteGuest(id);
        return removed ? "Deleted successfully" : "Deletion failed";
    }

    @PutMapping("/changeRoom/{guestId}/{newRoomNo}")
    public String changeRoom(@PathVariable int guestId, @PathVariable int newRoomNo) {
        hotelService.changeRoom(guestId, newRoomNo);
        return "Guest " + guestId + " moved to Room " + newRoomNo + " -- New room confirmed!";
    }

    @GetMapping("/roomChangeHistory")
    public List<RoomChangeHistory> getAllRoomChanges() {
        return historyRepository.findAll();
    }


}