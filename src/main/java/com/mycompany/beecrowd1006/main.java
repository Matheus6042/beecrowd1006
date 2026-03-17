package com.mycompany.beecrowd1006;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        try (Scanner leitor = new Scanner(System.in)) {
            double A = leitor.nextDouble();
            double B = leitor.nextDouble();
            double C = leitor.nextDouble();
            
            double MEDIA = ((A * 2) + (B * 3) + (C * 5)) / 10.0;
            
            System.out.printf("MEDIA = %.1f\n", MEDIA);
        }
    }
}