package com.calculadora.ejb;

import javax.ejb.Remote;

/**
 * Interfaz remota del EJB de Calculadora.
 *
 * <p>Anotada con {@code @Remote} para permitir que clientes externos
 * al contenedor (aplicaciones Java SE, otros servidores) invoquen
 * los métodos del EJB a través de JNDI y RMI/IIOP.</p>
 *
 * <p>En este proyecto no se utiliza directamente desde el Servlet
 * (que usa {@link CalculadoraLocal}), pero su presencia permite
 * exponer el bean a clientes remotos sin cambio de código.</p>
 *
 * <p><b>Patrón MVC:</b> forma parte del <em>Modelo</em>.
 * Complementa {@link CalculadoraLocal} para acceso remoto.</p>
 *
 * @see CalculadoraBean
 * @see CalculadoraLocal
 */
@Remote
public interface CalculadoraRemote {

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
