//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int creditcardbalance= 5000;
        double interestrate= 17.0;
        double interestamount= creditcardbalance * interestrate;
        System.out.println("The interest amount after one month: " + interestamount);

        double nextmonthbalance= 85000.0;
        double nextmonthinterestrate= 17.0;
        double nextmonthinterestamount= nextmonthbalance * nextmonthinterestrate;
        System.out.println("The interest amount after the two month: " + nextmonthinterestamount);
    }
}