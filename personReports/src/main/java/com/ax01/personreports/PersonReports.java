/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ax01.personreports;

import com.ax01.personreports.model.Person;
import com.ax01.personreports.model.UsersCrud;
import data.PersonRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ui.InputHelper;
import ui.Menu;
import ui.Menu.MenuItem;
import ui.MenuAction;

/**
 *
 * @author bill
 */
public class PersonReports {
    
    // Helper para imprimir encabezados de la tabla (Formato consistente)
    private static void displayPersonTableHeaders() {
        System.out.printf("%-5s %-20s %-5s %-7s\n", "ID", "NOMBRE", "EDAD", "ALTURA");
        System.out.println("----- -------------------- ----- -------");
    }

    public static void main(String[] args) {
        
        // 1. Crear el Repositorio con la interfaz UsersCrud
        UsersCrud repository = new PersonRepository(); 

        List<MenuItem> personMenuItems = List.of(
            new MenuItem(1, "Registrar persona."),
            new MenuItem(2, "Eliminar Persona."),
            new MenuItem(3, "Actualizar Persona."),
            new MenuItem(4, "Buscar Persona por ID."),
            new MenuItem(5, "Listar Personas.")
        );

        // 3. Crear el Mapa de ACCIONES (Implementando MenuAction con Lambdas)
        Map<Integer, MenuAction> personActions = new HashMap<>();

        // Opción 1: Agregar Persona
        personActions.put(1, () -> {
            System.out.println("\n--- 1. Agregar persona ---");
            int id = InputHelper.readIntInput("Ingrese ID");
            String name = InputHelper.readStringInput("Ingrese nombre");
            int age = InputHelper.readIntInput("Ingrese edad");
            float height = InputHelper.readFloatInput("Ingrese estatura");
            
            Person newPerson = new Person(id, name, age, height);
            repository.addPersonToList(newPerson);
            System.out.println("Persona agregada exitosamente");
        });

        // Opción 2: Eliminar Persona
        personActions.put(2, () -> {
            System.out.println("\n--- 2. Eliminar persona ---");
            int idToDelete = InputHelper.readIntInput("Ingrese el ID de la persona que quiere eliminar");
            repository.deletePersonToList(idToDelete);
            System.out.println("Persona eliminada exitosamente");
        });

        // Opción 3: Actualizar Persona
        personActions.put(3, () -> {
            System.out.println("\n--- 3. Actualizar persona ---");
            int idToUpdate = InputHelper.readIntInput("Ingrese ID de la persona a actualizar");
            String newName = InputHelper.readStringInput("Ingrese nuevo nombre (vacío para no cambiar)");
            int newAge = InputHelper.readIntInput("Ingrese nueva edad (0 para no cambiar)");
            float newHeight = InputHelper.readFloatInput("Ingrese nueva altura (0.0 para no cambiar)");
            
            Person updateData = new Person(idToUpdate, newName, newAge, newHeight);
            repository.updatePersonInList(idToUpdate, updateData);
            System.out.println("Persona actualizada exitosamente");
        });

        // Opción 4: Buscar por ID
        personActions.put(4, () -> {
            System.out.println("\n--- 4. Buscar persona por ID ---");
            int idSearch = InputHelper.readIntInput("Ingrese el ID");
            Person person = repository.getPersonByID(idSearch);
            
            if (person == null) {
                throw new RuntimeException("Persona no encontrada con ID: " + idSearch); 
            }
            System.out.println("Persona encontrada:");
            displayPersonTableHeaders();
            System.out.println(person.toString());
        });

        // Opción 5: Listar
        personActions.put(5, () -> {
            System.out.println("\n--- 5. Listar personas ---");
            List<Person> list = repository.getPersonList();

            if (list.isEmpty()) {
                System.out.println("➡️ No hay personas registradas en la lista.");
                return;
            }
            displayPersonTableHeaders();
            for (Person p : list) {
                System.out.println(p.toString());
            }
        });

        // 4. Crear la instancia del Menu, inyectando los ítems y las acciones
        Menu personMenu = new Menu("Menu CRUD Personas", personMenuItems, personActions);
        
        // 5. Iniciar la aplicación
        personMenu.runUserMenu();
    }
}