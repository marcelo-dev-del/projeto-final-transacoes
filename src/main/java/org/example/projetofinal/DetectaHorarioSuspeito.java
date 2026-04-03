
package org.example.projetofinal;

import java.io.IOException;

/** Aqui eu filtrei as transações feitas após as 18 horas, considerando como horário suspeito  e mostrei os IDs no console*/

public class DetectaHorarioSuspeito {

    public static void main(String[] args) throws IOException {

        LeitorCSV.lerTransacoes()
                .filter(t -> t.getTimestamp().getHour() >= 18)
                .map(Transaction::getTransactionId)
                .forEach(System.out::println);
    }
}