package com.Felipe.Teste;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class FilmeTest {
    @Test

    void test(){
        Filme filme = new Filme();
        int idade = 18;
        String faixaEtaria = "mais 18";
        String expected = "Pode passar";
        String actual = filme.Filme(idade, faixaEtaria);
        assertEquals(expected,actual,() ->expected+"aiaiai");
        System.out.println("ta liberado vamoooo");
    }


    /**
     *Como cinema
     * eu quero bolquear a entrada para menores de idade
     * para seguir a classificação indicativa
     *
     * faixa etaria for igual a 18
     * permitir apenas  18+
     *
     * faixa etaria for igual
     * permitir todas idades
     */
}
