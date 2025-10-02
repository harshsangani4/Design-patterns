package com.smartoffice.commands;

/**
 * Represents the result of executing a command.
 * Contains success status and a descriptive message.
 */
public class CommandResult {
    private final boolean success;
    private final String message;

    /**
     * Creates a new command result
     * @param success true if the command executed successfully, false otherwise
     * @param message descriptive message about the command execution
     */
    public CommandResult(boolean success, String message) {
        this.success = success;
        this.message = message != null ? message : "";
    }

    /**
     * Gets the success status of the command
     * @return true if successful, false otherwise
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Gets the descriptive message
     * @return the message describing the command result
     */
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return message;
    }
}
