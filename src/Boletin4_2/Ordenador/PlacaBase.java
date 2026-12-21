package Boletin4_2.Ordenador;

public class PlacaBase {
    private String marca;
    private String chipset;
    private String socketPlaca;

    public PlacaBase(String marca, String chipset, String socketPlaca) {
        this.marca = marca;
        this.chipset = chipset;
        this.socketPlaca = socketPlaca;
    }

    public boolean placaCompatible(String socketProcesador) throws OrdenadorException {
        if (socketProcesador == null || socketProcesador.isBlank()) {
            throw new OrdenadorException("El socket del procesador no puede estar vacío");
        }
        if (!this.socketPlaca.equalsIgnoreCase(socketProcesador.trim())) {
            throw new OrdenadorException("El socket de la placa no es compatible con este procesador");
        }
        return true;
    }

    public String getMarca() {
        return marca;
    }

    public String getChipset() {
        return chipset;
    }

    public String getSocketPlaca() {
        return socketPlaca;
    }

    public void setMarca(String marca) throws OrdenadorException {
        if (marca == null || marca.isBlank()) {
            throw new OrdenadorException("La marca de la placa no puede estar vacía");
        }
        this.marca = marca;
    }

    public void setChipset(String chipset) throws OrdenadorException {
        if (marca == null || marca.isBlank()) {
            throw new OrdenadorException("El chipset de la placa no puede estar vacía");
        }
        this.chipset = chipset;
    }

    public void setSocketPlaca(String socketPlaca) throws OrdenadorException {
        if (marca == null || marca.isBlank()) {
            throw new OrdenadorException("El socket de la placa no puede estar vacía");
        }
        this.socketPlaca = socketPlaca;
    }
}
