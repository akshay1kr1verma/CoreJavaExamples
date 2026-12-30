package org.example.java25;

import java.util.List;

public class StructuredTaskScope {
    private static final ScopedValue<String> TENANT_ID = ScopedValue.newInstance();
    private static final ScopedValue<String> TRACE_ID = ScopedValue.newInstance();

    public static void main(String[] args) throws Exception {
        String output = ScopedValue.where(TENANT_ID, "tenant1")
                .where(TRACE_ID, "trace1")
                .call(() -> {
                    try (var scope = java.util.concurrent.StructuredTaskScope.open()) {
                        java.util.concurrent.StructuredTaskScope.Subtask<String> task1 =
                                scope.fork(StructuredTaskScope::loadCustomerProfile);
                        java.util.concurrent.StructuredTaskScope.Subtask<List<String>> task2 =
                                scope.fork(StructuredTaskScope::loadOrderItems);

                        scope.join();
                        return task1.get() + " | Items: " + task2.get();
                    }
                });

        System.out.println(output);
    }

    private static String loadCustomerProfile() {
        return "Profile[tenant=" + TENANT_ID.get() + ", trace=" + TRACE_ID.get() + "]";
    }

    private static List<String> loadOrderItems() {
        System.out.println("Fetching items for tenant: " + TENANT_ID.get());
        return List.of("Laptop", "Docking Station");
    }
}
