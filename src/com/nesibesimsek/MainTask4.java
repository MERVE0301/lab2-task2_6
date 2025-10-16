package com.nesibesimsek;

public class MainTask4 {


        public static void main(String[] args) {


            int amountOfBricks = 95;


            int containerCapacity = 6;

            System.out.println("Total number of bricks: " + amountOfBricks);
            System.out.println("Container capacity: " + containerCapacity);


            int fullContainers = amountOfBricks / containerCapacity;


            int remainderBricks = amountOfBricks % containerCapacity;

            int totalContainers = fullContainers + (remainderBricks > 0 ? 1 : 0);

            System.out.println("Full containers: " + fullContainers);
            System.out.println("Total containers (including not full): " + totalContainers);
            System.out.println("Remaining bricks in last container: " + remainderBricks);
        }
    }

