package org.ace.tracker.service;

import org.ace.tracker.model.Tracker;

import java.util.List;

public interface TrackerService {

    public List<Tracker> getAll();

    public Tracker addTracker(Tracker tracker);

    public List<Tracker> findTrackersByUser(int userId);
}
