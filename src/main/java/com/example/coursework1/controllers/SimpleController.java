package com.example.coursework1.controllers;

import com.example.coursework1.dto.DistanceRequest;
import com.example.coursework1.dto.NextPositionRequest;
import com.example.coursework1.dto.RegionRequest;
import com.example.coursework1.model.Position;
import com.example.coursework1.service.DistanceService;
import com.example.coursework1.service.NavigationService;
import com.example.coursework1.service.RegionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class SimpleController {

    private final DistanceService distanceService;
    private final NavigationService navigationService;
    private final RegionService regionService;

    public SimpleController(DistanceService distanceService,
                            NavigationService navigationService,
                            RegionService regionService) {
        this.distanceService = distanceService;
        this.navigationService = navigationService;
        this.regionService = regionService;
    }

    @GetMapping("/isAlive")
    public ResponseEntity<Boolean> isAlive() {
        return ResponseEntity.ok(true);
    }

    @GetMapping("/uid")
    public ResponseEntity<String> uid() {
        return ResponseEntity.ok("s2488749");
    }

    @PostMapping("/distanceTo")
    public ResponseEntity<Double> distanceTo(@Valid @RequestBody DistanceRequest request) {
        double distance = distanceService.calculateDistance(request);
        return ResponseEntity.ok(distance);
    }

    @PostMapping("/isCloseTo")
    public ResponseEntity<Boolean> isCloseTo(@Valid @RequestBody DistanceRequest request) {
        boolean isClose = distanceService.isClose(request);
        return ResponseEntity.ok(isClose);
    }

    @PostMapping("/nextPosition")
    public ResponseEntity<Position> nextPosition(@Valid @RequestBody NextPositionRequest request) {
        Position next = navigationService.calculateNextPosition(request);
        return ResponseEntity.ok(next);
    }

    @PostMapping("/isInRegion")
    public ResponseEntity<Boolean> isInRegion(@Valid @RequestBody RegionRequest request) {
        boolean inside = regionService.isInRegion(request);
        return ResponseEntity.ok(inside);
    }
}
