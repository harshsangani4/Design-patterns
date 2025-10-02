package com.smartoffice.observers;

import com.smartoffice.core.Room;
import java.util.logging.Logger;

/**
 * Light controller that automatically manages room lighting based on occupancy.
 * Implements the Observer pattern to respond to room occupancy changes.
 */
public class LightController implements OccupancyObserver {
    private static final Logger LOGGER = Logger.getLogger(LightController.class.getName());

    /**
     * Responds to room occupancy changes by controlling the lights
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
            LOGGER.severe("Error controlling lights for room " + room.getId() + ": " + e.getMessage());
        }
    }

    /**
     * Turns on the lights for the specified room
     * @param room the room to turn lights on for
     */
    private void turnOn(Room room) {
        LOGGER.info("Room " + room.getId() + ": Lights turned ON.");
        // In a real implementation, this would interface with actual light control systems
        // For now, we just log the action
    }

    /**
     * Turns off the lights for the specified room
     * @param room the room to turn lights off for
     */
    private void turnOff(Room room) {
        LOGGER.info("Room " + room.getId() + ": Lights turned OFF.");
        // In a real implementation, this would interface with actual light control systems
        // For now, we just log the action
    }
}
