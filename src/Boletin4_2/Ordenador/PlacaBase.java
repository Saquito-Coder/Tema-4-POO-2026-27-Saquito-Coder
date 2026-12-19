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

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    public String getSocketPlaca() {
        return socketPlaca;
    }

    public void setSocketPlaca(String socketPlaca) {
        this.socketPlaca = socketPlaca;
    }
}
