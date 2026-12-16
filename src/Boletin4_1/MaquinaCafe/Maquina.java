package Boletin4_1.MaquinaCafe;

public class Maquina {
    private double dineroMonedero;
    public static final int CAPACIDAD_CAFE = 50;
    public static final int CAPACIDAD_LECHE = 50;
    public static final int CAPACIDAD_VASOS = 80;
    private int depCafe;
    private int depLeche;
    private int depVasos;
    public final double PRECIO_CAFE_SOLO = 1.0;
    public final double PRECIO_LECHE_SOLO = 0.8;
    public final double PRECIO_CAFE_LECHE = 1.5;

    public Maquina(double saldoInicial) {
        this.dineroMonedero = saldoInicial;
        this.depCafe = CAPACIDAD_CAFE;
        this.depLeche = CAPACIDAD_LECHE;
        this.depVasos = CAPACIDAD_VASOS;
    }

    public double servirCafe(double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_CAFE_SOLO) {
            throw new MaquinaException("Cantidad incorrecta, el cafe solo cuesta 1€");
        }
        if (this.depCafe < 1) {
            throw new MaquinaException("No quedan dosis de cafe");
        }
        if (this.depVasos < 1) {
            throw new MaquinaException("No quedan vasos");
        }

        double cambio = dineroIntroducido - PRECIO_CAFE_SOLO;
        if (cambio > this.dineroMonedero) {
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        this.depCafe--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_CAFE_SOLO;
        this.dineroMonedero -= cambio;

        return cambio;
    }

    public double servirLeche(double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_LECHE_SOLO) {
            throw new MaquinaException("Cantidad incorrecta, la leche solo cuesta 0.8€");
        }
        if (this.depLeche < 1) {
            throw new MaquinaException("No quedan dosis de leche");
        }
        if (this.depVasos < 1) {
            throw new MaquinaException("No quedan vasos");
        }

        double cambio = dineroIntroducido - PRECIO_LECHE_SOLO;
        if (cambio > this.dineroMonedero) {
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        this.depLeche--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_LECHE_SOLO;
        this.dineroMonedero -= cambio;

        return cambio;
    }

    public double servirCafeConLeche(double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_CAFE_LECHE) {
            throw new MaquinaException("Cantidad incorrecta, el cafe con leche cuesta 1.5€");
        }
        if (this.depCafe < 1) {
            throw new MaquinaException("No quedan dosis de cafe");
        }
        if (this.depLeche < 1) {
            throw new MaquinaException("No quedan dosis de leche");
        }
        if (this.depVasos < 1) {
            throw new MaquinaException("No quedan vasos");
        }

        double cambio = dineroIntroducido - PRECIO_CAFE_LECHE;
        if (cambio > this.dineroMonedero) {
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        this.depCafe--;
        this.depLeche--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_CAFE_LECHE;
        this.dineroMonedero -= cambio;

        return cambio;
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
