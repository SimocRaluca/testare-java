package ro.tss;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        System.out.println("Introdu distanta:");
        double distanta = scanner.nextDouble();

        System.out.println("Introdu greutatea:");
        double greutate = scanner.nextDouble();

        System.out.println("Client premium? (true/false):");
        boolean premium = scanner.nextBoolean();

        double rezultat = calculator.calculeazaTaxa(distanta, greutate, premium);

        System.out.println("Taxa finala este: " + rezultat);

        scanner.close();
    }
}