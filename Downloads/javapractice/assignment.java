/*public class assignment {
    public static void main(String[] args) {
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;
        System.out.println("Harry's age in " + currentYear + " is " + age);
  //  }
}*/
/*public class assignment {
    public static void main(String[] args) {
        double maths = 94;
        double physics = 95;
        double chemistry = 96;

        double average = (maths + physics + chemistry) / 3;

        System.out.println("Sam's average mark in PCM is " + average);
    }
}*/
/*public class assignment {
    public static void main(String[] args) {
        double kilometers = 10.8;
        double conversionFactor = 1.6;
        double miles = kilometers * conversionFactor;

        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}*/
/*public class assignment {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;

        double profit = sellingPrice - costPrice;
        double profitPercentage = profit / costPrice * 100;

        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice +
                         "\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
    }
}*/
/*import java.util.Scanner;
public class assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (cm): ");
        double base = sc.nextDouble();

        System.out.print("Enter height (cm): ");
        double height = sc.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaIn = areaCm / (2.54 * 2.54);

        System.out.printf("The Area of the triangle in sq in is %.2f and sq cm is %.2f%n", areaIn, areaCm);

        sc.close();
    }
}*/

/*ort java.util.Scanner;

public class assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter the perimeter of the square: ");
        double perimeter = sc.nextDouble();

        // Calculation
        double side = perimeter / 4;

        // Output
        System.out.println("The length of the side is " + side +
                           " whose perimeter is " + perimeter);

        sc.close();
    }
}*/

import java.util.Scanner;

public class assignment{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheitResult = (celsius * 9 / 5) + 32;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        sc.close();
    }
}