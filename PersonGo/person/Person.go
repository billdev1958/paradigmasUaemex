package person

import (
	"errors"
	"fmt"
)

type UsersCrud interface {
	GetPersonByID(id int) (Person, error)
	GetPersonList() (PersonList, error)
	AddPersonToList(p *Person) error
	DeletePersonToList(id int) error
	UpdatePersonInList(id int, p *Person) error
}

func (pl *PersonList) AddPersonToList(p *Person) error {
	*pl = append(*pl, *p)
	return nil
}

func (pl *PersonList) DeletePersonToList(id int) error {
	for i := 0; i < len(*pl); i++ {
		if (*pl)[i].ID == id {
			*pl = append((*pl)[:i], (*pl)[i+1:]...)
			return nil
		}
	}

	return errors.New("persona no encontrada")
}

func (pl *PersonList) UpdatePersonInList(id int, p *Person) error {
	if p == nil {
		return errors.New("Person is nil")
	}

	if id <= 0 {
		return errors.New("invalid id")
	}

	for i := 0; i < len(*pl); i++ {
		if (*pl)[i].ID == id {

			if p.Name != "" {
				(*pl)[i].Name = p.Name
			}

			if p.Age != 0 {
				(*pl)[i].Age = p.Age
			}

			if p.Height != 0 {
				(*pl)[i].Height = p.Height
			}

			return nil
		}
	}

	return fmt.Errorf("person not found with id: %v", p.ID)
}

func (pl PersonList) GetPersonByID(id int) (Person, error) {
	for i := 0; i < len(pl); i++ {
		if (pl)[i].ID == id {
			return (pl)[i], nil
		}
	}
	return Person{}, errors.New("Person not found")
}

func (pl PersonList) GetPersonList() (PersonList, error) {
	return pl, nil
}
