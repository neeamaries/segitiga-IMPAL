package com.kelompok.segitiga;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SegitigaInvalidTest {

    @ParameterizedTest(name = "[{index}] ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        // Ada sisi bernilai 0 (3 urutan)
        "0, 4, 5, BUKAN SEGITIGA",
        "3, 0, 5, BUKAN SEGITIGA",
        "3, 4, 0, BUKAN SEGITIGA",
        // Ada sisi negatif (3 urutan)
        "-3, 4, 5, BUKAN SEGITIGA",
        "3, -4, 5, BUKAN SEGITIGA",
        "3, 4, -5, BUKAN SEGITIGA",
        // Semua sisi 0
        "0, 0, 0, BUKAN SEGITIGA"
    })
    void sisiNolAtauNegatifBukanSegitiga(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }
}