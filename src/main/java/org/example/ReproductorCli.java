package org.example;

import logic.Manager;
import logic.Service;

import java.util.Scanner;

public class ReproductorCli {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Service service = new Service();
        Manager magment = new Manager();

        System.out.println("""
                  ________.__                    __ ___________      __________._____________                     \s
                 /  _____/|  |__   ____  _______/  |\\_   _____/ _____\\______   \\__\\__    ___/______   ____   ____ \s
                /   \\  ___|  |  \\ /  _ \\/  ___/\\   __\\    __)_ /     \\|     ___/  | |    |  \\_  __ \\_/ __ \\_/ __ \\\s
                \\    \\_\\  \\   Y  (  <_> )___ \\  |  | |        \\  Y Y  \\    |   |  | |    |   |  | \\/\\  ___/\\  ___/\s
                 \\______  /___|  /\\____/____  > |__|/_______  /__|_|  /____|   |__| |____|   |__|    \\___  >\\___  >
                        \\/     \\/           \\/              \\/      \\/                                   \\/     \\/\s
                """);

        System.out.println("Reproductor Iniciado... UwU");
        System.out.println("Comandos: m!p <cancion> | m!stop | m!exit\n");

        while(true){
            System.out.print("Reproductor> ");
            String input = sc.nextLine().trim();

            if (input.startsWith("m!p ")){
                String gety = input.substring(4);
                System.out.println("Buscando: " + gety + "...");

                try {
                    String id = service.getVideo(gety);
                    System.out.println("Id Encontrado: " + id);
                    magment.play(id);
                } catch (Exception e){
                    System.out.println("Error: " + e.getMessage());
                }
            }
            else if (input.equals("m!stop")) {
                magment.detener();
                System.out.println("Música detenida.");
            }
            else if (input.equals("m!exit")) {
                magment.detener();
                System.out.println("Cerrando reproductor...");
                break;
            }
        }
    }
}