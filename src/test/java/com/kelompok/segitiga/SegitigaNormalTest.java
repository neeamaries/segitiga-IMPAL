package com.kelompok.segitiga;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SegitigaNormalTest {

    @ParameterizedTest(name = "a={0}, b={1}, c={2} -> {3}")
    @CsvSource({
        "3, 4, 6, SEMBARANG",
        "5, 6, 7, SEMBARANG",
        "5, 5, 5, SAMA SISI",
        "1, 1, 1, SAMA SISI",
        "5, 5, 3, SAMA KAKI",
        "5, 3, 5, SAMA KAKI",
        "3, 5, 5, SAMA KAKI"
    })
    void klasifikasiNormal(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }
}