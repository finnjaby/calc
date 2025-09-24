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

        System.out.println("Please enter an operator: ");
        String operator = scan1.next();
        System.out.println("You selected: "+ operator);


double result = switch(operator){
    case "add" -> {
        yield firstNum + secondNum;
    }

    case "subtract" -> {
        yield firstNum - secondNum;
    }
case "multiply" -> {
    yield firstNum * secondNum;
}
case "divide" -> {
        if(secondNum == 0){
            System.out.println("Cannot divide by zero");
            yield 0;
        }
        else {
            yield firstNum / secondNum;
        }
}

    default -> {
        System.out.println("Invalid input. Choose add, subtract, divide or multiply.");
        yield 0;
    }

};

System.out.println("The result is: " + result);



    }
}