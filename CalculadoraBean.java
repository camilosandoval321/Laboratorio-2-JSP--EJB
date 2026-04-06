package com.calculadora.ejb;

import javax.ejb.Stateless;

/**
 * Stateless Session Bean — implementación de la lógica de negocio
 * de la calculadora.
 *
 * <h3>Patrón MVC — capa MODELO</h3>
 * <p>Este bean es el <em>Modelo</em> de la aplicación. Contiene
 * exclusivamente lógica de negocio (cálculos aritméticos) y no
 * conoce ni la Vista (JSP) ni el Controlador (Servlet).</p>
 *
 * <h3>¿Por qué @Stateless?</h3>
 * <p>Cada operación aritmética es independiente: no se necesita
 * mantener estado entre llamadas. {@code @Stateless} permite al
 * contenedor reutilizar instancias del bean en un pool, lo que
 * mejora el rendimiento y la escalabilidad.</p>
 *
 * <h3>Interfaces implementadas</h3>
 * <ul>
 *   <li>{@link CalculadoraLocal}  — para el Servlet (mismo contenedor)</li>
 *   <li>{@link CalculadoraRemote} — para clientes externos vía JNDI/RMI</li>
 * </ul>
 *
 * <h3>Operaciones disponibles</h3>
 * <ul>
 *   <li>Suma        (+)</li>
 *   <li>Resta       (-)</li>
 *   <li>Multiplicación (*)</li>
 *   <li>División    (/) — lanza excepción si divisor es cero</li>
 *   <li>Módulo      (%) — lanza excepción si divisor es cero</li>
 *   <li>Cuadrado    (x²) — operación unaria</li>
 * </ul>
 *
 * @see CalculadoraLocal
 * @see CalculadoraRemote
 */
@Stateless
public class CalculadoraBean implements CalculadoraLocal, CalculadoraRemote {

    /**
     * Suma dos números reales.
     * @param a sumando
     * @param b sumando
     * @return a + b
     */
    @Override
    public double sumar(double a, double b) {
        return a + b;
    }

    /**
     * Resta el segundo número al primero.
     * @param a minuendo
     * @param b sustraendo
     * @return a - b
     */
    @Override
    public double restar(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dos números reales.
     * @param a primer factor
     * @param b segundo factor
     * @return a * b
     */
    @Override
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * Divide el primer número entre el segundo.
     * @param a dividendo
     * @param b divisor
     * @return a / b
     * @throws ArithmeticException si b es igual a cero
     */
    @Override
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }
        return a / b;
    }

    /**
     * Calcula el resto de la división entera (módulo).
     * @param a dividendo
     * @param b divisor
     * @return a % b
     * @throws ArithmeticException si b es igual a cero
     */
    @Override
    public double modulo(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede calcular el módulo con divisor cero.");
        }
        return a % b;
    }

    /**
     * Eleva un número al cuadrado (operación unaria, no usa b).
     * @param a base
     * @return a * a
     */
    @Override
    public double cuadrado(double a) {
        return a * a;
    }
}
