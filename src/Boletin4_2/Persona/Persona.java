package Boletin4_2.Persona;

import java.time.LocalDate;

public class Persona {
    private String nombre;
    private  final LocalDate fechaNacimiento;
    private final int DNI;
    private char sexo;
    private float altura;
    private float peso;

    public Persona(String nombre, LocalDate fechaNacimiento, int DNI, char sexo, float altura, float peso) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.DNI = DNI;
        this.sexo = sexo;
        this.altura = altura;
        this.peso = peso;
    }

    public char getLetraDni(){
        char[] letras = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};
        int indice;
        indice = DNI % 23;
        return letras[indice];
    }

    public float getImc(){
        float imc;
        imc = this.peso / (this.altura * this.altura);
        return imc;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public int getDNI() {
        return DNI;
    }

    public char getSexo() {
        return sexo;
    }

    public float getAltura() {
        return altura;
    }

    public float getPeso() {
        return peso;
    }

    public void setNombre(String nombre) throws PersonaException {
        if (nombre == null || nombre.isBlank()) {
            throw new PersonaException("El nombre no puede estar vacío ni ser nulo");
        }
        this.nombre = nombre;
    }


    public void setSexo(char sexo) throws PersonaException {
        if (sexo != 'M' && sexo != 'F'){
            throw new PersonaException("El sexo tiene que ser masculino 'M' o femenino 'F'");
        }
        this.sexo = sexo;
    }

    public void setAltura (float altura) throws PersonaException {
        if (altura < 0.2 || altura > 2.80){
            throw  new PersonaException("Altura incorrecta (Entre 0,2 o 2,80)");
        }
        this.altura = altura;
    }

    public void setPeso(float peso) throws PersonaException {
        if (peso < 2.5){
            throw new PersonaException("El peso tiene que ser minimo de 2,5");
        }
        this.peso = peso;
    }
}
