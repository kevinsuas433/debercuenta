package org.main.cuenta;
/*
 * Author: Kevin Suasnavas
 * Fecha y versión: 23/10/2025  Versión: 1.0
 * Descripción: Implementa la clase CuentaCorriente que hereda de la clase Cuenta.
 * Permite manejar operaciones con saldo y sobregiro, permitiendo realizar retiros
 * incluso cuando no hay suficiente saldo, registrando el monto como sobregiro.
 */

public class CuentaCorriente extends Cuenta {

    // Atributo que almacena el valor del sobregiro permitido o utilizado
    float sobregiro;

    /*
     * Constructor de la clase CuentaCorriente
     * Inicializa el saldo y la tasa de interés anual mediante el constructor de la clase base (Cuenta),
     * y establece el sobregiro en cero.
     *
     * @param saldo  parámetro que define el saldo inicial de la cuenta corriente
     * @param tasa   parámetro que define la tasa anual de interés de la cuenta corriente
     */
    public CuentaCorriente(float saldo, float tasa) {
        super(saldo, tasa);
        sobregiro = 0;
    }

    /*
     * El metodo retira permite retirar una cantidad de dinero del saldo disponible.
     * Si el saldo no es suficiente, el valor restante se acumula en el sobregiro.
     * Si el saldo cubre el retiro, se utiliza el metodo retirar() de la clase padre.
     *
     * @param cantidad  monto que el usuario desea retirar
     */
    public void retira(float cantidad) {
        // Calcular el resultado de restar el monto al saldo actual
        float resultado = saldo - cantidad;
        // Si el resultado es negativo, significa que hay sobregiro
        if (resultado <= 0) {
            // Aumentar el sobregiro con el monto faltante
            sobregiro = sobregiro - resultado;
            // El saldo se establece en cero
            saldo = 0;
        } else {
            // Si hay suficiente saldo, realizar el retiro normalmente
            super.retirar(cantidad);
        }
    }

    /*
     * El metodo depositar permite ingresar dinero a la cuenta corriente.
     * Si existe un sobregiro, el depósito se usa primero para cubrirlo.
     * Una vez cubierto, el excedente se suma al saldo de la cuenta.
     *
     * @param cantidad  monto que el usuario desea depositar
     */
    public void depositar(float cantidad) {
        // Calcular el residuo después de cubrir el sobregiro
        float residuo = sobregiro - cantidad;
        // Verificar si existe sobregiro pendiente
        if (sobregiro > 0) {
            if (residuo > 0) {
                // Si el depósito no cubre totalmente el sobregiro
                sobregiro = residuo;
                saldo = 0;
            } else {
                // Si el depósito cubre el sobregiro y queda saldo disponible
                sobregiro = 0;
                saldo = -residuo;
            }
        } else {
            // Si no hay sobregiro, realizar el depósito normal
            super.depositar(cantidad);
        }
    }

    /*
     * El metodo imprimir muestra por consola la información de la cuenta corriente:
     * saldo actual, cargo mensual, número total de transacciones y valor de sobregiro.
     */
    public void imprimir() {
        System.out.println("Saldo = $ " + saldo);
        System.out.println("Cargo mensual = $ " + comisionMensual);
        System.out.println("Numero de transacciones = " + (numeroDepositos + numeroRetiro));
        System.out.println("Valor de sobregiros = $ " + sobregiro);
        System.out.println();
    }
}