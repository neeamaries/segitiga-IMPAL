
package com.kelompok.segitiga;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SegitigaNormalTest {

    // Pengujian segitiga sembarang
    @ParameterizedTest(name = "Sembarang ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        "4, 5, 6, SEMBARANG",
        "5, 6, 4, SEMBARANG",
        "6, 4, 5, SEMBARANG"
    })
    void segitigaSembarang(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }

    // Pengujian segitiga sama sisi
    @ParameterizedTest(name = "Sama sisi ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        "3, 3, 3, SAMA SISI"
    })
    void segitigaSamaSisi(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }

    // Pengujian segitiga sama kaki dengan tiga urutan
    @ParameterizedTest(name = "Sama kaki ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        "5, 5, 6, SAMA KAKI",
        "5, 6, 5, SAMA KAKI",
        "6, 5, 5, SAMA KAKI"
    })
    void segitigaSamaKaki(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }
}
