package org.bookmymovie;

import org.bookmymovie.models.*;
import org.bookmymovie.service.*;
import org.bookmymovie.service.impl.UPIPayment;
import org.bookmymovie.enums.*;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookMyMovie {
    private static TheaterService theaterService;
    private static BookingService bookingService;
    private static User currentUser;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        // Initialize services
        PaymentService paymentService = new UPIPayment();
        theaterService = new TheaterService();
        bookingService = new BookingService(paymentService);
        scanner = new Scanner(System.in);
        
        // Create a dummy user
        currentUser = new User(1, "John Doe", "john@example.com");
        
        System.out.println("========================================");
        System.out.println("    Welcome to BookMyMovie System!     ");
        System.out.println("========================================");
        System.out.println("User: " + currentUser.getName());
        System.out.println();
        
        // Main CLI loop
        while (true) {
            showMainMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    showTheaters();
                    break;
                case 2:
                    showShows();
                    break;
                case 3:
                    bookShow();
                    break;
                case 4:
                    viewMyBookings();
                    break;
                case 5:
                    System.out.println("Thank you for using BookMyMovie! Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n==================== MAIN MENU ====================");
        System.out.println("1. Show Theaters by City");
        System.out.println("2. Show Movies/Shows");
        System.out.println("3. Book a Show");
        System.out.println("4. View My Bookings");
        System.out.println("5. Exit");
        System.out.println("===================================================");
        System.out.print("Enter your choice (1-5): ");
    }
    
    private static int getChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void showTheaters() {
        System.out.println("\n============== SELECT CITY ==============");
        City[] cities = City.values();
        for (int i = 0; i < cities.length; i++) {
            System.out.println((i + 1) + ". " + cities[i].name());
        }
        System.out.print("Enter city choice: ");
        
        int cityChoice = getChoice();
        if (cityChoice < 1 || cityChoice > cities.length) {
            System.out.println("Invalid city choice!");
            return;
        }
        
        City selectedCity = cities[cityChoice - 1];
        List<Theater> theaters = theaterService.getTheatersByCity(selectedCity);
        
        System.out.println("\n========== THEATERS IN " + selectedCity.name() + " ==========");
        for (Theater theater : theaters) {
            System.out.println("Theater ID: " + theater.getId() + " | Name: " + theater.getName());
        }
    }
    
    private static void showShows() {
        System.out.println("\n============== ALL SHOWS ==============");
        List<Theater> allTheaters = theaterService.getAllTheaters();
        
        for (Theater theater : allTheaters) {
            System.out.println("\n--- " + theater.getName() + " (ID: " + theater.getId() + ") ---");
            List<Show> shows = theater.getShows();
            
            for (Show show : shows) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
                System.out.println("  Show ID: " + show.getId() + 
                                 " | Movie: " + show.getMovie().getTitle() +
                                 " | Time: " + show.getStartTime().format(formatter) +
                                 " | Duration: " + show.getMovie().getDuration());
            }
        }
    }
    
    private static void bookShow() {
        System.out.println("\n============== BOOK A SHOW ==============");
        
        // Show all available shows
        showShows();
        
        System.out.print("\nEnter Show ID to book: ");
        int showId = getChoice();
        
        // Find the show
        Show selectedShow = findShowById(showId);
        if (selectedShow == null) {
            System.out.println("Show not found!");
            return;
        }
        
        System.out.println("\nSelected: " + selectedShow.getMovie().getTitle() + 
                          " at " + selectedShow.getStartTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        
        // Show available seats
        showAvailableSeats(selectedShow);
        
        // Get seat selection
        List<Seat> selectedSeats = selectSeats(selectedShow);
        if (selectedSeats.isEmpty()) {
            System.out.println("No seats selected!");
            return;
        }
        
        try {
            // Book the seats
            Booking booking = bookingService.bookSeats(currentUser, selectedShow, selectedSeats);
            System.out.println("\n✅ BOOKING CONFIRMED!");
            System.out.println("Booking ID: " + booking.getId());
            System.out.println("Total Amount: ₹" + booking.getAmount());
            System.out.println("Payment Status: " + booking.getPaymentStatus());
            
        } catch (Exception e) {
            System.out.println("❌ Booking failed: " + e.getMessage());
        }
    }
    
    private static Show findShowById(int showId) {
        List<Theater> allTheaters = theaterService.getAllTheaters();
        for (Theater theater : allTheaters) {
            for (Show show : theater.getShows()) {
                if (show.getId() == showId) {
                    return show;
                }
            }
        }
        return null;
    }
    
    private static void showAvailableSeats(Show show) {
        System.out.println("\n========== SEAT MAP ==========");
        System.out.println("✅ = Available  ❌ = Booked");
        System.out.println("Silver: ₹150 | Gold: ₹200 | Platinum: ₹300");
        System.out.println();
        
        // Group seats by row
        for (int row = 1; row <= 5; row++) {
            char rowChar = (char)('A' + row - 1);
            System.out.print("Row " + rowChar + ": ");
            
            for (int seatNum = 1; seatNum <= 10; seatNum++) {
                String seatNumber = rowChar + String.valueOf(seatNum);
                
                // Find seat in show's seat map
                boolean isBooked = false;
                String seatType = "";
                for (Seat seat : show.getSeatMap().keySet()) {
                    if (seat.getSeatNumber().equals(seatNumber)) {
                        isBooked = show.getSeatMap().get(seat);
                        seatType = seat.getSeatType().name().substring(0, 1); // S, G, P
                        break;
                    }
                }
                
                String status = isBooked ? "❌" : "✅";
                System.out.print(seatNumber + "(" + seatType + ")" + status + " ");
            }
            System.out.println();
        }
    }
    
    private static List<Seat> selectSeats(Show show) {
        List<Seat> selectedSeats = new ArrayList<>();
        
        System.out.println("\nEnter seat numbers to book (e.g., A1, B5, C10):");
        System.out.println("Enter 'done' when finished selecting seats:");
        
        while (true) {
            System.out.print("Seat number (or 'done'): ");
            String input = scanner.nextLine().trim().toUpperCase();
            
            if ("DONE".equals(input)) {
                break;
            }
            
            // Find seat in show
            Seat foundSeat = null;
            for (Seat seat : show.getSeatMap().keySet()) {
                if (seat.getSeatNumber().equals(input)) {
                    foundSeat = seat;
                    break;
                }
            }
            
            if (foundSeat == null) {
                System.out.println("Invalid seat number: " + input);
                continue;
            }
            
            if (show.getSeatMap().get(foundSeat)) {
                System.out.println("Seat " + input + " is already booked!");
                continue;
            }
            
            if (selectedSeats.contains(foundSeat)) {
                System.out.println("Seat " + input + " already selected!");
                continue;
            }
            
            selectedSeats.add(foundSeat);
            System.out.println("Added seat " + input + " (" + foundSeat.getSeatType() + ")");
        }
        
        return selectedSeats;
    }
    
    private static void viewMyBookings() {
        System.out.println("\n============== MY BOOKINGS ==============");
        
        List<Booking> userBookings = bookingService.getBookingsByUser(currentUser);
        
        if (userBookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }
        
        for (Booking booking : userBookings) {
            System.out.println("\n--- Booking ID: " + booking.getId() + " ---");
            
            // Find show details
            Show show = findShowById(booking.getShowId());
            if (show != null) {
                System.out.println("Movie: " + show.getMovie().getTitle());
                System.out.println("Show Time: " + show.getStartTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
            }
            
            // Find theater details
            Theater theater = theaterService.getTheaterById(booking.getTheaterId());
            if (theater != null) {
                System.out.println("Theater: " + theater.getName() + " (" + theater.getCity() + ")");
            }
            
            System.out.print("Seats: ");
            for (Seat seat : booking.getSeatsBooked()) {
                System.out.print(seat.getSeatNumber() + "(" + seat.getSeatType() + ") ");
            }
            System.out.println();
            
            System.out.println("Amount: ₹" + booking.getAmount());
            System.out.println("Payment Status: " + booking.getPaymentStatus());
            System.out.println("Booking Time: " + booking.getStartTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        }
    }
}