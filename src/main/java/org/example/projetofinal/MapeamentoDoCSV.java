package org.example.projetofinal;

import java.io.IOException;

public class MapeamentoDoCSV {

    /**Aqui eu apenas li o arquivo CSV e imprimi as transações no console,
     * para garantir que o mapeamento estava funcionando antes de continuar o restante do projeto
     */
    public static void main(String[] args) throws IOException {
        LeitorCSV.lerTransacoes()
                .forEach(System.out::println);
    }
}




