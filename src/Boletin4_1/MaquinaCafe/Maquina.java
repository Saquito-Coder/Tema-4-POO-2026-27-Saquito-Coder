package Boletin4_1.MaquinaCafe;

public class Maquina {
    private double dineroMonedero;
    public static final int CAPACIDAD_CAFE = 50;
    public static final int CAPACIDAD_LECHE = 50;
    public static final int CAPACIDAD_VASOS = 80;
    private int depCafe;
    private int depLeche;
    private int depVasos;
    public static final double PRECIO_CAFE_SOLO = 1.0;
    public static final double PRECIO_LECHE_SOLO = 0.8;
    public static final double PRECIO_CAFE_LECHE = 1.5;
    public static final int OPCION_CAFE = 1;
    public static final int OPCION_LECHE = 2;
    public static final int OPCION_CAFE_LECHE = 3;

    public Maquina(double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
        this.dineroMonedero = redondearDosDecimales(saldoInicial);
        rellenar();
    }

    public double getDineroMonedero() {
        return dineroMonedero;
    }

    public double getPrecio(int opcion) throws MaquinaException {
        return switch (opcion) {
            case OPCION_CAFE -> PRECIO_CAFE_SOLO;
            case OPCION_LECHE -> PRECIO_LECHE_SOLO;
            case OPCION_CAFE_LECHE -> PRECIO_CAFE_LECHE;
            default -> throw new MaquinaException("Opción incorrecta");
        };
    }

    private void hayDisponibilidad(int pedido) throws MaquinaException {
        if (depVasos <= 0) {
            throw new MaquinaException("No quedan vasos");
        }
        switch (pedido) {
            case OPCION_CAFE -> {
                if (depCafe <= 0) {
                    throw new MaquinaException("No quedan dosis de cafe");
                }
            }
            case OPCION_LECHE -> {
                if (depLeche <= 0) {
                    throw new MaquinaException("No quedan dosis de leche");
                }
            }
            case OPCION_CAFE_LECHE -> {
                if (depCafe <= 0) {
                    throw new MaquinaException("No quedan dosis de cafe");
                }
                if (depLeche <= 0) {
                    throw new MaquinaException("No quedan dosis de leche");
                }
            }
            default -> throw new MaquinaException("Opción incorrecta");
        }
    }

    private double gestionarDinero(double dineroIntroducido, double precio) throws MaquinaException {
        if (dineroIntroducido < precio) {
            throw new MaquinaException(
                    String.format("Cantidad incorrecta, el producto cuesta %.2f €", precio)
            );
        }

        double cambio = redondearDosDecimales(dineroIntroducido - precio);
        if (cambio > this.dineroMonedero) {
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        return cambio;
    }

    private double servirProducto(int pedido, double dineroIntroducido) throws MaquinaException {
        double precio = getPrecio(pedido);
        hayDisponibilidad(pedido);
        double cambio = gestionarDinero(dineroIntroducido, precio);

        if (pedido == OPCION_CAFE || pedido == OPCION_CAFE_LECHE) {
            this.depCafe--;
        }
        if (pedido == OPCION_LECHE || pedido == OPCION_CAFE_LECHE) {
            this.depLeche--;
        }
        this.depVasos--;
        this.dineroMonedero = redondearDosDecimales(this.dineroMonedero + precio);

        return cambio;
    }

    private double redondearDosDecimales(double cantidad) {
        return Math.round(cantidad * 100.0) / 100.0;
    }

    public double servirCafe(double dineroIntroducido) throws MaquinaException {
        return servirProducto(OPCION_CAFE, dineroIntroducido);
    }

    public double servirLeche(double dineroIntroducido) throws MaquinaException {
        return servirProducto(OPCION_LECHE, dineroIntroducido);
    }

    public double servirCafeConLeche(double dineroIntroducido) throws MaquinaException {
        return servirProducto(OPCION_CAFE_LECHE, dineroIntroducido);
    }

    public String obtenerEstado() {
        return String.format(
                "----- Estado de la máquina -----%n" +
                        "Café: %d/%d%n" +
                        "Leche: %d/%d%n" +
                        "Vasos: %d/%d%n" +
                        "Monedero: %.2f €%n" +
                        "--------------------------------",
                this.depCafe, CAPACIDAD_CAFE,
                this.depLeche, CAPACIDAD_LECHE,
                this.depVasos, CAPACIDAD_VASOS,
                this.dineroMonedero
        );
    }

    public void rellenar() {
        this.depCafe = CAPACIDAD_CAFE;
        this.depLeche = CAPACIDAD_LECHE;
        this.depVasos = CAPACIDAD_VASOS;
    }

    public double vaciarMonedero() {
        double recaudado = this.dineroMonedero;
        this.dineroMonedero = 0;
        return recaudado;
    }
}