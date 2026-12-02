package kitchen.model;

import kitchen.Menu;

public abstract class Counter implements Runnable {
    public interface DaySales {
        int issueBill(int price);
    }

    private final String name;
    private final String[] items;
    private final DaySales sales;

    private int bills;
    private int rejected;
    private int amount;

    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    protected abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();   
                int billNo = sales.issueBill(price);           
                bills++;                                        
                amount += price;
                System.out.println(String.format("B%02d", billNo) + " "
                        + name + " " + item + " Rs. " + price); 
            } catch (Exception e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            }
        }
    }

    public String getName()  { return name; }
    public int getBills()    { return bills; }
    public int getRejected() { return rejected; }
    public int getAmount()   { return amount; }
}
