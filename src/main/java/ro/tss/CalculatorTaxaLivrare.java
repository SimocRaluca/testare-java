package ro.tss;

public class CalculatorTaxaLivrare {

    public double calculeazaTaxa(double distantaKm, double greutateKg, boolean clientPremium) {

        if (distantaKm <= 0) {
            throw new IllegalArgumentException("Distanta trebuie sa fie pozitiva.");
        }

        if (greutateKg <= 0) {
            throw new IllegalArgumentException("Greutatea trebuie sa fie pozitiva.");
        }

        double taxa = 10;

        if (distantaKm > 10) {
            taxa += (distantaKm - 10) * 1.5;
        }

        if (greutateKg > 5) {
            taxa += (greutateKg - 5) * 2;
        }

        if (clientPremium) {
            taxa = taxa * 0.8;
        }

        return taxa;
    }
}