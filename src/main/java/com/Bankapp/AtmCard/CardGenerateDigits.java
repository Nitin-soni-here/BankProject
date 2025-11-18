package com.Bankapp.AtmCard;

import java.util.Random;


public class CardGenerateDigits {
    public String generateCardNumber() {
        Random r = new Random();
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            int digit = r.nextInt(10);
            s.append(digit);
        }
        return s.toString();
    }

    public String generateCvvNumber() {
        Random r = new Random();
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            int digit = r.nextInt(10);
            s.append(digit);
        }
        return s.toString();
    }
}
