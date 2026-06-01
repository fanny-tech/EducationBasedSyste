package E_commerceBasedSystem;

import EducationBasedSystem.EducationBasedSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EducationBasedSystem system = new EducationBasedSystem();
        Scanner sc = new Scanner(System.in);

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Register product");
            System.out.println("2. Register order");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.println("enter your product id");
                    int id = sc.nextInt();
                    System.out.println("enter your product name");
                    String name = sc.nextLine();
                    System.out.println("enter your name shop");
                    String shop = sc.next();

                }
                case 2:{
                    System.out.println("enter your order id");
                    int id=sc.nextInt();
                    System.out.println("enter your name");
                    String name=sc.nextLine();
                    System.out.println("enter your number");
                    int num=sc.nextInt();
                    System.out.println("location delivery");
                    String loc=sc.next();
                }
                default:{
                    System.out.println("invalid");
                }
            }
        }
    }
}






