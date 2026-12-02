public class DineInCounter extends Counter {
    public DineInCounter(String[] it, DaySales sales) {
        super("Dine-in", it, sales);
    }

    public int extraCharge() {
        return 20;
    }
}
