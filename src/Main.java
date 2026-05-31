//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CurrencyConverter.setRate(26000);

        double usd = CurrencyConverter.toUSD(520000);

        System.out.println("USD = " + usd);
        System.out.println(CurrencyConverter.formatUSD(usd));
    }
}