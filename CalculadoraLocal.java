package com.calculadora.ejb;

import javax.ejb.Local;

/**
 * Interfaz local del EJB de Calculadora.
 *
 * <p>Anotada con {@code @Local} para ser consumida por componentes
 * que se ejecutan dentro del <strong>mismo contenedor EJB</strong>
 * (en este proyecto, el {@code CalculadoraServlet}).</p>
 *
 * <p>Al usar la interfaz local la llamada es directa en memoria,
 * sin serialización ni red, lo que la hace más eficiente que
 * la interfaz remota para comunicación intra-contenedor.</p>
 *
 * <p><b>Patrón MVC:</b> forma parte del <em>Modelo</em>.
 * Define el contrato de negocio que el Controlador invoca.</p>
 *
 * @see CalculadoraBean
 * @see CalculadoraRemote
 */
@Local
public interface CalculadoraLocal {

    /**
     * Suma dos números reales.
     * @param a sumando
     * @param b sumando
     * @return a + b
     */
    double sumar(double a, double b);

    /**
     * Resta el segundo número al primero.
     * @param a minuendo
     * @param b sustraendo
     * @return a - b
     */
    double restar(double a, double b);

    /**
     * Multiplica dos números reales.
     * @param a primer factor
     * @param b segundo factor
     * @return a * b
     */
    double multiplicar(double a, double b);

    /**
     * Divide el primer número entre el segundo.
     * @param a dividendo
     * @param b divisor (distinto de cero)
     * @return a / b
     * @throws ArithmeticException si b es cero
     */
    double dividir(double a, double b);

    /**
     * Calcula el resto de la división entera (módulo).
     * @param a dividendo
     * @param b divisor (distinto de cero)
     * @return a % b
     * @throws ArithmeticException si b es cero
     */
    double modulo(double a, double b);

    /**
     * Eleva un número al cuadrado. Operación unaria.
     * @param a base
     * @return a * a
     */
    double cuadrado(double a);
}
