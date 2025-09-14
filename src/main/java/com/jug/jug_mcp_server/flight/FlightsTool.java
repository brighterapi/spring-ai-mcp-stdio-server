package com.jug.jug_mcp_server.flight;

import com.jug.jug_mcp_server.flight.model.Flight;
import com.jug.jug_mcp_server.flight.model.FlightSearchRequest;
import jakarta.annotation.PostConstruct;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightsTool {

    // Simple static catalog
       List<Flight> catalog = new java.util.ArrayList<>();

    @PostConstruct
    public void init() {
        catalog.addAll(List.of(
                new Flight("AG303","AeroGo","BLR","DEL","2025-09-30",7200,150),
                new Flight("SK120","SkyJet","BLR","DEL","2025-09-30",6800,165),
                new Flight("AI501","Air India","BLR","BOM","2025-09-30",5400,95)));
    }

    @Tool(
        name = "search_flights",
        description = "Find flights by origin, destination, and date; returns static demo data."
    )
    public List<Flight> searchFlights(@ToolParam String origin, @ToolParam String destination, @ToolParam String date) {
        return catalog.stream()
                .filter(f -> (origin == null || f.origin().equalsIgnoreCase(origin)))
                .filter(f -> (destination == null || f.destination().equalsIgnoreCase(destination)))
                .filter(f -> (date == null || f.date().equals(date)))
                .toList();
    }


    @Tool(
            name = "best_flight_by_price",
            description = "Pick the cheapest flight from the static results."
    )
    public Flight bestByPrice(FlightSearchRequest req) {
        return searchFlights(req.origin(), req.destination(), req.date()).stream()
                .min(java.util.Comparator.comparingInt(Flight::price))
                .orElse(null);
    }
}
