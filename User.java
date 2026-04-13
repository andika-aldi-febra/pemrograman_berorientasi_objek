package com.andika.overloading_and_overriding;

class User {
    void login() {
        System.out.println("Login sebagai user biasa"); // default
    }
}

class Admin extends User {
    @Override
    void login() {
        System.out.println("Login sebagai admin"); // override
    }
}

class Guest extends User {
    @Override
    void login() {
        System.out.println("Login sebagai tamu"); // override juga
    }
}