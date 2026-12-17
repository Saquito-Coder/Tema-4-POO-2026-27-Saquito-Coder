package Boletin4_2.Persona;

import java.time.LocalDate;
import java.util.Scanner;

public class CrearPersona {
    static void main(String[] args) throws PersonaException {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;
        Persona persona = new Persona("Isaac", LocalDate.of(2005, 5, 12), 29624428, 'M', 1.78f, 70.0f);
        while (opcion != 6) {
            System.out.println("\n--- MENÚ PERSONAJE ---");
            System.out.println("1. Cambiar nombre");
            System.out.println("2. Cambiar sexo");
            System.out.println("3. Actualizar altura (M)");
            System.out.println("4. Actualizar peso (KG)");
            System.out.println("5. Ver mis datos");
            System.out.println("6. Salir");
            System.out.println("--------------------");
            System.out.print("Elige una opción: ");


            String entrada = sc.nextLine().trim();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
                continue;
            }
            switch (opcion) {
                case 1 -> {
                    System.out.println("-Introduce un nombre nuevo:");
                    System.out.print(">");
                    String nombreNuevo = sc.nextLine();
                    try {
                        persona.setNombre(nombreNuevo);
                        System.out.println("Tu nuevo nombre es " + persona.getNombre());
                    }catch (PersonaException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.println("-Introduce un sexo");
                    System.out.print(">");
                    char sexoNuevo = sc.nextLine().charAt(0);
                    try {
                        persona.setSexo(sexoNuevo);
                        System.out.println("Sexo cambiado a " + persona.getSexo());
                    }catch (PersonaException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.println("-Introduce tu nueva altura");
                    System.out.print(">");
                    try {
                        float nuevoAltura = Float.parseFloat(sc.nextLine().trim().replace(",", "."));
                        persona.setAltura(nuevoAltura);
                        System.out.println("Altura actualizada a " + persona.getAltura() + " m");
                    } catch (NumberFormatException e) {
                        System.out.println("Introduce un número decimal válido.");
                    } catch (PersonaException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.println("-Introduce tu nuevo peso");
                    System.out.print(">");
                    try {
                        float nuevoPeso = Float.parseFloat(sc.nextLine().trim().replace(",", "."));
                        persona.setPeso(nuevoPeso);
                        System.out.println("Peso actualizado a " + persona.getPeso() + " kg");
                    } catch (NumberFormatException e) {
                        System.out.println("Introduce un número decimal válido.");
                    } catch (PersonaException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case 5 -> {
                    StringBuilder ficha = new StringBuilder();
                    ficha.append("\n+------------------------------------+\n");
                    ficha.append("|            PERFIL DE PERSONA       |\n");
                    ficha.append("+------------------------------------+\n");
                    ficha.append(String.format("| Nombre     : %-23s |\n", persona.getNombre()));
                    ficha.append(String.format("| DNI        : %-23s |\n", persona.getDNI() + persona.getLetraDni()));
                    ficha.append(String.format("| Nacimiento : %-23s |\n", persona.getFechaNacimiento()));
                    ficha.append(String.format("| Sexo       : %-23c |\n", persona.getSexo()));
                    ficha.append(String.format("| Altura     : %-20.2f m |\n", persona.getAltura()));
                    ficha.append(String.format("| Peso       : %-19.2f kg |\n", persona.getPeso()));
                    ficha.append(String.format("| IMC        : %-23.2f |\n", persona.getImc()));
                    ficha.append("+------------------------------------+");

                    System.out.println(ficha);
                }
                default -> System.out.println("Opción no válida. Elige entre 1 y 6.");
            }
        }

    }
}
