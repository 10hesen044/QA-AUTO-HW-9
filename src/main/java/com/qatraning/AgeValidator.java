package com.qatraning;

public class AgeValidator {

    public String checkAge(int age) {
        if (age < 0)
            throw new IllegalArgumentException("Yaş mənfi ola bilməz!");

        if (age < 18)
            return "Yetkinlik yaşına çatmayıb";

        return "Yetkindir";
    }
}
