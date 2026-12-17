import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int totalSpaces = 20;
        int availableSpaces = 20;
        int occupiedSpaces = 0;
        boolean running = true;

        Scanner input = new Scanner(System.in);

        do {
            System.out.println("Smart Parking System");
            System.out.println();
            System.out.println("1. Park a Car");
            System.out.println("2. Remove a Car");
            System.out.println("3. Calculate Parking Fee");
            System.out.println("4. Display Parking Status");
            System.out.println("5. Daily Parking Reports");
            System.out.println("6. Exit");

            System.out.print("Enter your option: ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    if (availableSpaces > 0) {
                        input.nextLine();
                        System.out.print("Enter car plate number: ");
                        String plateNumber = input.nextLine();

                        availableSpaces--;
                        occupiedSpaces++;
                        System.out.println("Car parked successfully!");
                    } else {
                        System.out.println("Parking is full");
                    }
                    break;

                case 2:
                    if (occupiedSpaces > 0) {
                        System.out.print("Enter parking duration in hours: ");
                        int hours = input.nextInt();

                        if (hours > 0) {
                            double fee = calculateFee(hours);
                            availableSpaces++;
                            occupiedSpaces--;
                            System.out.println("Car removed successfully! Parking Fee: " + fee + " EGP");
                        } else {
                            System.out.println("Invalid hours! Hours must be greater than zero.");
                        }
                    } else {
                        System.out.println("Parking is empty");
                    }
                    break;

                case 3:
                    System.out.print("Enter number of parking hours: ");
                    int hours = input.nextInt();

                    if (hours > 0) {
                        calculateFee(hours);
                    } else {
                        System.out.println("Invalid hours! Hours must be greater than zero.");
                    }
                    break;

                case 4:
                    System.out.println("Parking Status:");
                    System.out.println("Total Parking Spaces: " + totalSpaces);
                    System.out.println("Available Parking Spaces: " + availableSpaces);
                    System.out.println("Occupied Parking Spaces: " + occupiedSpaces);
                    break;

                case 5:
                    System.out.print("Enter the number of cars that used the parking today: ");
                    int carCount = input.nextInt();

                    if (carCount > 0) {
                        double totalRevenue = 0.0;

                        for (int i = 1; i <= carCount; i++) {
                            System.out.print("Enter parking hours for car " + i + ": ");
                            int carHours = input.nextInt();

                            if (carHours > 0) {
                                double carFee = calculateFee(carHours);
                                System.out.println("Parking Fee for car " + i + ": " + carFee + " EGP");
                                totalRevenue += carFee;
                            } else {
                                System.out.println("Invalid hours! Hours must be greater than zero.");
                            }
                        }

                        System.out.println("Total Revenue: " + totalRevenue + " EGP");
                    } else {
                        System.out.println("Invalid number of cars! Must be greater than zero.");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Smart Parking System!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option");
                    break;
            }

            System.out.println();
        } while (running);

        input.close();
    }

    public static double calculateFee(int hours) {
        if (hours <= 0) {
            System.out.println("Invalid hours! Hours must be greater than zero.");
            return 0.0;
        }

        double fee;
        if (hours <= 2) {
            fee = 20.0;
        } else if (hours <= 5) {
            fee = 40.0;
        } else {
            fee = 60.0;
        }

        System.out.println("Calculated Parking Fee: " + fee + " EGP");
        return fee;
    }
}
