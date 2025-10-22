    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ax01.personreports.model;
import java.util.List;

/**
 *
 * @author bill
 */
public interface UsersCrud {
    
    Person getPersonByID(int id);
    
    List<Person> getPersonList();
    
    void addPersonToList(Person person);
    
    void deletePersonToList(int id);
    
    void updatePersonInList(int id, Person person);
    
}
