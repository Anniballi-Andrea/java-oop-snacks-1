package snack2;

import java.math.BigDecimal;
import java.util.Random;

public class ContoBancario {

    private int countNumber;
    private BigDecimal balance;

    public ContoBancario() {
        Random rand = new Random();
        this.countNumber = rand.nextInt(999999);
        this.balance = new BigDecimal(0);

    }

    public int getCountNumber() {
        return this.countNumber;
    }

    public void setBalance(BigDecimal value) {
        if (value.compareTo(BigDecimal.ZERO) > 0) {
            this.balance = value;
        }
    }

    public BigDecimal getBalance() {
        return this.balance;
    }

    public void addBalance(BigDecimal value) {
        if (value.compareTo(BigDecimal.ZERO) >= 0) {
            this.balance = this.balance.add(value);
        } else {
            System.out.println("inserisci un valore positivo");
        }

    }

    public void removeBalance(BigDecimal value) {
        if (value.compareTo(BigDecimal.ZERO) >= 0) {
            this.balance = this.balance.subtract(value);
        } else {
            System.out.println("inserisci un valore positivo");
        }

    }

}
