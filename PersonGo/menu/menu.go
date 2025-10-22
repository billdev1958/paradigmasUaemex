package menu

import (
	"bufio"
	"fmt"
	"os"
	"personGo/person"
	"personGo/pkg"
)

func handleMenu(crud person.UsersCrud, reader *bufio.Reader, optionID int) error {

	switch optionID {
	case 1:
		fmt.Println("===============================================")
		fmt.Println("1. Agregar persona")
		fmt.Println("===============================================")

		id, err := pkg.ReadIntInput(reader, "Ingrese ID")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		name, err := pkg.ReadStringInput(reader, "Ingrese nombre")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		age, err := pkg.ReadIntInput(reader, "Ingrese edad")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		height, err := pkg.ReadFloatInput(reader, "Ingrese estatura")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}
		newPerson := person.NewPerson(id, name, age, height)

		err = crud.AddPersonToList(newPerson)
		if err != nil {
			fmt.Println("error: ", err)
			return err
		}

		fmt.Println("Persona agregada exitosamente")
	case 2:
		fmt.Println("===============================================")
		fmt.Println("2. Eliminar persona")
		fmt.Println("===============================================")

		id, err := pkg.ReadIntInput(reader, "Ingrese el ID de la persona que quiere eliminar")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		err = crud.DeletePersonToList(id)
		if err != nil {
			fmt.Println("error: ", err)
			return err
		}

		fmt.Println("Persona eliminada exitosamente")
	case 3:
		fmt.Println("===============================================")
		fmt.Println("3. Actualizar persona")
		fmt.Println("===============================================")

		id, err := pkg.ReadIntInput(reader, "Ingrese ID")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		name, err := pkg.ReadStringInput(reader, "Ingrese nombre")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		age, err := pkg.ReadIntInput(reader, "Ingrese edad")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		height, err := pkg.ReadFloatInput(reader, "Ingrese estatura")
		if err != nil {
			fmt.Println("Error: ", err)
			return nil
		}

		updatePerson := &person.Person{
			ID:     id,
			Name:   name,
			Age:    age,
			Height: height,
		}

		err = crud.UpdatePersonInList(id, updatePerson)
		if err != nil {
			fmt.Println("error: ", err)
			return err
		}

		fmt.Println("Persona actualizada exitosamente")

	case 4:
		fmt.Println("===============================================")
		fmt.Println("4. Buscar persona por ID")
		fmt.Println("===============================================")

		id, err := pkg.ReadIntInput(reader, "Ingrese el ID")
		if err != nil {
			fmt.Println("error: ", err)
			return err
		}

		person, err := crud.GetPersonByID(id)
		if err != nil {
			fmt.Println("Error:", err)
			return err
		}

		fmt.Println("Persona encontrada:")

		// %-5s: Cadena alineada a la izquierda, con ancho de 5 (para ID)
		// %-20s: Cadena alineada a la izquierda, con ancho de 20 (para Name)
		// %-5d: Entero alineado a la izquierda, con ancho de 5 (para Age)
		// %-7.2f: Float con 2 decimales, alineado a la izquierda, ancho de 7 (para Height)
		fmt.Printf("%-5s %-20s %-5s %-7s\n", "ID", "NOMBRE", "EDAD", "ALTURA")
		fmt.Println("----- -------------------- ----- -------")

		fmt.Printf(
			"%-5d %-20s %-5d %-7.2f\n",
			person.ID,
			person.Name,
			person.Age,
			person.Height,
		)
		fmt.Println("-----------------------------------------------")
	case 5:
		fmt.Println("===============================================")
		fmt.Println("5. Listar personas")
		fmt.Println("===============================================")

		list, err := crud.GetPersonList()
		if err != nil {
			fmt.Println("error al obtener la lista: ", err)
			return err
		}

		if len(list) == 0 {
			fmt.Println("No hay personas en la lista")
			return nil
		}

		fmt.Printf("%-5s %-20s %-5s %-7s\n", "ID", "NOMBRE", "EDAD", "ALTURA")
		fmt.Println("----- -------------------- ----- -------")

		for _, person := range list {
			// %-5s: Cadena alineada a la izquierda, con ancho de 5 (para ID)
			// %-20s: Cadena alineada a la izquierda, con ancho de 20 (para Name)
			// %-5d: Entero alineado a la izquierda, con ancho de 5 (para Age)
			// %-7.2f: Float con 2 decimales, alineado a la izquierda, ancho de 7 (para Height)
			fmt.Printf(
				"%-5d %-20s %-5d %-7.2f\n",
				person.ID,
				person.Name,
				person.Age,
				person.Height,
			)
		}
		fmt.Println("-----------------------------------------------")
	case 6:
		fmt.Println("Saliendo...")
		return nil
	default:
		fmt.Println("Opción no válida, intente de nuevo.")
	}
	return nil
}

func (m *Menu) RunUserMenu(crud person.UsersCrud) {
	reader := bufio.NewReader(os.Stdin)

	for {
		fmt.Printf("\n==================================\n")
		fmt.Printf("    %s\n", m.Title)
		fmt.Printf("==================================\n")

		for i := 0; i < len(m.Items); i++ {
			items := m.Items[i]
			fmt.Printf(" [%d] %s", items.ID, items.Label)
		}
		fmt.Printf("[0] Salir\n")
		fmt.Printf("----------------------------------\n")

		if m.Message != "" {
			fmt.Printf("%s\n", m.Message)
		}

		optionID, err := pkg.ReadIntInput(reader, "Ingrese una opción: ")
		if err != nil {
			fmt.Println("Error leyendo la opción:", err)
			continue
		}

		if optionID == 0 {
			fmt.Println("Saliendo del menú...")
			break
		}

		err = handleMenu(crud, reader, optionID)
		if err != nil {
			fmt.Println("Error manejando la opción del menú:", err)
		}
	}
}
