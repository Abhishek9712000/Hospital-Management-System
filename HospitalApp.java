package com.hospital;

import java.util.Scanner;

public class HospitalApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Hospital Management System ===");
        System.out.println("1. Register Patient");
        System.out.println("2. View Doctor List");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Patient Registered Successfully");
                break;
            case 2:
                System.out.println("Doctors: Dr. Sharma, Dr. Patel");
                break;
            case 3:
                System.out.println("Thank You");
                break;
            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
