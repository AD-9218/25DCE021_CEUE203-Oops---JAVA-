
public abstract class Counter implements Runnable {
    private String name;
    private String[] items;
    private DaySales sales;
    private int bills = 0;
    private int rej = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    public abstract int extraCharge();

    public void run() {
        for (String it : items) {
            try {
                int price = Menu.price(it) + extraCharge();
                Thread.sleep(100);
                int billNo = sales.issueBill(price);
                bills++;
                amount += price;

                System.out.println(String.format("B%02d", billNo)+" "+ name+" "+it+"Rs."+price);
            } 
            catch (ItemUnavailableException e) {
                rej++;
                System.out.println(name + "rej: " + e.getMessage());
            } 
            catch (InterruptedException e) {
                System.err.println(e.getMessage());
                return;
            }
        }
    }

    public String getName() {
         return name; 
        }
    public int getBills() { 
        return bills;
     }
    public int getRejected() { 
        return rej; 
    }
    public int getAmount() { 
        return amount;
     }
}
