package com.pluralsight;

public class RollTheDice {
    public static void main(String[] args) {
        Dice dice = new Dice();
        int roll1, roll2;
        int twoCount = 0;
        int fourCount = 0;
        int sixCount = 0;
        int sevenCount = 0;

        for(int i =1; i <= 100; i++){
            roll1 = dice.roll();
            roll2 = dice.roll();

            int sum = roll1 + roll2;
            System.out.println("Roll 1: " + roll1 + "-" + roll2 + " = " + sum);
        }
    }
}
