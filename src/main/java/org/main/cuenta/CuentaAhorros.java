package org.main.cuenta;
/*
 * Author: Kevin Suasnavas
 * Fecha y versión: 23/10/2025  Versión: 1.0
 * Descripción: Implementa la clase CuentaAhorros que hereda de la clase Cuenta.
 * Representa una cuenta de ahorros que puede estar activa o inactiva dependiendo
 * del saldo. Si el saldo es menor a 10 dólares, la cuenta se considera inactiva.
 * Solo las cuentas activas pueden realizar depósitos o retiros.
 */

public class CuentaAhorros extends Cuenta {

    /*
     * Atributo que indica si la cuenta está activa.
     * Una cuenta se considera activa si el saldo es mayor o igual a 10 dólares.
     */
    private boolean activa;

    /*
     * Constructor de la clase CuentaAhorros.
     * Inicializa el saldo y la tasa anual de interés utilizando el constructor
     * de la clase base (Cuenta) y determina si la cuenta está activa o inactiva.
     *
     * @param saldo  parámetro que define el saldo inicial de la cuenta de ahorros
     * @param tasa   parámetro que define la tasa anual de interés de la cuenta de ahorros
     */
    public CuentaAhorros(float saldo, float tasa) {
        super(saldo, tasa);
        // Determinar si la cuenta está activa según el saldo inicial
        if (saldo < 10) {
            activa = false;
        } else {
            activa = true;
        }
    }

    /*
     * El metodo depositar permite realizar un depósito en la cuenta de ahorros.
     * Solo se permite el depósito si la cuenta está activa.
     *
     * @param cantidad  monto que el usuario desea depositar
     */
    public void depositar(float cantidad) {
        // Solo se realiza el depósito si la cuenta está activa
        if (activa) {
            super.depositar(cantidad);
        }
    }

    /*
     * El metodo retirar permite realizar un retiro de dinero de la cuenta de ahorros.
     * Solo se permite el retiro si la cuenta está activa.
     *
     * @param cantidad  monto que el usuario desea retirar
     */
    public void retirar(float cantidad) {
        // Solo se realiza el retiro si la cuenta está activa
        if (activa) {
            super.retirar(cantidad);
        }
    }

    /*
     * El metodo extractoMensual genera el extracto mensual de la cuenta de ahorros.
     * Si el número de retiros realizados durante el mes supera los 4, se aplica
     * una comisión de $1 por cada retiro adicional. Luego se calcula el interés mensual
     * llamando al metodo de la clase base. Finalmente, se verifica si el saldo es menor
     * a 10 dólares para actualizar el estado de la cuenta (activa o inactiva).
     */
    public void extractoMensual() {
        // Aplicar comisión por retiros adicionales
        if (numeroRetiro > 4) {
            comisionMensual = comisionMensual + ((numeroRetiro - 4) * 1);
        }
        // Calcular interés mensual usando el metodo de la clase padre
        super.extractoMensual();
        // Verificar si la cuenta sigue activa
        if (saldo < 10) {
            activa = false;
        }
    }

    /*
     * El metodo imprimir muestra la información actual de la cuenta de ahorros:
     * saldo, comisión mensual y número total de transacciones realizadas.
     */
    public void imprimir() {
        System.out.println("Saldo = $ " + saldo);
        System.out.println("Comisión mensual = $ " + comisionMensual);
        System.out.println("Número de transacciones = $ " + (numeroDepositos + numeroRetiro));
        System.out.println();
    }
}