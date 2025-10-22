package pkg

import (
	"bufio"
	"errors"
	"fmt"
	"strconv"
	"strings"
)

func ReadStringInput(reader *bufio.Reader, prompt string) (string, error) {
	fmt.Print(prompt + ": ")
	input, err := reader.ReadString('\n')
	if err != nil {
		return "", err
	}
	return strings.TrimSpace(input), nil
}

func ReadIntInput(reader *bufio.Reader, prompt string) (int, error) {
	text, err := ReadStringInput(reader, prompt)
	if err != nil {
		return 0, err
	}

	if text == "" {
		return 0, nil
	}

	num, err := strconv.Atoi(text)
	if err != nil {
		return 0, errors.New("debe ingresar un numero valido")
	}
	return num, nil
}

func ReadFloatInput(reader *bufio.Reader, prompt string) (float32, error) {
	text, err := ReadStringInput(reader, prompt)
	if err != nil {
		return 0, nil
	}

	if text == "" {
		return 0, nil
	}

	f, err := strconv.ParseFloat(text, 32)
	if err != nil {
		return 0, errors.New("debe ingresar un numero decimal valido")
	}
	return float32(f), nil
}
