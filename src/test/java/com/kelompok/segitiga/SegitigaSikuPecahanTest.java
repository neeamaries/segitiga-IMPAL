/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompok.segitiga;

/**
 *
 * @author Ailah Faizah
 */
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SegitigaSikuPecahanTest {

    @ParameterizedTest(name = "siku-siku ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        // sisi miring di posisi c, a, dan b
        "3, 4, 5, SIKU-SIKU",
        "5, 3, 4, SIKU-SIKU",
        "4, 5, 3, SIKU-SIKU",
        // siku-siku dengan sisi pecahan
        "1.5, 2.0, 2.5, SIKU-SIKU"
    })
    void sikuSiku(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }

    @ParameterizedTest(name = "toleransi ({0}, {1}, {2}) -> {3}")
    @CsvSource({
        // dalam toleransi 1%
        "2.99, 3.01, 3.00, SAMA SISI",
        "5.00, 5.04, 8.00, SAMA KAKI",
        // sedikit di luar toleransi 1%
        "3.00, 3.00, 3.04, SAMA KAKI",
        "100.0, 101.1, 150.0, SEMBARANG"
    })
    void pecahanToleransi(double a, double b, double c, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(a, b, c));
    }
}