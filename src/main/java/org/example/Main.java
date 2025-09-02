package org.example;

public class Main {
    public static void main(String[] args) {
        int numToExamine = 8;

        System.out.println("Examining " + numToExamine + " for even or odd");

        int moduloOutput = numToExamine % 2;
        if (moduloOutput == 0) {
            System.out.println(numToExamine + " is even");
        } else {
            System.out.println(numToExamine + " is odd");
        }
     }
}