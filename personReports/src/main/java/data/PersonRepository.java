/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import com.ax01.personreports.model.Person;
import com.ax01.personreports.model.UsersCrud;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author bill
 */
public class PersonRepository implements UsersCrud{
    
    private final List<Person> personList;
            
    public PersonRepository() {
        this.personList = new ArrayList<>();
    }

    @Override
    public Person getPersonByID(int id) {
        return personList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Person> getPersonList() {
        return this.personList;
    }

    @Override
    public void addPersonToList(Person person) {
        if (getPersonByID(person.getId()) != null) {
            throw new IllegalArgumentException("el ID " + person.getId() + " ya existe. No se puede agregar.");
        }
        this.personList.add(person);
    }

    @Override
    public void deletePersonToList(int id) {
        boolean removed = this.personList.removeIf(p -> p.getId() == id);
        if (!removed) {
            throw new RuntimeException("Persona no encontrada con ID: " + id);
        }
    }

    @Override
    public void updatePersonInList(int id, Person updatedPerson) {
        for (int i = 0; i < personList.size(); i++) {
            if (personList.get(i).getId() == id) {
                Person existingPerson = personList.get(i);
            
                if (updatedPerson.getName() != null && !updatedPerson.getName().isEmpty()){
                    existingPerson.setName(updatedPerson.getName());
                }
                
                if (updatedPerson.getAge() != 0) {
                    existingPerson.setAge(updatedPerson.getAge());
                }
                
                if (updatedPerson.getHeight() != 0.0f){
                    existingPerson.setHeight(updatedPerson.getHeight());
                }
                return;
            }
        }
        throw new RuntimeException("Persona no encontrada para actualizar con ID: " + id);
    }
    
}
