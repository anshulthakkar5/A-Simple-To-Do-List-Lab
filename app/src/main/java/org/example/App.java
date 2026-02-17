package org.example;

public class App {

  public static void main(String[] args) {

    Converter converter = new Converter();

    System.out.println("Ounces to Pounds:");
    System.out.println("24 oz = " + converter.toPounds(24));
    System.out.println("32 oz = " + converter.toPounds(32));

    System.out.println();
    System.out.println("Ounces to Pounds and Ounces:");
    System.out.println("24 oz = " + converter.toPoundsAndOunces(24));
    System.out.println("32 oz = " + converter.toPoundsAndOunces(32));
  }
}
