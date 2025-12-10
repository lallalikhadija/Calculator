package com.patxi.calculator;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class CalculatorTest {

    @Test
    void add_devraitRetournerSommeDesDeuxNombres() {
        // ARRANGE (Préparer)
        Calculator calc = new Calculator();

        // ACT (Agir)
        int resultat = calc.add(2, 3);

        // ASSERT (Vérifier)
        assertThat(resultat).isEqualTo(5);
    }

    @Test
    void divide_devraitRetournerDivisionEntiere() {
        Calculator calc = new Calculator();

        int resultat = calc.divide(6, 3);

        assertThat(resultat).isEqualTo(2);
    }
}