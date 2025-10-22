package person

type Person struct {
	ID     int
	Name   string
	Age    int
	Height float32
}

type PersonList []Person

func NewPerson(id int, name string, age int, height float32) *Person {
	return &Person{
		ID:     id,
		Name:   name,
		Age:    age,
		Height: height,
	}
}
