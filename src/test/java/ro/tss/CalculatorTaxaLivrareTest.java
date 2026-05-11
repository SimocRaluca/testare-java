package ro.tss;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;


public class CalculatorTaxaLivrareTest {

    @Test
    public void taxaPentruDistantaMicaSiGreutateMica() {
        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        double rezultat = calculator.calculeazaTaxa(5, 2, false);

        assertEquals(10, rezultat, 0.001);
    }

    @Test
    public void taxaPentruDistantaMare() {
        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        double rezultat = calculator.calculeazaTaxa(20, 2, false);

        assertEquals(25, rezultat, 0.001);
    }

    @Test
    public void taxaPentruGreutateMare() {
        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        double rezultat = calculator.calculeazaTaxa(5, 10, false);

        assertEquals(20, rezultat, 0.001);
    }

    @Test
    public void taxaPentruClientPremium() {
        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        double rezultat = calculator.calculeazaTaxa(5, 2, true);

        assertEquals(8, rezultat, 0.001);
    }

    @Test
    public void distantaZeroAruncaExceptie() {
        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculeazaTaxa(0, 2, false);
        });
    }

    @Test
    public void greutateZeroAruncaExceptie() {
        CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculeazaTaxa(5, 0, false);
        });
    }

@Test
public void taxaMinima() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(5, 3, false);

    assertEquals(10, rezultat);
}
@Test
public void taxaPentruDistantaExactLaLimita() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(10, 2, false);

    assertEquals(10, rezultat, 0.001);
}

@Test
public void taxaPentruGreutateExactLaLimita() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(5, 5, false);

    assertEquals(10, rezultat, 0.001);
}

@Test
public void taxaPentruDistantaSiGreutateMari() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(20, 10, false);

    assertEquals(35, rezultat, 0.001);
}
@Test
public void distantaImediatPesteLimita() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(11, 2, false);

    assertEquals(11.5, rezultat, 0.001);
}

@Test
public void greutateImediatPesteLimita() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(5, 6, false);

    assertEquals(12, rezultat, 0.001);
}

@Test
public void distantaSiGreutateMariCuPremium() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(20, 10, true);

    assertEquals(28, rezultat, 0.001);
}
}