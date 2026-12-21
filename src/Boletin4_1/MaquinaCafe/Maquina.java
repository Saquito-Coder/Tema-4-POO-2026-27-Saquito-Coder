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
        this.dineroMonedero = saldoInicial;
        rellenar();
    }

    public double getDineroMonedero() {
        return dineroMonedero;
    }

    private void hayDisponibilidad(int pedido) throws MaquinaException {
        if (depVasos <= 0) {
            throw new MaquinaException("No quedan vasos");
        }
        if (pedido == OPCION_CAFE) {
            if (depCafe <= 0) {
                throw new MaquinaException("No quedan dosis de cafe");
            }
        } else if (pedido == OPCION_CAFE_LECHE) {
            if (depCafe <= 0) {
                throw new MaquinaException("No quedan dosis de cafe");
            }
            if (depLeche <= 0) {
                throw new MaquinaException("No quedan dosis de leche");
            }
        } else if (pedido == OPCION_LECHE) {
            if (depLeche <= 0) {
                throw new MaquinaException("No quedan dosis de leche");
            }
        }
    }

    private boolean gestinarDinero(double dineroIntroducido) throws MaquinaException {
        double cambio = dineroIntroducido - PRECIO_CAFE_LECHE;
        if (cambio > this.dineroMonedero) {
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }
        return true;
    }
    public double servirCafe(double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_CAFE_SOLO) {
            throw new MaquinaException("Cantidad incorrecta, el cafe solo cuesta 1€");
        }
        hayDisponibilidad(OPCION_CAFE);

        if (gestinarDinero(dineroIntroducido)){

        }
        this.depCafe--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_CAFE_SOLO;

        return 0;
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



        this.depCafe--;
        this.depLeche--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_CAFE_LECHE;

        return 0;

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
