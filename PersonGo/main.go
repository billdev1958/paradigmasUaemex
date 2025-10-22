package main

import (
	"personGo/menu"
	"personGo/person"
)

func main() {

	personMenu := &menu.Menu{
		Title:   "Menu",
		Message: "Selecciona una opcion",
		Items: []menu.MenuItem{
			{
				ID:    1,
				Label: "Registrar persona.",
			},
			{
				ID:    2,
				Label: "Eliminar Persona.",
			},
			{
				ID:    3,
				Label: "Actualizar Persona.",
			},
			{
				ID:    4,
				Label: "Buscar Persona por ID.",
			},
			{
				ID:    5,
				Label: "Listar Personas.",
			},
		},
	}

	personList := person.PersonList{}

	personMenu.RunUserMenu(&personList)
}
