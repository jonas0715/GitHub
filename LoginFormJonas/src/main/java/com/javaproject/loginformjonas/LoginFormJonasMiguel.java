/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.javaproject.loginformjonas;

/**
 *
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFormJonasMiguel extends JFrame {

    JLabel lblUsername, lblPassword;
    JTextField txtName;
    JPasswordField txtPass;
    JButton btnLogin, btnClear, btnExit;
    JPanel inputPanel, buttonPanel;

    public LoginFormJonasMiguel() {
        setTitle("My Login Form");
        setSize(380, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));

        // Input Panel for Labels and Text Fields with GridBagLayout for centering
        inputPanel = new JPanel(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add some space between components

        lblUsername = new JLabel("Username");
        txtName = new JTextField(15);  // Set the width of the text field
        lblPassword = new JLabel("Password");
        txtPass = new JPasswordField(15);  // Set the width of the password field

        // Setting the constraints and adding components to the inputPanel
        gbc.gridx = 0; 
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        inputPanel.add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        inputPanel.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        inputPanel.add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        inputPanel.add(txtPass, gbc);

        // Add inputPanel to the center of the frame
        add(inputPanel, BorderLayout.CENTER);

        // Button Panel for Buttons
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        btnLogin = new JButton("Login");
        btnClear = new JButton("Clear");
        btnExit = new JButton("Exit");

        buttonPanel.add(btnLogin);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExit);

        add(buttonPanel, BorderLayout.SOUTH);

        // Login logic
        btnLogin.addActionListener(e -> {
            String username = txtName.getText();
            String password = new String(txtPass.getPassword());

            if (username.equals("bpsucict") && password.equals("12345")) {
                PizzaOrderForm pizzaOrderForm = new PizzaOrderForm();
                pizzaOrderForm.setVisible(true);
                dispose(); // Close login form
            } else {
                JOptionPane.showMessageDialog(this, "Invalid login details. Try again.");
                txtName.setText("");
                txtPass.setText("");
            }
        });

        btnClear.addActionListener(e -> {
            txtName.setText("");
            txtPass.setText("");
        });

        btnExit.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFormJonasMiguel().setVisible(true));
    }
}

// Pizza Order Form Class
class PizzaOrderForm extends JFrame {

    JLabel lblName, lblAddress, lblFlavor, lblPizzaSize, lblPizzaPrice, lblDrinks, lblDrinkSize,
            lblDrinkPrice, lblItemOrder, lblPrice, lblTotal, lblTotalAmt, lblAmtPay,
            lblCash, lblChange;

    JTextField txtName, txtAddress, txtPizzaPrice, txtDrinkPrice, txtAmt, txtCash, txtChange;

    JList<String> listFlavor, listDrinks, listOrder, listPrice;
    DefaultListModel<String> modelOrder, modelPrice;

    JComboBox<String> cmbPizzaSize, cmbDrinkSize;

    JButton btnOrder, btnPay;

    public PizzaOrderForm() {
        setTitle("My Pizza Order Form");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Customer Information
        lblName = new JLabel("Customer Name");
        lblName.setBounds(20, 20, 120, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(235, 20, 325, 25);
        add(txtName);

        lblAddress = new JLabel("Address");
        lblAddress.setBounds(20, 60, 120, 25);
        add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(235, 60, 325, 25);
        add(txtAddress);

        // Pizza Selection
        lblFlavor = new JLabel("Flavor");
        lblFlavor.setBounds(20, 100, 120, 50);
        add(lblFlavor);
        listFlavor = new JList<>(new String[]{"Hawaiian", "Ham and Cheese", "Pepperoni", "Overload"});
        JScrollPane flavorPane = new JScrollPane(listFlavor);
        flavorPane.setBounds(20, 150, 125, 120);
        add(flavorPane);

        lblPizzaSize = new JLabel("Pizza Size");
        lblPizzaSize.setBounds(222, 100, 100, 50);
        add(lblPizzaSize);
        cmbPizzaSize = new JComboBox<>(new String[]{"Small", "Medium", "Large", "Family"});
        cmbPizzaSize.setBounds(220, 145, 100, 30);
        add(cmbPizzaSize);

        lblPizzaPrice = new JLabel("Pizza Price");
        lblPizzaPrice.setBounds(222, 180, 100, 25);
        add(lblPizzaPrice);
        txtPizzaPrice = new JTextField();
        txtPizzaPrice.setBounds(220, 210, 105, 35);
        txtPizzaPrice.setEditable(false);
        add(txtPizzaPrice);

        // Drinks Selection
        lblDrinks = new JLabel("Drinks");
        lblDrinks.setBounds(360, 100, 100, 50);
        add(lblDrinks);
        listDrinks = new JList<>(new String[]{"Water", "Sprite", "Royal", "Iced Tea"});
        JScrollPane drinksPane = new JScrollPane(listDrinks);
        drinksPane.setBounds(360, 150, 115, 93);
        add(drinksPane);

        lblDrinkSize = new JLabel("Drink Size");
        lblDrinkSize.setBounds(490, 113, 100, 25);
        add(lblDrinkSize);
        cmbDrinkSize = new JComboBox<>(new String[]{"Regular", "Large"});
        cmbDrinkSize.setBounds(485, 148, 115, 25);
        add(cmbDrinkSize);

        lblDrinkPrice = new JLabel("Drink Price");
        lblDrinkPrice.setBounds(490, 180, 100, 25);
        add(lblDrinkPrice);
        txtDrinkPrice = new JTextField();
        txtDrinkPrice.setBounds(488, 210, 110, 35);
        txtDrinkPrice.setEditable(false);
        add(txtDrinkPrice);

        btnOrder = new JButton("Place your Order");
        btnOrder.setBounds(220, 250, 120, 35);
        add(btnOrder);

        // Order Summary
        lblItemOrder = new JLabel("Item Ordered");
        lblItemOrder.setBounds(20, 290, 120, 10);
        add(lblItemOrder);
        modelOrder = new DefaultListModel<>();
        listOrder = new JList<>(modelOrder);
        JScrollPane orderPane = new JScrollPane(listOrder);
        orderPane.setBounds(20, 320, 170, 150);
        add(orderPane);

        lblPrice = new JLabel("Price");
        lblPrice.setBounds(210, 285, 100, 25);
        add(lblPrice);
        modelPrice = new DefaultListModel<>();
        listPrice = new JList<>(modelPrice);
        JScrollPane pricePane = new JScrollPane(listPrice);
        pricePane.setBounds(210, 320, 85, 150);
        add(pricePane);

        lblTotal = new JLabel("Total");
        lblTotal.setBounds(212, 470, 100, 25);
        add(lblTotal);
        lblTotalAmt = new JLabel("0");
        lblTotalAmt.setBounds(288, 470, 100, 25);
        add(lblTotalAmt);

        // Payment Section
        lblAmtPay = new JLabel("Amount to Pay");
        lblAmtPay.setBounds(362, 312, 120, 25);
        add(lblAmtPay);
        txtAmt = new JTextField("0");
        txtAmt.setBounds(495, 312, 100, 25);
        txtAmt.setEditable(false);
        add(txtAmt);

        lblCash = new JLabel("Given Cash");
        lblCash.setBounds(362, 355, 120, 25);
        add(lblCash);
        txtCash = new JTextField("0");
        txtCash.setBounds(495, 355, 100, 25);
        add(txtCash);

        btnPay = new JButton("Pay Order");
        btnPay.setBounds(600, 357, 90, 25);
        btnPay.setFont(new Font("Arial", Font.PLAIN, 12)); 
        add(btnPay);

        lblChange = new JLabel("Change");
        lblChange.setBounds(362, 400, 120, 25);
        add(lblChange);
        txtChange = new JTextField("0");
        txtChange.setBounds(495, 400, 100, 25);
        txtChange.setEditable(false);
        add(txtChange);

        // Event Listeners
        cmbPizzaSize.addItemListener(e -> {
            String size = (String) cmbPizzaSize.getSelectedItem();
            int price = 0;
            switch (size) {
                case "Small":
                    price = 300;
                    break;
                case "Medium":
                    price = 450;
                    break;
                case "Large":
                    price = 500;
                    break;
                case "Family":
                    price = 550;
                    break;
            }
            txtPizzaPrice.setText(String.valueOf(price));
        });

        cmbDrinkSize.addItemListener(e -> {
            String size = (String) cmbDrinkSize.getSelectedItem();
            int price = 0;
            switch (size) {
                case "Regular":
                    price = 30;
                    break;
                case "Large":
                    price = 50;
                    break;
            }
            txtDrinkPrice.setText(String.valueOf(price));
        });

        btnOrder.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String pizza = listFlavor.getSelectedValue();
                String pizzaSize = (String) cmbPizzaSize.getSelectedItem();
                String drink = listDrinks.getSelectedValue();
                String drinkSize = (String) cmbDrinkSize.getSelectedItem();

                if (pizza == null || drink == null) {
                    JOptionPane.showMessageDialog(null, "Please select both pizza and drink.");
                    return;
                }

                int pizzaPrice = Integer.parseInt(txtPizzaPrice.getText());
                int drinkPrice = Integer.parseInt(txtDrinkPrice.getText());
                int total = pizzaPrice + drinkPrice;

                modelOrder.addElement(pizza + " - " + pizzaSize + ", " + drink + " - " + drinkSize);
                modelPrice.addElement(String.valueOf(total));

                int currentTotal = Integer.parseInt(lblTotalAmt.getText());
                currentTotal += total;
                lblTotalAmt.setText(String.valueOf(currentTotal));
                txtAmt.setText(String.valueOf(currentTotal));
            }
        });

        btnPay.addActionListener(e -> {
            try {
                int amountToPay = Integer.parseInt(txtAmt.getText());
                int givenCash = Integer.parseInt(txtCash.getText());

                if (givenCash < amountToPay) {
                    JOptionPane.showMessageDialog(null, "Not enough cash!");
                } else {
                    int change = givenCash - amountToPay;
                    txtChange.setText(String.valueOf(change));

                    // Payment successful, exit the entire application
                    JOptionPane.showMessageDialog(null, "Payment Successful! Exiting...");
                    System.exit(0); // This line will terminate the application
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Enter valid numbers for cash.");
            }
        });
    }
}
