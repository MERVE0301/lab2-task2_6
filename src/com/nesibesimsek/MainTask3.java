package com.nesibesimsek;

public class MainTask3 {

        public static void main(String[] args) {

            // 1-100 arası rastgele sayı üretimi
            int randomNumber = (int) (Math.random() * 100) + 1;
            System.out.println("Random number generated: " + randomNumber);

            // Sayının tek mi çift mi olduğunu kontrol et
            if (randomNumber % 2 == 0) {
                System.out.println(randomNumber + " is even.");  // Çift sayı
            } else {
                System.out.println(randomNumber + " is odd.");   // Tek sayı
            }
        }
    }


