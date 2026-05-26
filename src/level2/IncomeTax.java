package level2;

import java.util.Scanner;

/**
 * Bai 1: Tinh thue thu nhap ca nhan
 * 0-5tr: 5% | 5-10tr: 10% | 10-18tr: 15% | 18-32tr: 20%
 * 32-52tr: 25% | 52-80tr: 30% | >80tr: 35%
 */
public class IncomeTax {

    public static double calculateTax(double income) {
        double tax = 0;
        double remaining = income;

        double[] thresholds = {5_000_000, 5_000_000, 8_000_000, 14_000_000, 20_000_000, 28_000_000};
        double[] rates = {0.05, 0.10, 0.15, 0.20, 0.25, 0.30, 0.35};

        for (int i = 0; i < thresholds.length; i++) {
            if (remaining <= 0) break;
            double taxable = Math.min(remaining, thresholds[i]);
            tax += taxable * rates[i];
            remaining -= taxable;
        }

        if (remaining > 0) {
            tax += remaining * rates[6];
        }

        return tax;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap thu nhap hang nam (VND): ");
        double income = scanner.nextDouble();
        double tax = calculateTax(income);
        System.out.printf("So thue phai tra: %.0f VND%n", tax);
        scanner.close();
    }
}
