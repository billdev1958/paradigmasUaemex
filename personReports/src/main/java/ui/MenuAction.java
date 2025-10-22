/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ui;
import java.io.IOException;
import java.util.InputMismatchException;

/**
 *
 * @author bill
 */
public interface MenuAction {
    void execute() throws IOException, InputMismatchException, RuntimeException;
}
