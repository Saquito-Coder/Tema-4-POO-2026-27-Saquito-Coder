package Boletin4_1.Rectangulo;

public class Rectangulo {
    private double longitud;
    private double ancho;

    public Rectangulo(double longitud, double ancho) {
        this.longitud = longitud;
        this.ancho = ancho;
    }

    public double getLongitud() {
        return longitud;
    }

    public double setLongitud(double longitud) {
        if (longitud > 0 && longitud < 21){
            this.longitud = longitud;
        }
        return longitud;
    }

    public double getAncho() {
        return ancho;
    }

    public double setAncho(double ancho) {
        if (ancho > 0 && ancho < 21){
            this.ancho = ancho;
        }
        return ancho;
    }

    public double calcularAreaRectangulo(){
        return longitud*ancho;
    }
    public double calcularPerimetroRectangulo(){
        double perimetro;
        perimetro = (longitud+ancho)*2;
        return  perimetro;
    }

    static void main(String[] args) {
        Rectangulo rectangulo = new Rectangulo(6,7);
        System.out.println(rectangulo.getAncho());
        System.out.println(rectangulo.getLongitud());
        System.out.println(rectangulo.calcularAreaRectangulo());
        System.out.println(rectangulo.calcularPerimetroRectangulo());
        System.out.println(rectangulo.setAncho(8));
        System.out.println(rectangulo.setLongitud(8));
    }
}
