package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        //Question 1
        System.out.println("Please enter your role");
        String role = scanner.nextLine();
        if(role.equalsIgnoreCase("admin"))
            System.out.println("welcome admin");
        else if(role.equalsIgnoreCase("superuser"))
            System.out.println("welcome superuser");
        else if(role.equalsIgnoreCase("user"))
            System.out.println("welcome user");


        //Question 2
        System.out.println("Enter first number");
        int number1 = scanner.nextInt();
        System.out.println("Enter second number");
        int number2 = scanner.nextInt();
        System.out.println("Enter third number");
        int number3 = scanner.nextInt();

        int greatest = 0;

        if(number1 > number2 && number1 > number3)
            greatest = number1;
        else if(number2 > number1 && number2 > number3)
            greatest = number2;
        else
            greatest = number3;

        System.out.println("greatest: "+greatest);


        //Question 3
        //random method to generate number
        // min +(random method *( (max - min) +1) ) to make the generated number between 1 and 7
        int generatedNumber = (1 +(int)(Math.random()*((7 - 1) +1)));

        switch(generatedNumber){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;

        }


        //Question 4
        System.out.println("Enter your numeric score:");
        int score = scanner.nextInt();
        System.out.println("Numeric score: "+score);

        if(score >= 90 && score <= 100 )
            System.out.println("Letter Grade: A");
        else if(score >= 80 && score <= 89 )
            System.out.println("Letter Grade: B");
        else if(score >= 70 && score <= 79 )
            System.out.println("Letter Grade: C");
        else if(score >= 60 && score <= 69 )
            System.out.println("Letter Grade: D");
        else if(score >= 0 && score <= 59 )
            System.out.println("Letter Grade: F");


        //Question 5
        System.out.println("Enter your age:");
        int age = scanner.nextInt();

        if(age < 13)
            System.out.println("You are a Child");
        else if(age >= 13 && age <= 19)
            System.out.println("You are a Teenager");
        else if(age > 20)
            System.out.println("You are an Adult");



    }
}
