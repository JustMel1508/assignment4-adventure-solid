package org.example.interfaces;
public interface Validatable {
    void validate();
    default void check() {
        System.out.println("Validation check started...");
        validate();
    }
    static boolean isNotNull(Object o) {
        return o != null;
    }
}