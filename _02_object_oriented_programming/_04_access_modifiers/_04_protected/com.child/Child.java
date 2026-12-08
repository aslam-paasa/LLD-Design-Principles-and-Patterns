package com.child;

import com.parent.Parent;

public class Child extends Parent {
    public void printPassword() {
        /* Accessible: Child inherits protected member from Parent */
        System.out.println(password);
    }
}