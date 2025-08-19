package org.example;
import java.util.Scanner;

public class App {
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Converter converter = new Converter();

    System.out.println("Welcome to the Ounce Conversion Program!");
    System.out.println();
    
    System.out.println("How many ounces do you have?");
    int ounces = scanner.nextInt();
    System.out.println("Thank you! Converting ounces to pounds.");
    System.out.println();

    String decimalPounds = converter.toPounds((int) ounces);
    String poundsAndOunces = converter.toPoundsAndOunces(ounces);
    System.out.println(ounces + " oz is equivalent to " + poundsAndOunces + ".");
    System.out.println(ounces + " oz is equivalent to " + decimalPounds + ".");
    
    System.out.println();
    System.out.println("Thank you for using the OCP!");
  }
}
