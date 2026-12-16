package Boletin4_1.MaquinaCafe;

import java.util.Locale;
import java.util.Scanner;


public class MaquinaOperativa {
    static void main(String[] args) throws MaquinaException {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("----------------------------------");
        System.out.println("Bienvenido a CafeBermudo");
        System.out.println("----------------------------------");
        System.out.print("Introduce el saldo de la maquina:");
        System.out.print("\n> ");
        double dineroMaquina = sc.nextDouble();
        System.out.println("----------------------------------");
        Maquina maquina = new Maquina(dineroMaquina);
        System.out.println("------Cafes Bermudo------");
        System.out.println("Bienvenido a esta maquina eligue una opcion");
        int opcion = 0;
        while (opcion != 7) {
            System.out.println("|----------------------------------|");
            System.out.println("1.Servir cafe solo (1.0€)");
            System.out.println("2.Servir leche solo (0.8€)");
            System.out.println("3.Servir cafe con leche solo (1.5€)");
            System.out.println("4.Consultar maquina");
            System.out.println("5.Rellenar maquina");
            System.out.println("6.Vaciar monedero");
            System.out.println("7.Apagar maquina");
            System.out.println("|----------------------------------|");
            System.out.print("¿Que quieres hacer?:");
            System.out.print("\n> ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.println("Cuanto vas a dar?");
                    System.out.print(">");
                    double dineroIntroducido = sc.nextDouble();
                    try {
                        boolean servido = maquina.servirCafe(maquina.depVasos, maquina.depCafe, dineroMaquina, dineroIntroducido);
                        if (servido) {
                            System.out.println("Producto servido");
                            System.out.println("      ( (");
                            System.out.println("       ) )");
                            System.out.println("    ........");
                            System.out.println("    |      |]");
                            System.out.println("    \\      /");
                            System.out.println("     `----'");
                        }
                    } catch (MaquinaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                }
                case 2 -> {
                    System.out.println("Cuanto vas a dar?");
                    System.out.print(">");
                    double dineroIntroducido = sc.nextDouble();
                    try {
                        boolean servido = maquina.servirLeche(maquina.depVasos, maquina.depLeche, dineroMaquina, dineroIntroducido);
                        if (servido) {
                            System.out.println("      ( (");
                            System.out.println("       ) )");
                            System.out.println("    .------.");
                            System.out.println("    |~~~~~~|");
                            System.out.println("    |      |");
                            System.out.println("    |      |");
                            System.out.println("    `------'");
                        }

                    } catch (MaquinaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.println("Cuanto vas a dar?");
                    System.out.print(">");
                    double dineroIntroducido = sc.nextDouble();
                    try {
                        boolean servido = maquina.servirCafeConLeche(maquina.depVasos, maquina.depLeche,maquina.depCafe, dineroMaquina, dineroIntroducido);
                        if (servido) {
                            System.out.println("    ) )   ( (");
                            System.out.println("   ( (     ) )");
                            System.out.println("    ........");
                            System.out.println("    |~~~~~~|]");
                            System.out.println("    |......|");
                            System.out.println("    \\      /");
                            System.out.println("     `----'");
                        }
                    } catch (MaquinaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 4 -> {
                    maquina.consultarMaquina();
                }
                case 5 -> {
                    maquina.setDepCafe(maquina.depCafe);
                    maquina.setDepLeche(maquina.depLeche);
                    maquina.setDepVasos(maquina.depVasos);
                    System.out.println("-----------------------------");
                    System.out.println("Refill completado exitosamente");
                }
                case 6 -> {
                    maquina.setDineroMonedero(dineroMaquina);
                    System.out.println("Monedero vaciado exitosamente");
                }
                default -> System.out.println("Opcion invalida");
            }
        }
    }
}

