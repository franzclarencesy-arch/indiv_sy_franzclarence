
package com.joysistvi.s12.discussion;

public class VariableScope {

    // Instance variable
    String name;

    // Static variable
    static int age = 10;

    public static void main(String[] args) {

        // Local variable
        float grade = 100.0f;

        // Instantiation
        VariableScope obj = new VariableScope();

        obj.name = "Winter";

        System.out.println(obj.name);
        System.out.println(age);
        System.out.println(grade);

        obj.blockScope();

        printAge();
    }

    static void printAge() {

        // Local variable
        float temp = 38.5f;

        VariableScope obj = new VariableScope();
        obj.name = "Fail";

        System.out.println(obj.name);
        System.out.println(age);
        System.out.println(temp);
    }

    void blockScope() {

        int year = 2026;
        int age = 0;

        if (year == 2026) {
            age = 26;
        } else if (year == 2027) {
            age = 27;
        }

        System.out.println(age);
    }
}
