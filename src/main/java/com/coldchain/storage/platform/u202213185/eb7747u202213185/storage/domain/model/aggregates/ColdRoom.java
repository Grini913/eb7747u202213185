package com.coldchain.storage.platform.u202213185.eb7747u202213185.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.domain.model.valueObjects.StorageCapacity;
import com.coldchain.storage.platform.u202213185.eb7747u202213185.storage.domain.model.valueObjects.ColdRoomCode;

public class ColdRoom{
    private Long id;
    private ColdRoomCode roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    private ColdRoom(Long id,
                     ColdRoomCode roomCode,
                     String locationCode,
                     StorageCapacity availableCapacity,
                     Long activeBookingId) {

        if (roomCode == null) {
            throw new IllegalArgumentException("roomCode is required");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("locationCode is required");
        }
        if (availableCapacity == null) {
            throw new IllegalArgumentException("availableCapacity is required");
        }
        if (activeBookingId != null && activeBookingId <= 0) {
            throw new IllegalArgumentException("activeBookingId must be positive when present");
        }

        this.id = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode.trim();
        this.availableCapacity = availableCapacity;
        this.activeBookingId = activeBookingId;
    }

    public static ColdRoom create(ColdRoomCode roomCode,
                                  String locationCode,
                                  StorageCapacity availableCapacity) {
        return new ColdRoom(null, roomCode, locationCode, availableCapacity, null);
    }

    public static ColdRoom restore(Long id,
                                   ColdRoomCode roomCode,
                                   String locationCode,
                                   StorageCapacity availableCapacity,
                                   Long activeBookingId) {
        if (id == null) {
            throw new IllegalArgumentException("id is required to restore a ColdRoom");
        }
        return new ColdRoom(id, roomCode, locationCode, availableCapacity, activeBookingId);
    }

    public Long getId() { return id; }
    public ColdRoomCode getRoomCode() { return roomCode; }
    public String getLocationCode() { return locationCode; }
    public StorageCapacity getAvailableCapacity() { return availableCapacity; }
    public Long getActiveBookingId() { return activeBookingId; }
}
