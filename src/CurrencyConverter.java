public class CurrencyConverter {
    private static double rate;


    public static double getRate() {
        return rate;
    }

    public static void setRate(double r) {
        if (r <= 0) {
            throw new IllegalArgumentException("Rate must be greater than 0");
        }
        rate = r;
    }
    public static double toUSD(int vnd){
        if (rate <= 0) {
            throw new IllegalArgumentException("Rate has not set");
        }
        return vnd/rate;
    }
    public static String formatUSD(double usd){
        return String.format("%.2f usd", usd);
    }
}
