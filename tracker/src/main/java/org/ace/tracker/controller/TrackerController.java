package org.ace.tracker.controller;

import org.ace.tracker.model.Tracker;
import org.ace.tracker.service.TrackerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/tracker")
@CrossOrigin(origins = "http://localhost:5176")
public class TrackerController {

    private final TrackerService trackerService;

    @Autowired
    public TrackerController(TrackerService trackerService) {
        this.trackerService = trackerService;
    }

    @GetMapping
    public ResponseEntity<List<Tracker>> getTracker() {
        List<Tracker> trackers = trackerService.getAll();
        return new ResponseEntity<>(trackers, HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Tracker>> getTrackersByUser(@PathVariable("userId") String userId) {
        return ResponseEntity.ok(trackerService.findTrackersByUser(Integer.parseInt(userId)));

    }

    @PostMapping
    public ResponseEntity<Tracker> createTracker(@RequestBody Tracker tracker) {
        return new ResponseEntity<>(trackerService.addTracker(tracker), HttpStatus.CREATED);
    }
}
