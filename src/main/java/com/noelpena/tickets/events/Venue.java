package com.noelpena.tickets.events;

public record Venue(
        int id,
        String name,
        String street,
        String city,
        String country
) {}
