import java.util.*;
import java.text.SimpleDateFormat;

// Main Class
public class MovieManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static AdminDashboard admin = new AdminDashboard();
    private static MovieManagement movies = new MovieManagement();
    private static UserAuthentication users = new UserAuthentication();
    private static BookingSystem bookings = new BookingSystem();
    private static ReviewSystem reviews = new ReviewSystem();
    private static User currentUser = null;
    
    public static void main(String[] args) {
        initializeSampleData();
        showMainMenu();
    }
    
    private static void initializeSampleData() {
        // Sample movies
        movies.addMovie(new Movie("M001", "The Dark Knight", "Action", 
            "Christopher Nolan", "Christian Bale, Heath Ledger", 
            "When the menace known as the Joker wreaks havoc...", 152, 9.0));
        
        movies.addMovie(new Movie("M002", "Inception", "Sci-Fi", 
            "Christopher Nolan", "Leonardo DiCaprio, Ellen Page", 
            "A thief who steals corporate secrets...", 148, 8.8));
        
        movies.addMovie(new Movie("M003", "The Shawshank Redemption", "Drama", 
            "Frank Darabont", "Tim Robbins, Morgan Freeman", 
            "Two imprisoned men bond over a number of years...", 142, 9.3));
        
        // Sample admin user
        users.registerUser("admin", "admin123", "admin", "Admin User", "1234567890");
        
        // Sample shows
        Showtime show1 = new Showtime("S001", "M001", "Hall A", 
            "2024-01-15", "18:00", 50, 300.0);
        Showtime show2 = new Showtime("S002", "M002", "Hall B", 
            "2024-01-15", "20:30", 50, 350.0);
        
        bookings.addShowtime(show1);
        bookings.addShowtime(show2);
    }
    
    private static void showMainMenu() {
        while (true) {
            System.out.println("\n\n\t\t====================================");
            System.out.println("\t\t      MOVIE MANAGEMENT SYSTEM");
            System.out.println("\t\t====================================");
            System.out.println("\t\t1. User Login");
            System.out.println("\t\t2. User Registration");
            System.out.println("\t\t3. Admin Login");
            System.out.println("\t\t4. Browse Movies");
            System.out.println("\t\t5. Search Movies");
            System.out.println("\t\t6. Exit");
            System.out.println("\t\t====================================");
            System.out.print("\t\tEnter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    userLogin();
                    break;
                case 2:
                    userRegistration();
                    break;
                case 3:
                    adminLogin();
                    break;
                case 4:
                    browseMovies();
                    break;
                case 5:
                    searchMovies();
                    break;
                case 6:
                    System.out.println("\t\tThank you for using Movie Management System!");
                    return;
                default:
                    System.out.println("\t\tInvalid choice! Try again.");
            }
        }
    }
    
    private static void userLogin() {
        System.out.print("\t\tEnter Username: ");
        String username = scanner.nextLine();
        System.out.print("\t\tEnter Password: ");
        String password = scanner.nextLine();
        
        currentUser = users.login(username, password);
        if (currentUser != null) {
            if (currentUser.getRole().equals("admin")) {
                adminDashboard();
            } else {
                userDashboard();
            }
        } else {
            System.out.println("\t\tInvalid credentials!");
        }
    }
    
    private static void userRegistration() {
        System.out.println("\n\t\t--- USER REGISTRATION ---");
        System.out.print("\t\tUsername: ");
        String username = scanner.nextLine();
        System.out.print("\t\tPassword: ");
        String password = scanner.nextLine();
        System.out.print("\t\tFull Name: ");
        String fullName = scanner.nextLine();
        System.out.print("\t\tEmail: ");
        String email = scanner.nextLine();
        System.out.print("\t\tPhone: ");
        String phone = scanner.nextLine();
        
        if (users.registerUser(username, password, "user", fullName, phone)) {
            System.out.println("\t\tRegistration successful! Please login.");
        } else {
            System.out.println("\t\tUsername already exists!");
        }
    }
    
    private static void adminLogin() {
        System.out.print("\t\tEnter Admin Username: ");
        String username = scanner.nextLine();
        System.out.print("\t\tEnter Password: ");
        String password = scanner.nextLine();
        
        currentUser = users.login(username, password);
        if (currentUser != null && currentUser.getRole().equals("admin")) {
            adminDashboard();
        } else {
            System.out.println("\t\tInvalid admin credentials!");
        }
    }
    
    private static void browseMovies() {
        movies.displayAllMovies();
    }
    
    private static void searchMovies() {
        System.out.println("\n\t\t--- SEARCH MOVIES ---");
        System.out.println("\t\t1. Search by Title");
        System.out.println("\t\t2. Search by Genre");
        System.out.println("\t\t3. Search by Actor");
        System.out.println("\t\t4. Search by Director");
        System.out.print("\t\tEnter choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("\t\tEnter search term: ");
        String searchTerm = scanner.nextLine();
        
        movies.searchMovies(choice, searchTerm);
    }
    
    private static void userDashboard() {
        while (true) {
            System.out.println("\n\n\t\t====================================");
            System.out.println("\t\t      USER DASHBOARD");
            System.out.println("\t\t====================================");
            System.out.println("\t\tWelcome, " + currentUser.getFullName() + "!");
            System.out.println("\t\t1. Browse Movies");
            System.out.println("\t\t2. Search Movies");
            System.out.println("\t\t3. Book Tickets");
            System.out.println("\t\t4. My Bookings");
            System.out.println("\t\t5. Write Review");
            System.out.println("\t\t6. View Showtimes");
            System.out.println("\t\t7. Logout");
            System.out.println("\t\t====================================");
            System.out.print("\t\tEnter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    browseMovies();
                    break;
                case 2:
                    searchMovies();
                    break;
                case 3:
                    bookTickets();
                    break;
                case 4:
                    viewMyBookings();
                    break;
                case 5:
                    writeReview();
                    break;
                case 6:
                    viewShowtimes();
                    break;
                case 7:
                    currentUser = null;
                    return;
                default:
                    System.out.println("\t\tInvalid choice!");
            }
        }
    }
    
    private static void adminDashboard() {
        while (true) {
            System.out.println("\n\n\t\t====================================");
            System.out.println("\t\t          ADMIN DASHBOARD");
            System.out.println("\t\t====================================");
            System.out.println("\t\t1. Manage Movies");
            System.out.println("\t\t2. Manage Showtimes");
            System.out.println("\t\t3. Manage Users");
            System.out.println("\t\t4. View All Bookings");
            System.out.println("\t\t5. View Reviews");
            System.out.println("\t\t6. System Reports");
            System.out.println("\t\t7. Logout");
            System.out.println("\t\t====================================");
            System.out.print("\t\tEnter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    manageMovies();
                    break;
                case 2:
                    manageShowtimes();
                    break;
                case 3:
                    manageUsers();
                    break;
                case 4:
                    viewAllBookings();
                    break;
                case 5:
                    viewAllReviews();
                    break;
                case 6:
                    systemReports();
                    break;
                case 7:
                    currentUser = null;
                    return;
                default:
                    System.out.println("\t\tInvalid choice!");
            }
        }
    }
    
    private static void manageMovies() {
        admin.manageMovies();
    }
    
    private static void manageShowtimes() {
        admin.manageShowtimes();
    }
    
    private static void manageUsers() {
        admin.manageUsers();
    }
    
    private static void viewAllBookings() {
        admin.viewAllBookings();
    }
    
    private static void viewAllReviews() {
        admin.viewAllReviews();
    }
    
    private static void systemReports() {
        admin.systemReports();
    }
    
    private static void bookTickets() {
        if (currentUser == null) {
            System.out.println("\t\tPlease login first!");
            return;
        }
        
        System.out.println("\n\t\t--- AVAILABLE SHOWS ---");
        bookings.displayAllShowtimes();
        
        System.out.print("\t\tEnter Show ID: ");
        String showId = scanner.nextLine();
        
        Showtime show = bookings.getShowtime(showId);
        if (show != null) {
            show.displaySeatLayout();
            System.out.print("\t\tEnter seat number: ");
            int seatNumber = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("\t\tEnter number of tickets: ");
            int numTickets = scanner.nextInt();
            scanner.nextLine();
            
            bookings.bookTickets(showId, currentUser.getUsername(), seatNumber, numTickets);
        } else {
            System.out.println("\t\tShow not found!");
        }
    }
    
    private static void viewMyBookings() {
        if (currentUser == null) {
            System.out.println("\t\tPlease login first!");
            return;
        }
        bookings.viewUserBookings(currentUser.getUsername());
    }
    
    private static void writeReview() {
        if (currentUser == null) {
            System.out.println("\t\tPlease login first!");
            return;
        }
        
        movies.displayAllMovies();
        System.out.print("\t\tEnter Movie ID: ");
        String movieId = scanner.nextLine();
        
        System.out.print("\t\tEnter rating (1-10): ");
        double rating = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("\t\tEnter review: ");
        String reviewText = scanner.nextLine();
        
        reviews.addReview(movieId, currentUser.getUsername(), rating, reviewText);
        System.out.println("\t\tReview added successfully!");
    }
    
    private static void viewShowtimes() {
        bookings.displayAllShowtimes();
    }
}

