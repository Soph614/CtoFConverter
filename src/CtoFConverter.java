import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double tempCelsius = 0;
        double tempFahrenheit = 0.0;
        boolean done = false;

            do
            {
                System.out.println("\nEnter a temperature in degrees Celsius: ");
                if (in.hasNextDouble())
                {
                    tempCelsius = in.nextDouble();
                    in.nextLine();
                    tempFahrenheit = (tempCelsius * 9.0/5) + 32;
                    done = true;
                }
                else
                {
                    String trash = in.nextLine();
                    System.out.print("You entered an incorrect value: " + trash  + ".");
                }

            } while (!done);
        System.out.print("The temperature " + tempCelsius + " degrees Celsius is the same thing as " + tempFahrenheit + " degrees Fahrenheit.");
    }
}