package org.ace.tracker.service;

import org.ace.tracker.model.Tracker;

import java.util.List;

public interface TrackerService {

    List<Tracker> getAll();
    Tracker addTracker(Tracker tracker);
    List<Tracker> findTrackersByUser(int userId);
}
