package org.main.cuenta;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * Author: Kevin Suasnavas
 * Fecha y versión: 23/10/2025  Versión: 1.0
 * Descripción: Clase principal del programa que permite al usuario interactuar con
 * una cuenta de ahorros. Solicita los datos necesarios (saldo inicial, tasa anual,
 * depósito y retiro) mediante consola, ejecuta las operaciones correspondientes en la
 * cuenta de ahorros y muestra el resultado final del extracto mensual.
 */

public class Main {

    /*
     * Metodo principal que ejecuta el flujo del programa.
     * Permite ingresar los datos de una cuenta de ahorros, realizar un depósito y un retiro,
     * calcular el extracto mensual e imprimir el estado final de la cuenta.
     *
     * @param args  argumentos de línea de comandos (no utilizados)
     * @throws IOException  en caso de que ocurra un error al leer los datos de entrada
     */
    public static void main(String[] args) throws IOException {

        // Declaración de variables necesarias para la interacción con el usuario
        float saldo, tasaAhorros, cantidadDepositar, cantidadRetirar;

        // Creación de un objeto BufferedReader para leer datos desde la consola
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Solicitar y leer los datos iniciales de la cuenta de ahorros
        System.out.println("Cuenta de ahorros: ");
        System.out.println("Ingrese el saldo inicial: ");
        saldo = Float.parseFloat(br.readLine());
        System.out.println("Ingrese la tasa de interés anual: ");
        tasaAhorros = Float.parseFloat(br.readLine());

        // Crear una instancia de la clase CuentaAhorros con los valores ingresados
        CuentaAhorros cuenta1 = new CuentaAhorros(saldo, tasaAhorros);

        // Solicitar la cantidad a depositar
        System.out.println("Ingrese la cantidad a depositar: ");
        cantidadDepositar = Float.parseFloat(br.readLine());
        // Realizar el depósito
        cuenta1.depositar(cantidadDepositar);

        // Solicitar la cantidad a retirar
        System.out.println("Ingrese la cantidad a retirar: $ ");
        cantidadRetirar = Float.parseFloat(br.readLine());
        // Realizar el retiro
        cuenta1.retirar(cantidadRetirar);

        // Generar el extracto mensual aplicando comisiones e intereses
        cuenta1.extractoMensual();

        // Mostrar la información actualizada de la cuenta
        cuenta1.imprimir();
    }
}