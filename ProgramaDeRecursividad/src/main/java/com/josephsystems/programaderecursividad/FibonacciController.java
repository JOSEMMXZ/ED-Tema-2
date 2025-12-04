package com.josephsystems.programaderecursividad;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class FibonacciController {

    @FXML
    private TextField inputNumber;

    @FXML
    private Button btnCalcular;

    @FXML
    private Label lblResultado;

    // Método recursivo para calcular Fibonacci
    private long fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    @FXML
    private void calcularFibonacci() {
        try {
            int num = Integer.parseInt(inputNumber.getText());
            if (num < 0) {
                lblResultado.setText("Ingrese un número entero positivo");
            } else {
                long resultado = fibonacci(num);
                lblResultado.setText("Fibonacci de " + num + " = " + resultado);
            }
        } catch (NumberFormatException e) {
            lblResultado.setText("Por favor ingrese un número válido");
        }
    }
}