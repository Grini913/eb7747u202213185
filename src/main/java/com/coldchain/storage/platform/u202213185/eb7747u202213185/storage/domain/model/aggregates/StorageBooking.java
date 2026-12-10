package com.coldchain.storage.platform.u202213185.eb7747u202213185.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202213185.eb7747u202213185.storage.domain.model.valueObjects.BookingStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class StorageBooking{
    private Long id;
    private Long roomId;
    private String customerCode;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;


}
