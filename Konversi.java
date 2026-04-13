package com.andika.overloading_and_overriding;

class Konversi {

    // Method 1: konversi cm ke meter
    double ubah(int cm) {
        return cm / 100.0; // cm ke meter
    }

    // Method 2: konversi meter ke cm
    int ubah(double meter) {
        return (int)(meter * 100); // meter ke cm
    }

    // Method 3: konversi cm ke km
    double ubah(int cm, boolean keKm) {
        if (keKm) {
            return cm / 100000.0; // cm ke km
        }
        return cm; // kalau false, tidak diubah
    }
}