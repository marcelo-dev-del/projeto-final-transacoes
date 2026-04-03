package org.example.projetofinal;

import java.io.IOException;
import java.util.IntSummaryStatistics;
import java.util.stream.Collectors;

/**Aqui eu gerei estatísticas das tentativas de login usando summarizingInt
 * ue calcula automaticamente soma, média, máximo e mínimo
 */

    public class EstatisticasAcesso {

        public static void main(String[] args) throws IOException {
            IntSummaryStatistics estatisticasDoLogin = LeitorCSV.lerTransacoes()
                    .collect(Collectors.summarizingInt(Transaction::getLoginAttempts));

            System.out.println(estatisticasDoLogin);
            System.out.println("Soma: %s | Média: %s"
                    .formatted(estatisticasDoLogin.getSum(), estatisticasDoLogin.getAverage()));
            System.out.println("Máximo: %s | Mínimo: %s"
                    .formatted(estatisticasDoLogin.getMax(), estatisticasDoLogin.getMin()));
        }
    }

