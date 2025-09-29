import java.util.Scanner;
public class HealthKiosk {
    public static void main(String[] args){
        System.out.println("===Hello, Welcome to Ashesi Health Kiosk===");// Hello message printed
        //Taking input
        Scanner scan = new Scanner(System.in);
        System.out.println("---Options---\n" + "P -> Pharmacy\n" + "L -> Lab\n" + "T -> Triangle\n" + "C ->Counselling\n" + "Enter service code (P/L/T/C) :");
        char services= scan.next().toUpperCase().charAt(0);
        //Task 1
        //Switch cases
        switch (services) {
            case 'P'->
                System.out.println("Go to : Pharmacy Desk");
            case 'L' ->
                    System.out.println("Go to : Lab Desk");
            case 'T' ->
                    System.out.println("Go to : Triangle Desk");
            case 'C' ->
                    System.out.println("Go to : Counselling Desk");
            default->
                    System.out.println("Invalid service code");

            //Task 2
        }

    }
}
