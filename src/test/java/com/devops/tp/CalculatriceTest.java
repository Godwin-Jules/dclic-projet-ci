package com.devops.tp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatriceTest {

    private final Calculatrice calculatrice = new Calculatrice();

    @Test
    void testAdditionner() {
        assertEquals(5, calculatrice.additionner(2, 3), "2 + 3 doit être égal à 5");
    }

    @Test
    void testSoustraire() {
        assertEquals(4, calculatrice.soustraire(7, 3), "7 - 3 doit être égal à 4");
    }
}