// Movie Class
class Movie {
    private String movieId;
    private String title;
    private String genre;
    private String director;
    private String cast;
    private String description;
    private int duration;
    private double rating;
    private List<String> reviews;
    
    public Movie(String movieId, String title, String genre, String director, 
                 String cast, String description, int duration, double rating) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.director = director;
        this.cast = cast;
        this.description = description;
        this.duration = duration;
        this.rating = rating;
        this.reviews = new ArrayList<>();
    }
    
    public String getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getDirector() { return director; }
    public String getCast() { return cast; }
    public String getDescription() { return description; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }
    
    public void setRating(double rating) { this.rating = rating; }
    public void addReview(String review) { reviews.add(review); }
    
    public void displayInfo() {
        System.out.println("\n\t\t====================================");
        System.out.println("\t\tMovie ID: " + movieId);
        System.out.println("\t\tTitle: " + title);
        System.out.println("\t\tGenre: " + genre);
        System.out.println("\t\tDirector: " + director);
        System.out.println("\t\tCast: " + cast);
        System.out.println("\t\tDuration: " + duration + " minutes");
        System.out.println("\t\tRating: " + rating + "/10");
        System.out.println("\t\tDescription: " + description);
        System.out.println("\t\t====================================");
    }
}

// User Class
class User {
    private String username;
    private String password;
    private String role;
    private String fullName;
    private String phone;
    
