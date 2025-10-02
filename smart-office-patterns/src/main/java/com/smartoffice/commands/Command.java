package com.smartoffice.commands;

/**
 * Command interface for implementing the Command pattern.
 * All operations in the smart office system are encapsulated as commands.
 */
public interface Command {
    
    /**
     * Executes the command and returns the result
     * @return CommandResult containing success status and message
     */
    CommandResult execute();
}
