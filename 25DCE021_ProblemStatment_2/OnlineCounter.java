

public class OnlineCounter extends Counter {
    public OnlineCounter(String[] it, DaySales sales) {
        super("Online", it, sales);
    }

    public int extraCharge() {
        return 40;
    }
}
