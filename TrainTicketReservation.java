import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

// Train Class
class Train {
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;
    private double fare;
    
    public Train(int trainNumber, String trainName, String source, 
                 String destination, int totalSeats, double fare) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.fare = fare;
    }
    
    // Getters
    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getAvailableSeats() { return availableSeats; }
    public double getFare() { return fare; }
    
    public boolean bookSeats(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }
    
    public void displayTrainInfo() {
        System.out.printf("%-10d %-20s %-15s %-15s %-10d %-10.2f\n",
            trainNumber, trainName, source, destination, availableSeats, fare);
    }
}

// Passenger Class
class Passenger {
    private static int counter = 1000;
    private int pnr;
    private String name;
    private int age;
    private String gender;
    private int trainNumber;
    private int seatsBooked;
    private double totalFare;
    private LocalDate journeyDate;
    
    public Passenger(String name, int age, String gender, int trainNumber, 
                     int seatsBooked, double totalFare, LocalDate journeyDate) {
        this.pnr = ++counter;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.trainNumber = trainNumber;
        this.seatsBooked = seatsBooked;
        this.totalFare = totalFare;
        this.journeyDate = journeyDate;
    }
    
    public int getPnr() { return pnr; }
    public int getTrainNumber() { return trainNumber; }
    
    public void displayPassengerInfo() {
        System.out.println("\n========== PASSENGER DETAILS ==========");
        System.out.println("PNR Number: " + pnr);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Train Number: " + trainNumber);
        System.out.println("Seats Booked: " + seatsBooked);
        System.out.println("Total Fare: ₹" + totalFare);
        System.out.println("Journey Date: " + journeyDate);
        System.out.println("=======================================\n");
    }
}

