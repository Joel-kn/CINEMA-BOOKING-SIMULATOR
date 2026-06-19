import java.util.Scanner;

public class CinemaBooking {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] seats = new int[5][5];

        while (true) {
            System.out.println("\n1. View Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Seat");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = input.nextInt();

            if (choice == 1) {
                displaySeats(seats);
            } 
            else if (choice == 2) {
                bookSeat(seats, input);
            } 
            else if (choice == 3) {
                cancelSeat(seats, input);
            } 
            else if (choice == 4) {
                break;
            }
        }
    }
    public static void displaySeats(int[][] seats) {
    System.out.println("\nCinema Seats (0 = free, 1 = booked)");

    for (int i = 0; i < seats.length; i++) {
        for (int j = 0; j < seats[i].length; j++) {
            System.out.print(seats[i][j] + " ");
        }
        System.out.println();
    }
}
public static void bookSeat(int[][] seats, Scanner input) {
    System.out.print("Enter row: ");
    
    int row = input.nextInt();

    System.out.print("Enter column: ");
    int col = input.nextInt();

    if (seats[row][col] == 0) {
        seats[row][col] = 1;
        System.out.println("Seat booked successfully!");
    } else {
        System.out.println("Seat already booked!");
    }
}
public static void cancelSeat(int[][] seats, Scanner input) {
    System.out.print("Enter row: ");
    int row = input.nextInt();

    System.out.print("Enter column: ");
    int col = input.nextInt();

    if (seats[row][col] == 1) {
        seats[row][col] = 0;
        System.out.println("Seat canceled successfully!");
    } else {
        System.out.println("Seat is not booked!");
    }
}
}