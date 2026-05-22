package com.Felipe.Teste;

public class Filme {
    public String Filme(int idade, String faixaEtaria) {
        if (idade == 18 && faixaEtaria == "mais 18") {
            return "Pode passar";
        }
        else if (faixaEtaria == "L") {
            return "Pode passar";
        }
        else{
            return "Não pode passar";
        }
    }
}
