public class Main {
    public static void main(String[] args)
    {
        // declarations
        final double intial_balance = 5000;
        final double RATE = .17;
        double month1;
        double month2;
        double interest1;
        double interest2;
        // calculate month 1
        interest1 = intial_balance * RATE;
        month1 = intial_balance * RATE + intial_balance;
        System.out.println("After 1 month the interest is " + interest1 + ".");
        System.out.println("After 1 month the total balance is " + month1 + ".");

        // calculate month 2
        interest2 = month1 * RATE;
        month2 = intial_balance + month1 * RATE;
        System.out.println("After 2 months the interest is " + interest2 + ".");
        System.out.println("After 2 months the total balance is " + month2 + ".");
    }

}
