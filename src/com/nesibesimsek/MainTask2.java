package com.nesibesimsek;

public class MainTask2 {

        static float earthWeightSimsek = 60.0f;

        public static void main(String[] args) {
            System.out.println("Earth weight (float): " + earthWeightSimsek);

            float marsWeightFloatSimsek = earthWeightSimsek * 0.38f;
            System.out.println("Mars weight (float): " + marsWeightFloatSimsek);

            double marsWeightDoubleSimsek = marsWeightFloatSimsek;
            System.out.printf("Mars weight (double, 4 decimals): %.4f%n", marsWeightDoubleSimsek);

            int marsWeightIntSimsek = (int) marsWeightDoubleSimsek;
            System.out.println("Mars weight (int): " + marsWeightIntSimsek);

            char marsWeightCharSimsek = (char) marsWeightIntSimsek;
            System.out.println("Mars weight (char): '" + marsWeightCharSimsek + "'");

            int charMathResultSimsek = marsWeightCharSimsek + 5;
            System.out.println("Result after adding 5 to char (int): " + charMathResultSimsek);
        }
    }


