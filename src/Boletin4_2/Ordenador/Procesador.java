package Boletin4_2.Ordenador;

public class Procesador {
    private String marca;
    private String modelo;
    private int numeroNucleos;
    private float velocidadBase;
    private String socketProcesador;

    public Procesador(String marca, String modelo, int numeroNucleos, float velocidadBase, String socketProcesador) {
        this.marca = marca;
        this.modelo = modelo;
        this.numeroNucleos = numeroNucleos;
        this.velocidadBase = velocidadBase;
        this.socketProcesador = socketProcesador;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumeroNucleos() {
        return numeroNucleos;
    }

    public void setNumeroNucleos(int numeroNucleos) {
        this.numeroNucleos = numeroNucleos;
    }

    public float getVelocidadBase() {
        return velocidadBase;
    }

    public void setVelocidadBase(float velocidadBase) {
        this.velocidadBase = velocidadBase;
    }

    public String getSocketProcesador() {
        return socketProcesador;
    }

    public void setSocketProcesador(String socketProcesador) {
        this.socketProcesador = socketProcesador;
    }
}
