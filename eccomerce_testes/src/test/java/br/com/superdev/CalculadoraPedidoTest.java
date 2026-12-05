package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandPrecoDezEQuantidadeTres(){
        CalculadoraPedido calculadora = new CalculadoraPedido();

        double subtotal = calculadora.calcularSubtotal(10.00, 3);

        assertEquals(30.00, subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalQuandoPrecoDezenoveENoventaQuantidadeDois(){
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calcularSubtotal(19.90, 2);
        assertEquals(39.80, subtotal, 0.001);
    }

    @Test
    void deveCalcularSubtotalPrecoDozeCinquentaQuantidadeTres() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calculadoraSubtotal(12.50, 3);
        assertEquals(37.50, subtotal, 0.001)
    }
}
