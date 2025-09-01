package ch.bbw.et;

import ch.bbw.et.person.Person;
import ch.bbw.et.vehicle.Auto;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Erjon", 18);
        Auto auto = new Auto("Ford Mondeo", person);

        auto.drive();
    }
}