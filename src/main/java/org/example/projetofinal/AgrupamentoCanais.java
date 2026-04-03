package org.example.projetofinal;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;



/**
 * Dada a lista de transações, agrupe-as pelo seu respectivo canal (ATM,
 * Online).
 * Exemplo
 * Entrada: (Lista padrão Aula 04)
 * Saída:
 * ATM: [TX000001, TX000002]
 * Online: [TX000003, TX000004, TX000005]
 */


public class AgrupamentoCanais {

    public static void main(String[] args) throws IOException {

        // Agrupa as transacoes pelo canal
        Map<Channel, List<Transaction>> txAgrupadasPorCanal = LeitorCSV.lerTransacoes()
                .collect(Collectors.groupingBy(Transaction::getChannel));

        // Percorre cada canal e imprime os IDs das transacoes
        for (Channel channel : txAgrupadasPorCanal.keySet()) {
            List<String> transactions = txAgrupadasPorCanal.get(channel)
                    .stream()
                    .map(Transaction::getTransactionId) // peaga apenas o ID
                    .toList();

            System.out.println("%s: %s".formatted(channel, transactions));
        }
    }
}
