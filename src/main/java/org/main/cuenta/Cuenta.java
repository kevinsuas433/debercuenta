package org.main.cuenta;
/*
 * Author: Kevin Suasnavas
 * Fecha y version: 23/10/2025 Version: 1.0
 * Descripcion: Implementamos una clase cuenta que va
 * a tener los siguientes atributos: saldo tipo flotante
 * se inicia en 0, numero de consiganciones tipo
 * entero, numero de retiros tipo entero, tasa anual
 * tipo flotante
 */

public class Cuenta {
    //Atributo Saldo
    protected float saldo;
    //Atributo numero de depositos
    protected int numeroDepositos;
    //Atributo numero de retiros
    protected int numeroRetiro=0;
    //Atrbiuto tasa anual
    protected float tasaAnual;
    //Atributo comision mensual
    protected float comisionMensual=0;

    /*
     * Constructor de la clase cuenta
     * @param saldo parametro que define el saldo de la cuenta
     * @param tasaAnual parametro que define la tasa anual
     * de intereses la cuenta
     */

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    /*
     * El metodo depositar recibe una cantidad de dinero a depositar y
     * actualiza el saldo
     * @param cantidad parametro que deposita el usuario
     */

    public void depositar(float cantidad){
        //Actualizar el saldo
        saldo = cantidad + saldo;
        // Actualizar el numero de depositos
        numeroDepositos= numeroDepositos + 1;
    }
    /*
     * El metodo retirar permite extraer una cantidad del dinero del saldo actual
     * Calcula el nuevo saldo y verifica si hay fondos suficientes antes de realizar la operaci&oacute;n.
     * Si el saldo es suficiente, actualiza el saldo restando la cantidad retirada
     * y aumenta el contador de retiros en uno.
     * En caso contrario, muestra un mensaje indicando que no hay suficiente saldo.
     *
     * @param cantidad cantidad de dinero que el usuario desea retirar
     */

    public  void retirar(float cantidad){
        //Actualizar el saldo
        float nuevoSaldo = cantidad - saldo - cantidad;
        //Hago una condicion para verficar el saldo de la cuenta
        if (nuevoSaldo >=0){
            //Actualiza el saldo
            saldo = saldo - cantidad;
            //Sumamos el numero de retiro
            numeroRetiro = numeroRetiro + 1;
        }else {
            System.out.println("El monto a retirar es mayo al saldo actual");
        }
    }

    /*
     * El metodo calcularInteresMensual obtiene el inetres mensual de la cuenta
     * utilizando la tasa anual establecida. Calcula el valor del interés
     * correspondiente al mes y lo suma al saldo actual de la cuenta.
     * @param tasaAnual porcentaje anual que se usa para calcular el interés mensual
     */

    public void calcularInteresMensual(float tasaAnual) {
        //Calcular la tasa mensual
        float tasaMensual = this.tasaAnual / 12;
        //Calcular el interés mensual
        float interesMensual = saldo * (tasaMensual / 100);
        //Actualizar el saldo
        saldo = saldo + interesMensual;
    }

    /*
     * El metodo extractoMensual actualiza el saldo de la cuenta aplicando la comisión mensual
     * y calculando el interés mensual correspondiente. Primero descuenta la comisión del saldo,
     * luego invoca el metodo calcularInteresMensual para aplicar los intereses.
     * @param tasaAnual porcentaje anual que se usa para calcular el interés mensual
     * @param comisionMensual monto fijo que se descuenta mensualmente por mantenimiento de cuenta
     */
    public void extractoMensual(){
        //Resto la comision mensual al saldo
        saldo = saldo - comisionMensual;
        //Calculo el interes mensual
        calcularInteresMensual(tasaAnual);
        //Reinicio el numero de depositos y retiros
        numeroDepositos = 0;
        numeroRetiro = 0;
        //Reinicio la comision mensual
        comisionMensual = 0;
    }
}