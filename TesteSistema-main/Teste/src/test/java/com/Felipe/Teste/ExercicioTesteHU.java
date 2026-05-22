package com.Felipe.Teste;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class ExercicioTesteHU {

    @Test
    @DisplayName("Exercicio desconto loja")
    void TesteHU(){
        System.out.println("Teste aplicacao de desconto acima de 500");
        double valor = 2000;
        double expected = 900;
        double resultado = 0;
        double desconto = 0;

        if(valor > 500){
            desconto = (valor * 0.1);
            resultado = valor - desconto;
        }else {
            resultado = valor;
            System.out.println("O valor n e maior que R$500,00. Valor atual: " + valor);
        }
        Double actual = Desconto500Conto.teste(valor,desconto,resultado);
        double finalResultado = resultado;
        assertEquals(expected,resultado,() -> valor + "ㅤ->ㅤ" + "O valor esta incorreto!" + " | " + "O valor esperado e -> " +expected+"!" + "-> O resultado esperado e " + finalResultado + " |");
    }

    /**
     *Como Cliente da loja
     * Quero receber desconto em compras acima de R$500,0
     * Para economizar em pedidos maiores
     *
     * RN001 - se o valor da compra for maior que R$500,0 -> aplicar 10% de desconto
     * se nao, nao aplica o desconto.     *
     */
}
