package com.kelompok.segitiga;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SegitigaBatasTest {

    @ParameterizedTest(name = "a+b=c ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        // sisi terbesar = jumlah dua sisi lain, di posisi c, b, dan a
        "1, 2, 3, BUKAN SEGITIGA",
        "1, 3, 2, BUKAN SEGITIGA",
        "3, 1, 2, BUKAN SEGITIGA"
    })
    void tepatDiBatas(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }

    @ParameterizedTest(name = "a+b<c ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        // sisi terbesar > jumlah dua sisi lain, di posisi c, b, dan a
        "1, 2, 4, BUKAN SEGITIGA",
        "1, 4, 2, BUKAN SEGITIGA",
        "4, 1, 2, BUKAN SEGITIGA"
    })
    void melebihiBatas(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }

    @ParameterizedTest(name = "tepat di atas batas ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        "1, 2, 2.99, SEMBARANG",
        "1, 2.99, 2, SEMBARANG",
        "2.99, 1, 2, SEMBARANG"
    })
    void tepatDiAtasBatas(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }
}