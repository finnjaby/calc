package ie.atu;

import java.util.Scanner;

public class BasicCalc {
    public static void main(String[] args) {
        Scanner scan1 = new Scanner(System.in);



        System.out.println("Please enter a number: ");
        double firstNum = scan1.nextDouble();
        System.out.println("You entered "+ firstNum);

        System.out.println("Please enter a second number: ");
        double secondNum = scan1.nextDouble();
        System.out.println("You entered "+ secondNum);

        double sum =  firstNum + secondNum;
        System.out.println("The sum is: " + sum);

    }
}