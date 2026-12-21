package Boletin4_2.Ordenador;

public class DiscoDuro {
    private String marca;
    private String tipoDisco;
    private int espacio;

    public DiscoDuro(String marca, String tipoDisco, int espacio) {
        this.marca = marca;
        this.tipoDisco = tipoDisco;
        this.espacio = espacio;
    }

    public String getMarca() {
        return marca;
    }

    public String getTipoDisco() {
        return tipoDisco;
    }

    public int getEspacio() {
        return espacio;
    }

    public void setMarca(String marca) throws OrdenadorException {
        if (marca == null || marca.isBlank()) {
            throw new OrdenadorException("La marca del disco no puede estar vacía");
        }
        this.marca = marca;
    }

    public void setTipoDisco(String tipoDisco) throws OrdenadorException {
        if (tipoDisco == null || tipoDisco.isBlank()) {
            throw new OrdenadorException("El tipo de disco no puede estar vacío");
        }
        if (!tipoDisco.equalsIgnoreCase("HDD") && !tipoDisco.equalsIgnoreCase("SSD")) {
            throw new OrdenadorException("El tipo de disco tiene que ser HDD o SSD");
        }
        this.tipoDisco = tipoDisco.toUpperCase();
    }

    public void setEspacio(int espacio) throws OrdenadorException {
        if (espacio <= 0 ){
            throw new OrdenadorException("El espacio no puede ser 0");
        }
        this.espacio = espacio;
    }
}
