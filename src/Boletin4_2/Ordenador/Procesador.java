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

    public String getModelo() {
        return modelo;
    }

    public int getNumeroNucleos() {
        return numeroNucleos;
    }

    public float getVelocidadBase() {
        return velocidadBase;
    }

    public String getSocketProcesador() {
        return socketProcesador;
    }

    public void setMarca(String marca) throws OrdenadorException {
        if (marca == null || marca.isBlank()) {
            throw new OrdenadorException("La marca del procesador no puede estar vacío");
        }
        this.marca = marca;
    }

    public void setModelo(String modelo) throws OrdenadorException {
        if (modelo == null || modelo.isBlank()) {
            throw new OrdenadorException("El modelo del procesador no puede estar vacío");
        }
        this.modelo = modelo;
    }

    public void setNumeroNucleos(int numeroNucleos) throws OrdenadorException {
        if (numeroNucleos <= 0) {
            throw new OrdenadorException("El numero de nucleos no puede ser 0");
        }
        this.numeroNucleos = numeroNucleos;
    }

    public void setVelocidadBase(float velocidadBase) throws OrdenadorException {
        if (velocidadBase < 1.0f) {
            throw new OrdenadorException("La velocidad base tiene que ser al menos de 1.0");
        }
        this.velocidadBase = velocidadBase;
    }


    public void setSocketProcesador(String socketProcesador) throws OrdenadorException {
        if (socketProcesador == null || socketProcesador.isBlank()) {
            throw new OrdenadorException("El socket del procesador no puede estar vacío");
        }
        this.socketProcesador = socketProcesador;
    }
}
