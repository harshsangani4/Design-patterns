package com.smartoffice.observers;

import com.smartoffice.core.Room;

/**
 * Observer interface for room occupancy changes.
 * Implementations of this interface will be notified when a room's occupancy status changes.
 */
public interface OccupancyObserver {
    
    /**
     * Called when a room's occupancy status changes
     * @param room the room whose occupancy changed
     * @param occupied true if the room is now occupied (2+ people), false if unoccupied
     */
    void onOccupancyChanged(Room room, boolean occupied);
}
