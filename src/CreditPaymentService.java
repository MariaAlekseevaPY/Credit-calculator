public class CreditPaymentService {
    public int calculate(int sum, double yearlyInterest, int months) {
// ЕП = С × ПС × (1 + ПС)ⁿ / ((1 + ПС)ⁿ – 1)
    double monthlyInterest = yearlyInterest / 12 / 100;
    int monthlyPayment = (int) (sum * monthlyInterest * Math.pow((1 + monthlyInterest), months) / (Math.pow((1 + monthlyInterest), months) - 1));
    return (int) monthlyPayment;
    };
}

