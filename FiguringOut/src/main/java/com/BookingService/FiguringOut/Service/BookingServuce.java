package com.BookingService.FiguringOut.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.BookingService.FiguringOut.EventServiceClient;
import com.BookingService.FiguringOut.model.ReservationResponse;

@Service
public class BookingServuce {
    public EventServiceClient eventServiceClient;

    public BookingServuce(EventServiceClient eventServiceClient) {
        this.eventServiceClient = eventServiceClient;

    }

    public ReservationResponse ReserveEvent(UUID eventId, java.util.List<String> requestedSeats) {
        ReservationResponse reservationResponse = eventServiceClient.ReserveEvent(eventId, requestedSeats);
        return reservationResponse;
    }

}
