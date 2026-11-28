package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        char[][] seats = new char[5][6];

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                seats[i][j] = 'O';

            }

        }

        String[] movieNames = { "Superman", "Avatar", "Minecraft", "Inside Out", "F1" };

        int choice;

        do {

            System.out.println("===== CINEMA BOOKING SYSTEM =====");

            System.out.println("1. Display Seats");

            System.out.println("2. Book Seat");

            System.out.println("3. Cancel Booking");

            System.out.println("4. Show All Movies");

            System.out.println("5. Show Available and Booked Seats");

            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    displaySeats(seats);

                    break;

                case 2:

                    bookingSeat(seats, scanner);

                    break;

                case 3:

                    cancelBooking(seats, scanner);

                    break;

                case 4:

                    System.out.println("Show All Movies");

                    for (int i = 0; i < movieNames.length; i++) {

                        System.out.println((i + 1) + ". " + movieNames[i]);

                    }

                    break;

                case 5:

                    System.out.println("Show Statistics");

                    int bookedSeats = 0;

                    int availableSeats = 0;

                    for (int i = 0; i < seats.length; i++) {

                        for (int j = 0; j < seats[i].length; j++) {

                            if (seats[i][j] == 'X') {

                                bookedSeats++;

                            } else {

                                availableSeats++;

                            }

                        }

                    }

                    System.out.println("Booked Seats: " + bookedSeats);

                    System.out.println("Available Seats: " + availableSeats);

                    System.out.println("Total Seats: " + (bookedSeats + availableSeats));

                    break;

                case 0:

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 0);

    }

    public static void displaySeats(char[][] seats) {

        System.out.println("===== CINEMA SEATS =====");

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                System.out.print(seats[i][j] + " ");

            }

            System.out.println();

        }

    }

    public static void bookingSeat(char[][] seats, Scanner scanner) {

        System.out.println("Enter row number (1-5):");

        int row = scanner.nextInt();

        System.out.println("Enter seat number (1-6):");

        int seat = scanner.nextInt();

        // Validate input

        if (row < 1 || row > 5 || seat < 1 || seat > 6) {

            System.out.println("Invalid seat selection!");

        }

        // Check if seat is already booked

        else if (seats[row - 1][seat - 1] == 'X') {

            System.out.println("Sorry, this seat is already booked!");

        }

        else {

            seats[row - 1][seat - 1] = 'X';

            System.out.println("Seat booked successfully!");

        }

    }

    public static void cancelBooking(char[][] seats, Scanner scanner) {

        System.out.println("Enter row number (1-5):");

        int row = scanner.nextInt();

        System.out.println("Enter seat number (1-6):");

        int seat = scanner.nextInt();

        // Validate input

        if (row < 1 || row > 5 || seat < 1 || seat > 6) {

            System.out.println("Invalid seat selection!");

        }

        // Check if seat is already available

        else if (seats[row - 1][seat - 1] == 'O') {

            System.out.println("This seat is not booked!");

        }

        // Cancel booking

        else {

            seats[row - 1][seat - 1] = 'O';

            System.out.println("Booking cancelled successfully!");

        }

    }

}
   
