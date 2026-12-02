package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws Exception {
        DaySales sales = new DaySales();

        Runnable[] counters = {
            new DineInCounter(new String[] {"Pizza", "Soup", "Sushi", "Pasta"}, sales),
            new OnlineCounter(new String[] {"Soup", "Pasta", "Burger", "Pizza"}, sales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], String.valueOf(call(counters[i], "getName")));
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (Runnable c : counters) {
            int bills = ((Number) call(c, "getBills")).intValue();
            int rejected = ((Number) call(c, "getRejected")).intValue();
            Object name = call(c, "getName");
            Object amount = call(c, "getAmount");
            System.out.println(name + ": " + bills + " bill(s), "
                + rejected + " rejected, Rs. " + amount);
            totalRejected += rejected;
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }

    private static Object call(Object target, String method) throws ReflectiveOperationException {
        return target.getClass().getMethod(method).invoke(target);
    }
}
