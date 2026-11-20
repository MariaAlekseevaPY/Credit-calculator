public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        int sum = 1_000_000;
        double yearlyInterest = 9.99;
        int months = 12;
        int monthlyPayment = service.calculate(sum, yearlyInterest, months);
        System.out.println(monthlyPayment);
    }
}
