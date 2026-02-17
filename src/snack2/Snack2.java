package snack2;

import java.math.BigDecimal;
import java.util.Scanner;

public class Snack2 {
    public static void main(String[] args) {

        ContoBancario utente = new ContoBancario();

        Scanner money = new Scanner(System.in);
        System.out.println("deposita denaro");
        BigDecimal addMoney = money.nextBigDecimal();

        utente.addBalance(addMoney);

        System.out.println("quanto vuoi ritirare?");
        BigDecimal removeMoney = money.nextBigDecimal();
        money.close();

        utente.removeBalance(removeMoney);

        System.out.println("Numero di conto: " + utente.getCountNumber());

        System.out.println("Saldo conto: " + utente.getBalance() + " E");

    }
}
