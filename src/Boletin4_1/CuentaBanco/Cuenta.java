package Boletin4_1.CuentaBanco;

import Boletin4_1.CuentaBanco.CuentaException;

public class Cuenta {
    private double saldoActual;
    private int numIngresos;
    private int numReintegros;

    public Cuenta(double saldoInicial) {
        saldoActual = saldoInicial;
        this.numIngresos = 0;
        this.numReintegros = 0;
    }


    public boolean hacerRetiro(double cantidadRetirada) throws CuentaException {
        if (cantidadRetirada == 0) {
            throw new CuentaException("No puedes retirar 0€");
        }
        if (cantidadRetirada >= this.saldoActual){
            throw new CuentaException("No puedes retirar esta cantidad.");
        }

        this.saldoActual -= cantidadRetirada;
        this.numReintegros++;
        return true;
    }

    public boolean hacerIngreso(double cantidadIngresada) throws CuentaException {
        if (cantidadIngresada < 0) {
            throw new CuentaException("No puedes ingresar una cantidad negativa");
        }

        this.saldoActual += cantidadIngresada;
        this.numIngresos++;
        return true;
    }

    public double getSaldo() {
        return this.saldoActual;
    }

    public int getNumIngresos() {
        return this.numIngresos;
    }

    public int getNumReintegros() {
        return this.numReintegros;
    }
}