package org.example.java25;

import java.lang.ScopedValue;

public class ScopeValuesTest {

    private static final ScopedValue<String> USER_ID = ScopedValue.newInstance();
    public static void main(String[] args) {
        ScopedValue.where(USER_ID, "userId").run(() -> {
            processOrder();
            ScopedValue.where(USER_ID, "system_Admin").run(() -> {
                auditOrder();
            });
            processOrder();
        });
    }

    public static void processOrder() {
        if(USER_ID.isBound()) {
            System.out.println("user value : " + USER_ID.get());
        }
    }

    public static void auditOrder() {
        if(USER_ID.isBound()) {
            System.out.println("user audit value : " + USER_ID.get());
        }
    }
}
