import java.math.BigDecimal;

public class Task4 {

    public static void main(String[] args) {

        double netPrice = 9.99;
        double vatRate = 0.23;

        double grossPrice = netPrice * (1 + vatRate);
        double totalGross = grossPrice * 10000;
        double totalNet = totalGross / (1 + vatRate);

        System.out.println("Using double:");
        System.out.println("Gross price: " + grossPrice);
        System.out.println("Total gross (10000 pcs): " + totalGross);
        System.out.println("Total net: " + totalNet);

        BigDecimal net = new BigDecimal("9.99");
        BigDecimal vat = new BigDecimal("0.23");

        BigDecimal gross = net.multiply(vat.add(BigDecimal.ONE));
        BigDecimal totalGrossBD = gross.multiply(new BigDecimal("10000"));
        BigDecimal totalNetBD = totalGrossBD.divide(vat.add(BigDecimal.ONE));

        System.out.println("\nUsing BigDecimal:");
        System.out.println("Gross price: " + gross);
        System.out.println("Total gross (10000 pcs): " + totalGrossBD);
        System.out.println("Total net: " + totalNetBD);

        System.out.println("\nConclusion: BigDecimal is more precise for financial calculations.");
    }
}
