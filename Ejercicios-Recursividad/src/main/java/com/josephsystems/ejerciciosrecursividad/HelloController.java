package com.josephsystems.ejerciciosrecursividad;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField inputField;
    @FXML private TextArea outputArea;

    // ============================
    //  FACTORIAL
    // ============================

    // Ejercicio 1 → Factorial normal
    @FXML
    private void factorial1() {
        try {
            int n = Integer.parseInt(inputField.getText());
            outputArea.setText("Factorial de " + n + " = " + factorial(n));
        } catch (Exception e) {
            error();
        }
    }

    private long factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    // Ejercicio 2 → Factorial sumado (ejemplo diferente)
    @FXML
    private void factorial2() {
        try {
            int n = Integer.parseInt(inputField.getText());
            long suma = factorial(n) + factorial(n - 1);
            outputArea.setText("Factorial(n) + Factorial(n-1) = " + suma);
        } catch (Exception e) {
            error();
        }
    }

    // ============================
    //  FIBONACCI
    // ============================

    // Ejercicio 1 → Fibonacci simple
    @FXML
    private void fibonacci1() {
        try {
            int n = Integer.parseInt(inputField.getText());
            outputArea.setText("Fibonacci(" + n + ") = " + fibonacci(n));
        } catch (Exception e) {
            error();
        }
    }

    private int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Ejercicio 2 → Lista de secuencia Fibonacci
    @FXML
    private void fibonacci2() {
        try {
            int n = Integer.parseInt(inputField.getText());
            StringBuilder sb = new StringBuilder("Secuencia:\n");
            for (int i = 0; i <= n; i++) {
                sb.append(fibonacci(i)).append(" ");
            }
            outputArea.setText(sb.toString());
        } catch (Exception e) {
            error();
        }
    }

    // ============================
    //  TORRES DE HANOI
    // ============================

    // Ejercicio 1 → Resolver Hanoi
    @FXML
    private void hanoi1() {
        try {
            int n = Integer.parseInt(inputField.getText());
            outputArea.clear();
            hanoi(n, 'A', 'C', 'B');
        } catch (Exception e) {
            error();
        }
    }

    private void hanoi(int discos, char origen, char destino, char auxiliar) {
        if (discos == 1) {
            outputArea.appendText("Mover disco 1 de " + origen + " → " + destino + "\n");
            return;
        }
        hanoi(discos - 1, origen, auxiliar, destino);
        outputArea.appendText("Mover disco " + discos + " de " + origen + " → " + destino + "\n");
        hanoi(discos - 1, auxiliar, destino, origen);
    }

    // Ejercicio 2 → Contar movimientos
    @FXML
    private void hanoi2() {
        try {
            int n = Integer.parseInt(inputField.getText());
            long movimientos = (long) (Math.pow(2, n) - 1);
            outputArea.setText("Número total de movimientos con " + n + " discos:\n" + movimientos);
        } catch (Exception e) {
            error();
        }
    }

    // ============================
    //  ERROR
    // ============================
    private void error() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText("Ingrese un número válido.");
        alert.show();
    }
}