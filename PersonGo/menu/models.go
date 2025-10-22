package menu

type MenuItem struct {
	ID    int
	Label string
}

type Menu struct {
	Title    string
	Message  string
	Items    []MenuItem
	OptionID int
}
