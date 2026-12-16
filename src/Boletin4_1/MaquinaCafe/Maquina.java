package Boletin4_1.MaquinaCafe;

public class Maquina {
    private double dineroMonedero;
    private double dineroUsuario;
    public static final int CAPACIDAD_CAFE = 50;
    public static final int CAPACIDAD_LECHE = 50;
    public static final int CAPACIDAD_VASOS = 80;
    public int depCafe;
    public int depLeche;
    public int depVasos;
    public final double PRECIO_CAFE_SOLO;
    public final double PRECIO_LECHE_SOLO;
    public  final double PRECIO_CAFE_LECHE;

    public Maquina(double saldoInicial) {
        this.dineroMonedero = saldoInicial;
        this.depCafe = CAPACIDAD_CAFE;
        this.depLeche = CAPACIDAD_LECHE;
        this.depVasos = CAPACIDAD_VASOS;
        this.PRECIO_CAFE_SOLO = 1.0;
        this.PRECIO_LECHE_SOLO = 0.8;
        this.PRECIO_CAFE_LECHE = 1.5;
    }

    public boolean servirCafe(int depVasos,int depCafe,double dineroMonedero,double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_CAFE_SOLO ){
            throw new MaquinaException("Cantidad incorrecta, el cafe solo cuesta 1€");
        }
        if (depCafe < 1){
            throw new MaquinaException("No quedan dosis de cafe");
        }
        if (depVasos < 1){
            throw new MaquinaException("No quedan vasos");
        }

        double cambio = dineroIntroducido - PRECIO_CAFE_SOLO;

        if (cambio > dineroMonedero){
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        this.depCafe--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_CAFE_SOLO;
        this.dineroMonedero -= cambio;
        if (cambio > 0) {
            System.out.printf("Recoge tu cambio: %.2f €%n", cambio);
        }
        this.dineroUsuario = dineroIntroducido;

        return true;
    }
    public boolean servirLeche(int depVasos,int depLeche,double dineroMonedero,double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_LECHE_SOLO ){
            throw new MaquinaException("Cantidad incorrecta, la leche solo cuesta 0.8€");
        }
        if (depLeche < 1){
            throw new MaquinaException("No quedan dosis de leche");
        }
        if (depVasos < 1){
            throw new MaquinaException("No quedan vasos");
        }

        double cambio = dineroIntroducido - PRECIO_LECHE_SOLO;

        if (cambio > dineroMonedero){
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        this.depLeche--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_LECHE_SOLO;
        this.dineroMonedero -= cambio;
        if (cambio > 0) {
            System.out.printf("Recoge tu cambio: %.2f €%n", cambio);
        }
        this.dineroUsuario = dineroIntroducido;

        return true;
    }
    public boolean servirCafeConLeche(int depVasos,int depLeche,int depCafe,double dineroMonedero,double dineroIntroducido) throws MaquinaException {
        if (dineroIntroducido < PRECIO_CAFE_LECHE ){
            throw new MaquinaException("Cantidad incorrecta, el cafe con leche cuesta 1.5€");
        }
        if (depCafe < 1){
            throw new MaquinaException("No quedan dosis de cafe");
        }
        if (depLeche < 1){
            throw new MaquinaException("No quedan dosis de leche");
        }
        if (depVasos < 1){
            throw new MaquinaException("No quedan vasos");
        }

        double cambio = dineroIntroducido - PRECIO_CAFE_LECHE;

        if (cambio > dineroMonedero){
            throw new MaquinaException("La maquina no tiene suficiente cambio");
        }

        this.depCafe--;
        this.depLeche--;
        this.depVasos--;
        this.dineroMonedero += PRECIO_CAFE_LECHE;
        this. dineroMonedero -= cambio;

        this.dineroUsuario = dineroIntroducido;
        if (cambio > 0) {
            System.out.printf("Recoge tu cambio: %.2f €%n", cambio);
        }
        return true;

        }
    public void consultarMaquina() {
        System.out.println("----- Estado de la máquina -----");
        System.out.println("Café: " + this.depCafe + "/" + CAPACIDAD_CAFE);
        System.out.println("Leche: " + this.depLeche + "/" + CAPACIDAD_LECHE);
        System.out.println("Vasos: " + this.depVasos + "/" + CAPACIDAD_VASOS);
        System.out.printf("Monedero: %.2f €%n", this.dineroMonedero);
        System.out.println("--------------------------------");
    }

    public void setDepCafe(int depCafe) {
        this.depCafe = CAPACIDAD_CAFE;
    }

    public void setDepLeche(int depLeche) {
        this.depLeche = CAPACIDAD_LECHE;
    }

    public void setDepVasos(int depVasos) {
        this.depVasos = CAPACIDAD_VASOS;
    }

    public void setDineroMonedero(double dineroMonedero) {
        this.dineroMonedero = 0;
    }
}