// Ticket Reservation System
class ReservationSystem {
    private Map<Integer, Train> trains = new HashMap<>();
    private Map<Integer, Passenger> bookings = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);
    
    public ReservationSystem() {
        initializeTrains();
    }
    
    private void initializeTrains() {
        trains.put(12345, new Train(12345, "Rajdhani Express", "Delhi", "Mumbai", 100, 2500.0));
        trains.put(12346, new Train(12346, "Shatabdi Express", "Delhi", "Kolkata", 80, 2200.0));
        trains.put(12347, new Train(12347, "Duronto Express", "Mumbai", "Chennai", 120, 2000.0));
        trains.put(12348, new Train(12348, "Garib Rath", "Delhi", "Bengaluru", 150, 1500.0));
        trains.put(12349, new Train(12349, "Express", "Chennai", "Kolkata", 90, 1800.0));
    }
    
    public void displayAllTrains() {
        System.out.println("\n========== AVAILABLE TRAINS ==========");
        System.out.printf("%-10s %-20s %-15s %-15s %-10s %-10s\n",
            "Train No", "Train Name", "Source", "Destination", "Seats", "Fare");
        System.out.println("--------------------------------------------------------");
        for (Train train : trains.values()) {
            train.displayTrainInfo();
        }
    }
    
    public void bookTicket() {
        System.out.println("\n========== BOOK TICKET ==========");
        
        displayAllTrains();
        
        System.out.print("\nEnter Train Number: ");
        int trainNo = scanner.nextInt();
        scanner.nextLine();
        
        Train selectedTrain = trains.get(trainNo);
        if (selectedTrain == null) {
            System.out.println("❌ Train not found!");
            return;
        }
        
        System.out.println("\nTrain Details:");
        System.out.println("Train Name: " + selectedTrain.getTrainName());
        System.out.println("Source: " + selectedTrain.getSource());
        System.out.println("Destination: " + selectedTrain.getDestination());
        System.out.println("Available Seats: " + selectedTrain.getAvailableSeats());
        System.out.println("Fare per seat: ₹" + selectedTrain.getFare());
        
        System.out.print("\nEnter number of seats to book: ");
        int seats = scanner.nextInt();
        scanner.nextLine();
        
        if (seats <= 0) {
            System.out.println("❌ Invalid seat count!");
            return;
        }
        
        if (seats > selectedTrain.getAvailableSeats()) {
            System.out.println("❌ Only " + selectedTrain.getAvailableSeats() + " seats available!");
            return;
        }
        
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter gender (M/F): ");
        String gender = scanner.nextLine();
        
        System.out.print("Enter journey date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        LocalDate journeyDate;
        
        try {
            journeyDate = LocalDate.parse(dateStr);
            if (journeyDate.isBefore(LocalDate.now())) {
                System.out.println("❌ Journey date cannot be in the past!");
                return;
            }
        } catch (Exception e) {
            System.out.println("❌ Invalid date format!");
            return;
        }
        
        double totalFare = seats * selectedTrain.getFare();
        System.out.println("\nTotal Fare: ₹" + totalFare);
        
        System.out.print("Confirm booking? (Y/N): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("Y")) {
            if (selectedTrain.bookSeats(seats)) {
                Passenger passenger = new Passenger(name, age, gender, trainNo, 
                                                   seats, totalFare, journeyDate);
                bookings.put(passenger.getPnr(), passenger);
                System.out.println("\n✅ Booking Successful!");
                System.out.println("Your PNR Number: " + passenger.getPnr());
                passenger.displayPassengerInfo();
            } else {
                System.out.println("❌ Booking failed!");
            }
        } else {
            System.out.println("Booking cancelled.");
        }
    }
    
    public void cancelTicket() {
        System.out.println("\n========== CANCEL TICKET ==========");
        System.out.print("Enter PNR Number: ");
        int pnr = scanner.nextInt();
        
        Passenger passenger = bookings.get(pnr);
        if (passenger == null) {
            System.out.println("❌ Invalid PNR Number!");
            return;
        }
        
        passenger.displayPassengerInfo();
        
        System.out.print("Confirm cancellation? (Y/N): ");
        scanner.nextLine();
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("Y")) {
            Train train = trains.get(passenger.getTrainNumber());
            // Note: This simple version doesn't restore seats for simplicity
            bookings.remove(pnr);
            System.out.println("✅ Ticket cancelled successfully!");
        } else {
            System.out.println("Cancellation aborted.");
        }
    }
    
    public void checkPNRStatus() {
        System.out.println("\n========== CHECK PNR STATUS ==========");
        System.out.print("Enter PNR Number: ");
        int pnr = scanner.nextInt();
        
        Passenger passenger = bookings.get(pnr);
        if (passenger == null) {
            System.out.println("❌ No booking found for PNR: " + pnr);
        } else {
            passenger.displayPassengerInfo();
        }
    }
    
    public void checkSeatAvailability() {
        System.out.println("\n========== CHECK SEAT AVAILABILITY ==========");
        displayAllTrains();
        
        System.out.print("\nEnter Train Number: ");
        int trainNo = scanner.nextInt();
        
        Train train = trains.get(trainNo);
        if (train == null) {
            System.out.println("❌ Train not found!");
        } else {
            System.out.println("\nTrain: " + train.getTrainName());
            System.out.println("Available Seats: " + train.getAvailableSeats());
            System.out.println("Fare per seat: ₹" + train.getFare());
        }
    }
    
    public void displayMenu() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   TRAIN TICKET RESERVATION SYSTEM ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║ 1. View All Trains              ║");
        System.out.println("║ 2. Check Seat Availability      ║");
        System.out.println("║ 3. Book Ticket                  ║");
        System.out.println("║ 4. Cancel Ticket                ║");
        System.out.println("║ 5. Check PNR Status             ║");
        System.out.println("║ 6. Exit                         ║");
        System.out.println("╚══════════════════════════════════╝");
    }
    
    public void start() {
        while (true) {
            displayMenu();
            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    displayAllTrains();
                    break;
                case 2:
                    checkSeatAvailability();
                    break;
                case 3:
                    bookTicket();
                    break;
                case 4:
                    cancelTicket();
                    break;
                case 5:
                    checkPNRStatus();
                    break;
                case 6:
                    System.out.println("\nThank you for using Train Reservation System!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
            
            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
            scanner.nextLine();
        }
    }
}

// Main Class
public class TrainTicketReservation {
    public static void main(String[] args) {
        ReservationSystem system = new ReservationSystem();
        system.start();
    }
}