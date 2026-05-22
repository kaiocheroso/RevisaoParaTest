package com.Felipe.Teste;

public class Desconto500Conto {

    public static double teste(Double valor, Double resultado, Double desconto ){

        if (valor > 500) {
            desconto = (valor * 0.1);
            resultado = valor - desconto;
        } else {
            resultado = valor;
            System.out.println("O valor n e maior que R$500,00. Valor atual: " + valor);
        }

        return 0;
    }
}
