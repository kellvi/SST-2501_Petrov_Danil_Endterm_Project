package bank.strategy;

public class SavingsInterestStrategy implements InterestStrategy {

    @Override
    public double calculate(double balance) {
        return balance * 0.05;
    }
}
