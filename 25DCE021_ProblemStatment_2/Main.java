
public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();

        Counter[] counters = {
            new DineInCounter( new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, sales ),
            new OnlineCounter( new String[]{"Soup", "Pasta", "Burger", "Pizza"}, sales)
        };

        Thread[] t = new Thread[2];

        for (int i = 0; i < counters.length; i++) {
            t[i] = new Thread(counters[i], counters[i].getName());
            t[i].start();
        }

        for (int i = 0; i < t.length; i++) {
            t[i].join();
        }

        int trejected = 0;
        System.out.println("\nDay Summary ..................\n");

        for (Counter c : counters) {
            System.out.println(c.getName() + ":"+c.getBills()+"bill(s),"+c.getRejected()+"rejected, Rs." + c.getAmount());
            trejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + trejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
