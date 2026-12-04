package com.kelompok.segitiga;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SegitigaInputTest {

    static Stream<Arguments> dataInput() {
        return Stream.of(
            // bukan angka
            Arguments.of(new String[]{"abc", "4", "5"}, "INPUT TIDAK VALID"),
            // kurang dari 3 nilai
            Arguments.of(new String[]{"3", "4"}, "INPUT TIDAK VALID"),
            // kosong
            Arguments.of(new String[]{}, "INPUT TIDAK VALID"),
            // input teks yang valid
            Arguments.of(new String[]{"3", "4", "5"}, "SIKU-SIKU")
        );
    }

    @ParameterizedTest(name = "input {index} -> {1}")
    @MethodSource("dataInput")
    void inputMentah(String[] input, String expected) {
        assertEquals(expected, Segitiga.klasifikasi(input));
    }
}