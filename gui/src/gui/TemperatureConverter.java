package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TemperatureConverter extends JFrame
        implements ActionListener {

    JTextField input;
    JLabel result;
    JButton cToF, fToC, clear;

    TemperatureConverter() {

        // Student Details
        setTitle("Temperature name:A.karthikeyan, reg no:2117250020186 Converter");
        setSize(450, 350);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Name and Register Number
       

       

        // Title
        JLabel title = new JLabel("Temperature Converter");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // Input Label
        JLabel label = new JLabel("Enter Temperature:");

        // Input Field
        input = new JTextField(15);

        // Buttons
        cToF = new JButton("Celsius to Fahrenheit");
        fToC = new JButton("Fahrenheit to Celsius");
        clear = new JButton("Clear");

        // Result Label
        result = new JLabel("Result: ");

        result.setFont(new Font("Arial", Font.BOLD, 16));

        // Button Actions
        cToF.addActionListener(this);
        fToC.addActionListener(this);
        clear.addActionListener(this);

        // Add Components
       
        add(title);
        add(label);
        add(input);
        add(cToF);
        add(fToC);
        add(clear);
        add(result);

        // Display Window
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Action Performed
    public void actionPerformed(ActionEvent e) {

        // Clear Button
        if (e.getSource() == clear) {
            input.setText("");
            result.setText("Result: ");
            return;
        }

        try {

            double temp = Double.parseDouble(input.getText());

            double converted;

            // Celsius to Fahrenheit
            if (e.getSource() == cToF) {

                converted = (temp * 9 / 5) + 32;

                result.setText(
                    "Fahrenheit: " + converted + " °F"
                );
            }

            // Fahrenheit to Celsius
            else if (e.getSource() == fToC) {

                converted = (temp - 32) * 5 / 9;

                result.setText(
                    "Celsius: " + converted + " °C"
                );
            }

        } catch (NumberFormatException ex) {

            result.setText("Please enter a valid number!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        System.out.println("Name: A. Karthikeyan");
        System.out.println("Register No: 2117250020186");

        SwingUtilities.invokeLater(() ->
            new TemperatureConverter()
        );
    }
}