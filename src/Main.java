import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your amount of rubles:");
        double rub = scan.nextDouble();
        System.out.println("Choose currency to convert (usd/eur/sgd):");
        String currency = scan.next();
        if (currency.equals("usd")) {
            System.out.println("On September 6th 2025, " + rub + " rubles equals to " + rubToUsd(rub) + " USD");
        } else if (currency.equals("eur")) {
            System.out.println("On September 6th 2025, " + rub + " rubles equals to " + rubToEur(rub) + " EUR");
        } else if (currency.equals("sgd")) {
            System.out.println("On September 6th 2025, " + rub + " rubles equals to " + rubToSgd(rub) + " SGD");
        } else {
            System.out.println("Incorrect value!");
        }
    }

    static double rubToUsd(double rub) {
        return Math.floor(rub * 0.012 * 100.00)/100.00;
    }

    static double rubToEur(double rub) {
        return Math.floor(rub * 0.01 * 100.00)/100.00;
    }

    static double rubToSgd(double rub) {
        return Math.floor(rub * 0.016 * 100.00)/100.00;
    }

}
