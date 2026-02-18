//Snack 3: Registro Studenti
//Crea una classe RegistroStudenti che rappresenti un registro di studenti. Utilizza un array privato per memorizzare oggetti Studente 
// (creati nello Snack 1). Implementa un costruttore senza parametri per inizializzare il registro vuoto e un metodo pubblico per aggiungere studenti al registro.
//  Aggiungi un metodo che stampi la lista degli studenti, senza utilizzare metodi helper.

package snack3;

import snack1.Studente;

public class RegistroStudenti {

    private Studente[] registro;

    public RegistroStudenti() {
        this.registro = new Studente[0];
    }

    public void addStudente(Studente studente) {
        Studente[] newRegistro = new Studente[this.registro.length + 1];
        for (int i = 0; i < registro.length; i++) {
            newRegistro[i] = registro[i];
        }
        newRegistro[registro.length] = studente;
        this.registro = newRegistro;
    }

    public Studente[] getRegistro() {
        return registro;
    }

    public void printRegistro() {
        for (int i = 0; i < registro.length; i++) {
            System.out.println(registro[i].getValues());
        }
    }

}
