/**
 * Aggregation:
 * - "Has-a" relationship.
 * - A whole has parts, but the parts can exist independently of the whole.
 * - Parts are created outside the whole and passed to it.
 * - Parts can be shared between multiple wholes or moved to another whole.
 *
 * Example:
 *        Hospital ◇──────── Doctors
 *           1                   *
 *
 * - Hospital has multiple Doctors.
 * - Doctor is a member/part of Hospital.
 * - Doctor can exist without Hospital.
 * - Doctor can work in multiple Hospitals.
 */

/**
 * Association vs Aggregation:
 * a. Association: 
 *    - Doctor treats Patient.
 *    - Both objects simply interact with each other.
 *
 * b. Aggregation: 
 *    - Hospital has Doctors.
 *    - Doctors are represented as members/parts of Hospital.
 *
 * Note:
 * - Association and Aggregation can have the same Java code.
 * - Difference is in the meaning of their relationship.
 * - Association: Objects interact with each other.
 * - Aggregation: One object has other objects as its parts.
 */

import java.util.ArrayList;
import java.util.List;


class Doctor {
    String name;

    Doctor(String name) {
        this.name = name;
    }
}


class Hospital {
    String name;
    List<Doctor> doctors = new ArrayList<>();

    Hospital(String name) {
        this.name = name;
    }

    /* Aggregation: Hospital groups existing Doctor objects */
    void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    void displayDoctors() {
        System.out.println("Doctors in " + name + ":");

        for (Doctor doctor : doctors) {
            System.out.println(doctor.name);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        /* Doctors are created independently */
        Doctor d1 = new Doctor("Ahmed");
        Doctor d2 = new Doctor("John");

        /* Hospitals are created independently */
        Hospital h1 = new Hospital("City Hospital");
        Hospital h2 = new Hospital("Metro Hospital");

        /**
         * Doctors come from OUTSIDE. Department doesn't create them.
         * Department khatm kr dene se doctors khatm ni ho jaate.
         * This is aggregation.
         */
        h1.addDoctor(d1);
        h1.addDoctor(d2);

        /* Same Doctor can be part of multiple Hospitals */
        h2.addDoctor(d1);

        h1.displayDoctors();
        h2.displayDoctors();

        /* Doctor can exist independently of Hospital */
        System.out.println("\nDoctor exists independently: " + d1.name);
    }
}