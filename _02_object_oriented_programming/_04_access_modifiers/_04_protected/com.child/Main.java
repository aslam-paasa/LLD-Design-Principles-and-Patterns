/**
 * Protected:
 * - A protected member can be accessed:
 *   1. Inside the same class.
 *   2. Inside any class of the same package.
 *   3. Inside a subclass from the same package.
 *   4. Inside a subclass from a different package.
 *
 * Note:
 * - Outside the package, protected access is allowed through inheritance.
 * - It is not freely accessible through any parent-class object.
 */

package com.child;

public class Main {
    public static void main(String[] args) {

        Child child = new Child();

        /* Accessible through inherited member inside subclass */
        child.printPassword();
    }
}