    public User(String username, String password, String role, String fullName, String phone) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.fullName = fullName;
        this.phone = phone;
    }
    
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
}

// Showtime Class
class Showtime {
    private String showId;
    private String movieId;
    private String hall;
    private String date;
    private String time;
    private int totalSeats;
    private double ticketPrice;
    private boolean[] seatAvailability;
    
    public Showtime(String showId, String movieId, String hall, String date, 
                    String time, int totalSeats, double ticketPrice) {
        this.showId = showId;
        this.movieId = movieId;
        this.hall = hall;
        this.date = date;
        this.time = time;
        this.totalSeats = totalSeats;
        this.ticketPrice = ticketPrice;
        this.seatAvailability = new boolean[totalSeats];
        Arrays.fill(seatAvailability, true);
    }
    
    public String getShowId() { return showId; }
    public String getMovieId() { return movieId; }
    public String getHall() { return hall; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public int getTotalSeats() { return totalSeats; }
    public double getTicketPrice() { return ticketPrice; }
    
    public boolean isSeatAvailable(int seatNumber) {
        return seatNumber >= 1 && seatNumber <= totalSeats && seatAvailability[seatNumber - 1];
    }
    
    public boolean bookSeat(int seatNumber) {
        if (isSeatAvailable(seatNumber)) {
            seatAvailability[seatNumber - 1] = false;
            return true;
        }
        return false;
    }
    
    public void displaySeatLayout() {
        System.out.println("\n\t\t--- SEAT LAYOUT (" + hall + ") ---");
        System.out.println("\t\t[SCREEN]");
        System.out.print("\t\t");
        for (int i = 1; i <= totalSeats; i++) {
            System.out.print(seatAvailability[i - 1] ? "[" + i + "]" : "[X]");
            if (i % 10 == 0) System.out.print("\n\t\t");
        }
        System.out.println("\n\t\t[ ] Available  [X] Booked");
    }
    
    public void displayInfo() {
        System.out.println("\n\t\tShow ID: " + showId);
        System.out.println("\t\tHall: " + hall);
        System.out.println("\t\tDate: " + date);
        System.out.println("\t\tTime: " + time);
        System.out.println("\t\tPrice: " + ticketPrice + " Tk");
        System.out.println("\t\tAvailable Seats: " + getAvailableSeatsCount());
    }
    
    private int getAvailableSeatsCount() {
        int count = 0;
        for (boolean available : seatAvailability) {
            if (available) count++;
        }
        return count;
    }
}

// Booking Class - GETTER METHODS যোগ করা হয়েছে
class Booking {
    private String bookingId;
    private String showId;
    private String username;
    private int seatNumber;
    private int numTickets;
    private double totalAmount;
    private String bookingTime;
    
