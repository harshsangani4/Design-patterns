package com.smartoffice.observers;

import com.smartoffice.core.Room;
import java.util.logging.Logger;

/**
 * Air conditioning controller that automatically manages room AC based on occupancy.
 * Implements the Observer pattern to respond to room occupancy changes.
 */
public class ACController implements OccupancyObserver {
    private static final Logger LOGGER = Logger.getLogger(ACController.class.getName());

    /**
     * Responds to room occupancy changes by controlling the air conditioning
     * @param room the room whose occupancy changed
     * @param occupied true if room is occupied, false if unoccupied
     */
    @Override
    public void onOccupancyChanged(Room room, boolean occupied) {
        if (room == null) {
            LOGGER.warning("Received null room in occupancy change notification");
            return;
        }

        try {
            if (occupied) {
                turnOn(room);
            } else {
                turnOff(room);
            }
        } catch (Exception e) {
            LOGGER.severe("Error controlling AC for room " + room.getId() + ": " + e.getMessage());
        }
    }

    /**
     * Turns on the air conditioning for the specified room
     * @param room the room to turn AC on for
     */
    private void turnOn(Room room) {
        LOGGER.info("Room " + room.getId() + ": AC turned ON.");
        // In a real implementation, this would interface with actual AC control systems
        // For now, we just log the action
    }

    /**
     * Turns off the air conditioning for the specified room
     * @param room the room to turn AC off for
     */
    private void turnOff(Room room) {
        LOGGER.info("Room " + room.getId() + ": AC turned OFF.");
        // In a real implementation, this would interface with actual AC control systems
        // For now, we just log the action
    }
}
