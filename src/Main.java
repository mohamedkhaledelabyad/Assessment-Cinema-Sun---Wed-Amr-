
import java.util.Scanner;

public class Main {
    public char[][][] seats = new char[5][5][6];
    String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};


    public void setSeats() {
        for (int movie = 0; movie < seats.length; movie++) {
            for (int row = 0; row < seats[movie].length; row++) {
                for (int col = 0; col < seats[movie][row].length; col++) {
                    seats[movie][row][col] = 'O';
                }
            }
        }
    }

    public void bookAseat(String moviename, int seatnum) {
        int movieIndex = -1 ;
        for (int i = 0 ; i < movieNames.length ; i++){
            if (movieNames[i].equalsIgnoreCase(moviename)){
                movieIndex = i ;
                break;
            }
        }

        if (movieIndex == -1){
            System.out.println("invalid movie name");
            return;
        }

        int row = seatnum / 10 -1;
        int col = seatnum % 10 -1;

        if ((row < 0) || (row >= 5) || (col < 0) || (col >=6)){
            System.out.println("invalid seat number");
            return;
        }
        if (seats[movieIndex][row][col] == 'O'){
            seats[movieIndex][row][col] = 'X' ;
            System.out.println("Seat booked successfully.");
        }
        else {
            System.out.println("seat is already booked");
        }
    }


    public char[][][] getSeats() {
        return seats;
    }

    public void displaySeats(){
        for (int movie = 0; movie < seats.length; movie++) {
            System.out.println("movie :" + " " + movieNames[movie]);
            for (int row = 0; row < seats[movie].length; row++) {
                for (int col = 0; col < seats[movie][row].length; col++) {
                    System.out.print(seats[movie][row][col] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public void showMovies(){
        for (int i = 0 ; i < movieNames.length ; i++){
            System.out.println(movieNames[i] + " ");
        }
    }

    public void counter(){
        int booked = 0 ;
        int available = 0 ;
        for (int movie = 0 ; movie < seats.length ; movie++){
            for (int row = 0 ; row < seats[movie].length ; row++){
                for (int col = 0 ; col < seats[movie][row].length ; col++){
                    if (seats[movie][row][col]=='O'){
                        available++ ;
                    }
                    else {
                        booked++ ;
                    }
                }
            }
        }
        System.out.println("available seats = " + available);
        System.out.println("booked seats = " + booked);
    }

    public void cancelBooking(String movieName , int seatnum){
        for (int movie = 0 ; movie < movieNames.length ; movie++){
            if (movieNames[movie].equalsIgnoreCase(movieName)){
                int row = seatnum / 10 -1 ;
                int col = seatnum % 10 -1 ;
                if (seats[movie][row][col]=='X'){
                    seats[movie][row][col] ='O';
                    System.out.println("booking canceld successfully");
                }
                else {
                    System.out.println("seat is already empty");
                }
            }
        }
    }


    public static void main(String[] args) {

        Main m = new Main();
        Scanner input = new Scanner(System.in);

        m.setSeats();

        int choice;

        do {
            System.out.println("\n========== Cinema Booking System ==========");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show All Movies");
            System.out.println("5. Show Available and Booked Seats");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    m.displaySeats();
                    break;

                case 2:

                    System.out.println("Enter movie name:");
                    String movie = input.nextLine();

                    System.out.println("Enter seat number (RowColumn):");
                    int seat = input.nextInt();
                    input.nextLine();

                    int row = seat / 10;
                    int col = seat % 10;

                    if (row < 1 || row > 5 || col < 1 || col > 6) {
                        System.out.println("Invalid Seat.");
                    } else {
                        m.bookAseat(movie, seat);
                    }

                    break;

                case 3:

                    System.out.println("Enter movie name:");
                    String movieCancel = input.nextLine();

                    System.out.println("Enter seat number to cancel:");
                    int cancelSeat = input.nextInt();
                    input.nextLine();

                    row = cancelSeat / 10;
                    col = cancelSeat % 10;

                    if (row < 1 || row > 5 || col < 1 || col > 6) {
                        System.out.println("Invalid Seat.");
                    } else {
                        m.cancelBooking(movieCancel, cancelSeat);
                    }

                    break;

                case 4:
                    m.showMovies();
                    break;

                case 5:
                    m.counter();

                    int totalSeats = m.seats.length * m.seats[0].length * m.seats[0][0].length;

                    int booked = 0;

                    for (int movieIndex = 0; movieIndex < m.seats.length; movieIndex++) {
                        for (int r = 0; r < m.seats[movieIndex].length; r++) {
                            for (int c = 0; c < m.seats[movieIndex][r].length; c++) {
                                if (m.seats[movieIndex][r][c] == 'X') {
                                    booked++;
                                }
                            }
                        }
                    }

                    double occupancy = (booked * 100.0) / totalSeats;

                    if (occupancy > 80) {
                        System.out.println("Almost Full");
                    }

                    break;

                case 0:
                    System.out.println("Thank you for using the Cinema Booking System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 0);

        input.close();
    }
}




