package org.example.projetofinal;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class VolumePorCanal {

    public static void main(String[] args) throws IOException {

        Map<Channel, Integer> contador = new HashMap<>();

        for (Transaction t : LeitorCSV.lerTransacoes().toList()) {

            Channel canal = t.getChannel();

            if (contador.containsKey(canal)) {
                contador.put(canal, contador.get(canal) + 1);
            } else {
                contador.put(canal, 1);
            }
        }

        for (Channel canal : contador.keySet()) {
            System.out.println(canal + ": "
                    + contador.get(canal) + " transações");
        }
    }
}

