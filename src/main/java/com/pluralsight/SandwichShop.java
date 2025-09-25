package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {

    Scanner keyborad = new Scanner(System.in);
    System.out.println("Welcome! What Size of sandwich would you like? Regular or Large? R/L");
    String Size = keyborad.nextLine().toLowerCase();
    float Regular = 5.45f;
    float Large = 8.95f;

    if (Size.equals("r")){
        System.out.printf("Large Sandwich: $%.2f\n", Large);
    } else if (Size.equals("l")){
        System.out.printf("Large Sandwich: $%.2f\n", Regular);

    } else
        {
        System.out.println("Invalid size");
        }
    System.out.println("What is your age?");
    int Age = keyborad.nextInt();
    if (Age <= 17){
        System.out.println("10% discount");
    }if (Age >= 65){
        System.out.println("20% discount");
    }else
        {
        System.out.println("Sorry No discount");
        }











    }
}



