package com.example.HotelReservationSystem.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "roomChange")
public class RoomChangeHistory{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "reservationId")
    private int reservationId;

    @Column(name = "oldRoomNo")
    private int oldRoomNo;

    @Column(name = "newRoomNo")
    private int newRoomNo;

    @Column(name = "changeDate")
    private LocalDateTime changeDate;

    public RoomChangeHistory(){}

    public RoomChangeHistory(int r, int o, int n, LocalDateTime c){
        this.reservationId=r;
        this.oldRoomNo=o;
        this.newRoomNo=n;
        this.changeDate=c;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public int getOldRoomNo() {
        return oldRoomNo;
    }

    public void setOldRoomNo(int oldRoomNo) {
        this.oldRoomNo = oldRoomNo;
    }

    public int getNewRoomNo() {
        return newRoomNo;
    }

    public void setNewRoomNo(int newRoomNo) {
        this.newRoomNo = newRoomNo;
    }

    public LocalDateTime getChangeDate() {
        return changeDate;
    }

    public void setChangeDate(LocalDateTime changeDate) {
        this.changeDate = changeDate;
    }
}

