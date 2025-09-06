package com.jug.jug_mcp_server.flight.model;

public record Flight(
        String flight, String airline, String origin, String destination,
        String date, int price, int durationMin) {}