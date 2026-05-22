package com.Felipe.Teste;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName(("Testes de Matematica Operacao Simples"))
public class MatematicaSimplesTest {

    MatematicaSimples math;

    @BeforeAll
    static void setup(){
        System.out.println("Escrevendo antes do metodo");

    }
    @AfterAll
    static void down(){
        System.out.printf("Escrevendo depois do metodo");
    }
    @BeforeEach
    void beforeEachMethod(){
        math = new MatematicaSimples();
        System.out.printf("Escrevendo o metodo antes da linha");
    }
    @AfterEach
    void afterEachMethod(){
        math = new MatematicaSimples();
        System.out.printf("Escrevendo o metodo depois da linha ");
    }
    @Test
    @DisplayName("Test 6.2 + 2 = 8.2")
    void testeSoma(){
        System.out.println("Test 6.2 + 2 = 8.2");
        /// AAA Arange, Act, Assert

        double firstNumber = 6.2;
        double secundNumber = 2;
        double expected = 8.2;

        // When/ Act
        Double actual = math.sum(firstNumber,secundNumber);

        //Then
        assertEquals(expected,actual,
                () -> firstNumber + "+ " + secundNumber +
                 "Valor incorreto !" + expected + "!");
    }
    @Test
    @DisplayName("Test 5 * 2 = 10")
    void testeMultiplicacao() {
        System.out.println("Test 5 * 2 = 10");
        /// AAA Arange, Act, Assert

        double firstNumber = 5;
        double secundNumber = 2;
        double expected = 10;

        // When/ Act
        Double actual = math.multiplication(firstNumber, secundNumber);

        //Then
        assertEquals(expected, actual,
                () -> firstNumber + "+ " + secundNumber +
                        "Valor incorreto !" + expected + "!");
    }
}