    public Booking(String bookingId, String showId, String username, 
                   int seatNumber, int numTickets, double totalAmount) {
        this.bookingId = bookingId;
        this.showId = showId;
        this.username = username;
        this.seatNumber = seatNumber;
        this.numTickets = numTickets;
        this.totalAmount = totalAmount;
        this.bookingTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
    
    // GETTER METHODS যোগ করা হয়েছে
    public String getUsername() {
        return username;
    }
    
    public String getBookingId() {
        return bookingId;
    }
    
    public String getShowId() {
        return showId;
    }
    
    public int getSeatNumber() {
        return seatNumber;
    }
    
    public int getNumTickets() {
        return numTickets;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public String getBookingTime() {
        return bookingTime;
    }
    
    public void displayInfo() {
        System.out.println("\n\t\t=== BOOKING DETAILS ===");
        System.out.println("\t\tBooking ID: " + bookingId);
        System.out.println("\t\tShow ID: " + showId);
        System.out.println("\t\tUsername: " + username);
        System.out.println("\t\tSeat Number: " + seatNumber);
        System.out.println("\t\tNumber of Tickets: " + numTickets);
        System.out.println("\t\tTotal Amount: " + totalAmount + " Tk");
        System.out.println("\t\tBooking Time: " + bookingTime);
        System.out.println("\t\t========================");
    }
}

// Movie Management Class
class MovieManagement {
    private Map<String, Movie> movies = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);
    
    public void addMovie(Movie movie) {
        movies.put(movie.getMovieId(), movie);
    }
    
    public void displayAllMovies() {
        System.out.println("\n\t\t--- ALL MOVIES ---");
        if (movies.isEmpty()) {
            System.out.println("\t\tNo movies found!");
            return;
        }
        for (Movie movie : movies.values()) {
            movie.displayInfo();
        }
    }
    
    public void searchMovies(int searchType, String searchTerm) {
        System.out.println("\n\t\t--- SEARCH RESULTS ---");
        boolean found = false;
        
        for (Movie movie : movies.values()) {
            boolean match = false;
            switch (searchType) {
                case 1:
                    match = movie.getTitle().toLowerCase().contains(searchTerm.toLowerCase());
                    break;
                case 2:
                    match = movie.getGenre().toLowerCase().contains(searchTerm.toLowerCase());
                    break;
                case 3:
                    match = movie.getCast().toLowerCase().contains(searchTerm.toLowerCase());
                    break;
                case 4:
                    match = movie.getDirector().toLowerCase().contains(searchTerm.toLowerCase());
                    break;
            }
            
            if (match) {
                movie.displayInfo();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("\t\tNo movies found matching your search!");
        }
    }
}

// User Authentication Class
class UserAuthentication {
    private Map<String, User> users = new HashMap<>();
    
    public boolean registerUser(String username, String password, String role, String fullName, String phone) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, new User(username, password, role, fullName, phone));
        return true;
    }
    
    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}

// Booking System Class
class BookingSystem {
    private Map<String, Showtime> showtimes = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();
    private int bookingCounter = 1;
    
    public void addShowtime(Showtime showtime) {
        showtimes.put(showtime.getShowId(), showtime);
    }
    
    public Showtime getShowtime(String showId) {
        return showtimes.get(showId);
    }
    
    public void displayAllShowtimes() {
        System.out.println("\n\t\t--- ALL SHOWTIMES ---");
        if (showtimes.isEmpty()) {
            System.out.println("\t\tNo showtimes available!");
            return;
        }
        for (Showtime showtime : showtimes.values()) {
            showtime.displayInfo();
        }
    }
    
    public void bookTickets(String showId, String username, int seatNumber, int numTickets) {
        Showtime show = showtimes.get(showId);
        if (show != null && show.isSeatAvailable(seatNumber)) {
            if (show.bookSeat(seatNumber)) {
                double totalAmount = show.getTicketPrice() * numTickets;
                String bookingId = "B" + (bookingCounter++);
                Booking booking = new Booking(bookingId, showId, username, seatNumber, numTickets, totalAmount);
                bookings.put(bookingId, booking);
                
                System.out.println("\n\t\t=== BOOKING CONFIRMED ===");
                booking.displayInfo();
                System.out.println("\t\t=== ENJOY YOUR MOVIE! ===");
            }
        } else {
            System.out.println("\t\tSeat not available!");
        }
    }
    
    // CORRECTED METHOD - getUsername() issue fixed
    public void viewUserBookings(String username) {
        System.out.println("\n\t\t--- YOUR BOOKINGS ---");
        boolean found = false;
        for (Booking booking : bookings.values()) {
            if (booking != null && booking.getUsername() != null && 
                booking.getUsername().equals(username)) {
                booking.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("\t\tNo bookings found!");
        }
    }
}

// Review System Class
class ReviewSystem {
    private List<String> reviews = new ArrayList<>();
    
    public void addReview(String movieId, String username, double rating, String review) {
        String reviewText = "Movie: " + movieId + " | User: " + username + 
                           " | Rating: " + rating + "/10 | Review: " + review;
        reviews.add(reviewText);
    }
}

// Admin Dashboard Class
class AdminDashboard {
    private Scanner scanner = new Scanner(System.in);
    
    public void manageMovies() {
        System.out.println("\n\t\tMovie Management - Under Development");
    }
    
    public void manageShowtimes() {
        System.out.println("\n\t\tShowtime Management - Under Development");
    }
    
    public void manageUsers() {
        System.out.println("\n\t\tUser Management - Under Development");
    }
    
    public void viewAllBookings() {
        System.out.println("\n\t\tAll Bookings - Under Development");
    }
    
    public void viewAllReviews() {
        System.out.println("\n\t\tAll Reviews - Under Development");
    }
    
    public void systemReports() {
        System.out.println("\n\t\tSystem Reports - Under Development");
    }
}