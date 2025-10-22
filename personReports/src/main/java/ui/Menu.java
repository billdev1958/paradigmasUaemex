/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;

/**
 *
 * @author bill
 */
public class Menu {

    private final Map<Integer, MenuAction> actions;
    private final List<MenuItem> menuItems;
    private final String title;
    private final String message = "Selecciona una opción";

    public static class MenuItem {

        public final int id;
        public final String label;

        public MenuItem(int id, String label) {
            this.id = id;
            this.label = label;
        }
    }

    public Menu(String title, List<MenuItem> items, Map<Integer, MenuAction> actions) {
        this.title = title;
        this.menuItems = items;
        this.actions = actions;
    }

    public void runUserMenu() {
        boolean running = true;

        while (running) {
            displayMenu();

            try {
                int optionID = InputHelper.readIntInput(this.message);

                if (optionID == 0) {
                    System.out.println("Saliendo del menú...");
                    running = false;
                    continue;
                }

                MenuAction action = actions.get(optionID);

                if (action != null) {
                    action.execute();
                } else {
                    System.out.println("❌ Opción no válida. Intente de nuevo.");
                }

            } catch (IOException e) {
                System.out.println("Error fatal de consola: " + e.getMessage());
                running = false;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Error de la aplicación: " + e.getMessage());
            }

            if (running) {
                try {
                    System.out.println("\nPresione ENTER para continuar...");
                    InputHelper.reader.readLine();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n==================================");
        System.out.printf("      %s\n", this.title);
        System.out.println("==================================");

        for (MenuItem item : menuItems) {
            System.out.printf(" [%d] %s\n", item.id, item.label);
        }
        System.out.println(" [0] Salir");
        System.out.println("----------------------------------");
    }

}
