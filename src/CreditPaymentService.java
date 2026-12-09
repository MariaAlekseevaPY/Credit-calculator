public class CreditPaymentService {
    public int calculate(int sum, double yearlyInterest, int months) {
        double monthlyInterest = yearlyInterest / 12 / 100;
        int monthlyPayment = (int) (sum * monthlyInterest * Math.pow((1 + monthlyInterest), months) / (Math.pow((1 + monthlyInterest), months) - 1));
        return monthlyPayment;
    }
}
