package com.andika.overloading_and_overriding;

public class Main {
    public static void main(String[] args) {
        User u1 = new Admin();
        User u2 = new Guest();

        u1.login(); // versi Admin
        u2.login(); // versi Guest
    }
}