package com.assignment.designpatterns.utils;

import com.assignment.designpatterns.behavioral.observer.*;
import com.assignment.designpatterns.behavioral.strategy.*;
import com.assignment.designpatterns.creational.factory.*;
import com.assignment.designpatterns.creational.singleton.ConfigurationManager;
import com.assignment.designpatterns.structural.adapter.*;
import com.assignment.designpatterns.structural.decorator.*;
import com.assignment.designpatterns.structural.facade.*;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Logger;

/**
 * Console-based menu that runs until user chooses to exit.
 * It demonstrates the six patterns interactively.
 */
public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private volatile boolean running = true; // not hard-coded infinite loop
    private static final Logger LOGGER = Logger.getLogger(ConsoleMenu.class.getName());

    public void start() {
        // Initialize configuration (Singleton pattern)
        ConfigurationManager.getInstance().loadDefaults();
        ExecutorService executor = Executors.newCachedThreadPool();

        // Prepare components for patterns (but don't start weather station yet)
        LegacySensor legacySensor = new LegacySensor();
        TemperatureSensor sensor = new LegacySensorAdapter(legacySensor); // Adapter
        WeatherStation station = new WeatherStation(sensor); // Observer subject
        DisplayDevice d1 = new DisplayDevice("LobbyDisplay");
        DisplayDevice d2 = new DisplayDevice("MobileApp");
        station.register(d1);
        station.register(d2);

        // Weather station will be started only when user selects Observer demo

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        demoObserver(station, executor);
                        break;
                    case "2":
                        demoStrategy();
                        break;
                    case "3":
                        demoFactory();
                        break;
                    case "4":
                        demoSingleton();
                        break;
                    case "5":
                        demoDecorator();
                        break;
                    case "6":
                        demoFacade();
                        break;
                    case "exit":
                    case "q":
                    case "quit":
                        running = false;
                        break;
                    default:
                        System.out.println("Unknown option. Type 1-6 or 'exit'.");
                        break;
                }
            } catch (Exception ex) {
                LOGGER.warning("Error handling menu action: " + ex.getMessage());
            }
        }

        // shutdown
        executor.shutdownNow();
        System.out.println("Shutting down menu...");
    }

    private void printMenu() {
        System.out.println("\n=== Design Patterns Demo ===");
        System.out.println("1) Observer (WeatherStation) - start/stop live weather updates");
        System.out.println("2) Strategy (Payment) - choose payment method");
        System.out.println("3) Factory (Notification) - create notifications") ;
        System.out.println("4) Singleton (ConfigurationManager) - view config");
        System.out.println("5) Decorator (MessageSender) - send decorated messages");
        System.out.println("6) Facade (HomeAutomation) - control smart home scenarios");
        System.out.println("Type 'exit' to quit");
        System.out.print("Choose: ");
    }

    private void demoObserver(WeatherStation station, ExecutorService executor) {
        System.out.println("Observer demo: Starting WeatherStation...");
        System.out.println("You will see live temperature updates from two display devices.");
        System.out.println("Press Enter to stop the demo and return to menu.");
        
        // Start weather station in background
        Future<?> weatherTask = executor.submit(station);
        
        // Wait for user input
        scanner.nextLine();
        
        // Stop the weather station
        weatherTask.cancel(true);
        System.out.println("Weather station stopped.");
    }

    private void demoStrategy() {
        System.out.println("Strategy demo: Enter amount to pay:");
        double amount = readDouble();
        System.out.println("Choose method: 1) Card 2) UPI 3) Wallet");
        String m = scanner.nextLine().trim();
        PaymentStrategy strategy;
        try {
            switch (m) {
                case "1":
                    System.out.print("Enter card number: ");
                    String card = scanner.nextLine().trim();
                    strategy = new CardPaymentStrategy(card);
                    break;
                case "2":
                    System.out.print("Enter UPI id: ");
                    String upi = scanner.nextLine().trim();
                    strategy = new UpiPaymentStrategy(upi);
                    break;
                case "3":
                    System.out.print("Enter wallet initial balance: ");
                    double bal = readDouble();
                    strategy = new WalletPaymentStrategy(bal);
                    break;
                default:
                    System.out.println("Invalid method");
                    return;
            }
            PaymentProcessor processor = new PaymentProcessor(strategy);
            boolean ok = processor.processPayment(amount);
            System.out.println(ok ? "Payment success" : "Payment failed");
        } catch (Exception ex) {
            LOGGER.warning("Payment demo error: " + ex.getMessage());
            System.out.println("Payment encountered an error: " + ex.getMessage());
        }
    }

    private void demoFactory() {
        System.out.println("Factory demo: Choose notification type: 1) EMAIL 2) SMS");
        String t = scanner.nextLine().trim();
        NotificationFactory.Type type;
        if ("1".equals(t)) type = NotificationFactory.Type.EMAIL;
        else if ("2".equals(t)) type = NotificationFactory.Type.SMS;
        else { System.out.println("Invalid choice"); return; }

        NotificationFactory.create(type);
        try {
            Notification n = NotificationFactory.create(type);
            System.out.print("Recipient: ");
            String recipient = scanner.nextLine().trim();
            System.out.print("Message: ");
            String msg = scanner.nextLine();
            n.send(recipient, msg);
            System.out.println("Notification sent (simulated)");
        } catch (Exception ex) {
            LOGGER.warning("Notification error: " + ex.getMessage());
            System.out.println("Failed to send notification: " + ex.getMessage());
        }
    }

    private void demoSingleton() {
        ConfigurationManager cfg = ConfigurationManager.getInstance();
        System.out.println("App: " + cfg.getAppName());
        System.out.println("Polling interval (s): " + cfg.getPollingIntervalSeconds());
        System.out.print("Set new polling interval? (enter number or blank to skip): ");
        String s = scanner.nextLine().trim();
        if (!s.trim().isEmpty()) {
            try {
                int v = Integer.parseInt(s);
                cfg.setPollingIntervalSeconds(v);
                System.out.println("Updated.");
            } catch (Exception ex) {
                System.out.println("Invalid number: " + ex.getMessage());
            }
        }
    }

    private void demoDecorator() {
        MessageSender base = new BasicMessageSender();
        MessageSender decorated = new EncryptedMessageSenderDecorator(new LoggedMessageSenderDecorator(base));
        System.out.print("Recipient: ");
        String r = scanner.nextLine().trim();
        System.out.print("Message: ");
        String m = scanner.nextLine();
        try {
            decorated.send(r, m);
            System.out.println("Decorated message sent (simulated). Check logs to see encryption/audit steps.");
        } catch (Exception ex) {
            LOGGER.warning("Decorator error: " + ex.getMessage());
            System.out.println("Failed to send decorated message: " + ex.getMessage());
        }
    }

    private void demoFacade() {
        System.out.println("Facade demo: Home Automation System");
        HomeAutomationFacade homeSystem = new HomeAutomationFacade();
        
        while (true) {
            System.out.println("\nChoose a scenario:");
            System.out.println("1) Welcome Home");
            System.out.println("2) Leaving Home");
            System.out.println("3) Movie Night");
            System.out.println("4) Sleep Mode");
            System.out.println("5) Party Mode");
            System.out.println("6) Show System Status");
            System.out.println("7) Emergency Shutdown");
            System.out.println("8) Return to main menu");
            System.out.print("Choose: ");
            
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        homeSystem.welcomeHome();
                        break;
                    case "2":
                        homeSystem.leavingHome();
                        break;
                    case "3":
                        homeSystem.movieNight();
                        break;
                    case "4":
                        homeSystem.sleepMode();
                        break;
                    case "5":
                        homeSystem.partyMode();
                        break;
                    case "6":
                        homeSystem.showSystemStatus();
                        break;
                    case "7":
                        homeSystem.emergencyShutdown();
                        break;
                    case "8":
                        return;
                    default:
                        System.out.println("Invalid choice. Please select 1-8.");
                        break;
                }
            } catch (Exception ex) {
                LOGGER.warning("Facade demo error: " + ex.getMessage());
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private double readDouble() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
