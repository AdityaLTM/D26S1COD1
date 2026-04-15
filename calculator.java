package CalculatorApp;

import java.util.Scanner;


public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers for their sum");
        int a =sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum : "+(a+b));
    }


}
