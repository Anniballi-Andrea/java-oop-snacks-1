package snack3;

import java.util.Scanner;

import snack1.Studente;

public class Snack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        RegistroStudenti primaA = new RegistroStudenti();

        boolean add = true;
        int i = 1;
        while (add) {
            System.out.println("inserisci il nome del alunno numero " + i);
            String name = input.next();

            System.out.println("inserisci il cognome del alunno numero " + i);
            String surname = input.next();

            System.out.println("inserisci l'età del alunno numero " + i);
            int age = input.nextInt();

            Studente studente = new Studente(name, surname, age);

            primaA.addStudente(studente);

            System.out.println("vuoi aggiungerne un altro? si o no");
            String state = input.next();

            if (state.toLowerCase().equals("no")) {
                add = false;
            }
            i++;
        }

        input.close();

        primaA.printRegistro();
        // System.out.println("nel registro ci sono " + primaA.getRegistro().length + "
        // studenti");
    }
}
