package com.kelompok.segitiga;

import java.util.Arrays;

public class Segitiga {
    static final double TOLERANSI = 0.01;

    static boolean sama(double x, double y) {
        return Math.abs(x - y) <= TOLERANSI * Math.max(x, y);
    }

    public static String klasifikasi(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) return "BUKAN SEGITIGA";

        double max = Math.max(a, Math.max(b, c));
        if (max >= (a + b + c) - max) return "BUKAN SEGITIGA";

        boolean ab = sama(a, b), bc = sama(b, c), ac = sama(a, c);
        if (ab && bc && ac) return "SAMA SISI";
        if (ab || bc || ac) return "SAMA KAKI";

        double[] s = {a, b, c};
        Arrays.sort(s);
        if (sama(s[2] * s[2], s[0] * s[0] + s[1] * s[1])) return "SIKU-SIKU";
        return "SEMBARANG";
    }

    // untuk input mentah: bukan angka atau kurang dari 3 nilai
    public static String klasifikasi(String... nilai) {
        if (nilai == null || nilai.length != 3) return "INPUT TIDAK VALID";
        try {
            return klasifikasi(Double.parseDouble(nilai[0]),
                               Double.parseDouble(nilai[1]),
                               Double.parseDouble(nilai[2]));
        } catch (NumberFormatException e) {
            return "INPUT TIDAK VALID";
        }
    }
}