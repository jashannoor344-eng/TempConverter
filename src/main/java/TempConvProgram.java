import java.util.Scanner;

/**
 * Console menu for converting temperatures between Celsius, Fahrenheit and Kelvin.
 */
public class TempConvProgram {

    private static final int CELSIUS_TO_FAHRENHEIT = 1;
    private static final int FAHRENHEIT_TO_CELSIUS = 2;
    private static final int CELSIUS_TO_KELVIN = 3;
    private static final int EXIT = 4;

    private static final String MENU =
            "1. Celsius to Fahrenheit\n"
            + "2. Fahrenheit to Celsius\n"
            + "3. Celsius to Kelvin\n"
            + "4. Exit";

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int userChoice = 0;

        while (userChoice != EXIT) {
            System.out.println(MENU);
            userChoice = readInt("Choose an option (1-4): ");

            switch (userChoice) {
                case CELSIUS_TO_FAHRENHEIT:
                    double celsius = readTemperature("Celsius");
                    printResult(TemperatureConverter.convertCelsiusToFahrenheit(celsius), "F");
                    break;
                case FAHRENHEIT_TO_CELSIUS:
                    double fahrenheit = readTemperature("Fahrenheit");
                    printResult(TemperatureConverter.convertFahrenheitToCelsius(fahrenheit), "C");
                    break;
                case CELSIUS_TO_KELVIN:
                    double celsiusForKelvin = readTemperature("Celsius");
                    printResult(TemperatureConverter.convertCelsiusToKelvin(celsiusForKelvin), "K");
                    break;
                case EXIT:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static double readTemperature(String unit) {
        return readDouble("Enter temperature in " + unit + ": ");
    }

    private static void printResult(double result, String unitSymbol) {
        System.out.printf("Result: %.2f %s%n", result, unitSymbol);
    }

    // Keeps asking instead of crashing when the user types something that isn't a whole number.
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("That is not a whole number. Please try again: ");
        }
        return scanner.nextInt();
    }

    // Same idea for temperatures, which can have decimals and can be negative.
    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("That is not a valid number. Please try again: ");
        }
        return scanner.nextDouble();
    }
}
import java.util.*;

public class TempConvProgram {
static Scanner s=new Scanner(System.in);
  public static void main(String[] args){
    int x=0;
      while(x!=4){
    System.out.println("1 c to f");
        System.out.println("2 f to c");
    System.out.println("3 c to k");
      System.out.println("4 exit");
        System.out.println("choose");
    x=s.nextInt();
    if(x==1){
      System.out.println("enter t");
       double t=s.nextDouble();
      if(t<0){System.out.println("wrong");}
      double r=CtoF(t);
        System.out.println("result is "+r);
    }
    else if(x==2){
        System.out.println("enter t");
      double t=s.nextDouble();
      double r=FtoC(t);
      System.out.println("result is "+r);
    }
      else if(x==3){
      System.out.println("enter t");
        double t=s.nextDouble();
        if(t<0){System.out.println("wrong");}
      double r=CtoK(t);
       System.out.println("result is "+r);
      }
    else if(x==4){
      System.out.println("bye");
    }
    else{
        System.out.println("???");
    }
      }
  }
  public static double CtoF(double a){
      return a*9/5+32;
  }
   public static double FtoC(double a){ return (a-32)*5/9; }
  public static double CtoK(double a){
    double b = a+273.15;
      return b;}
}
