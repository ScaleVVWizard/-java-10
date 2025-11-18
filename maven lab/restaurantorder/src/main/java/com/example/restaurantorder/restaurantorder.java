package com.example;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class restaurantorder extends JFrame {
    private Map<String, Double> menuPrices;
    private Map<String, JCheckBox> dishCheckboxes;
    private Map<String, JSpinner> dishSpinners;
    private JTextArea receiptArea;
    private JLabel totalLabel;

    public restaurantorder() {
        initializeMenu();
        initializeUI();
    }

    private void initializeMenu() {
        menuPrices = new HashMap<>();
        menuPrices.put("Стейк рибай", 850.0);
        menuPrices.put("Омлет по-Кузбасски", 350.0);
        menuPrices.put("Паста Карбонара", 450.0);
        menuPrices.put("Пицца четыре сыра", 600.0);
        menuPrices.put("Суп Том Ям", 380.0);
        menuPrices.put("Десерт Тирамису", 280.0);

        dishCheckboxes = new HashMap<>();
        dishSpinners = new HashMap<>();
    }

    private void initializeUI() {
        setTitle("Ресторан - Оформление заказа");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Панель выбора блюд
        JPanel menuPanel = createMenuPanel();
        JScrollPane menuScrollPane = new JScrollPane(menuPanel);
        menuScrollPane.setPreferredSize(new Dimension(400, 300));

        // Панель чека
        JPanel receiptPanel = createReceiptPanel();

        // Кнопка расчета
        JButton calculateButton = new JButton("Рассчитать заказ");
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateOrder();
            }
        });

        // Добавляем компоненты на форму
        add(menuScrollPane, BorderLayout.WEST);
        add(receiptPanel, BorderLayout.CENTER);
        add(calculateButton, BorderLayout.SOUTH);

        // Настройки окна
        setSize(800, 500);
        setLocationRelativeTo(null);
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Меню ресторана"));

        for (String dish : menuPrices.keySet()) {
            JPanel dishPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

            // Чекбокс для выбора блюда
            JCheckBox checkBox = new JCheckBox();
            checkBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateSpinnerState(dish, checkBox.isSelected());
                }
            });


            SpinnerModel spinnerModel = new SpinnerNumberModel(1, 1, 10, 1);
            JSpinner spinner = new JSpinner(spinnerModel);
            spinner.setEnabled(false); // По умолчанию выключен


            JLabel dishLabel = new JLabel(dish + " - " + menuPrices.get(dish) + " руб.");
            dishLabel.setPreferredSize(new Dimension(200, 25));

            dishPanel.add(checkBox);
            dishPanel.add(dishLabel);
            dishPanel.add(new JLabel("Кол-во:"));
            dishPanel.add(spinner);

            panel.add(dishPanel);

            // Сохраняем ссылки
            dishCheckboxes.put(dish, checkBox);
            dishSpinners.put(dish, spinner);
        }

        return panel;
    }

    private JPanel createReceiptPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Чек"));

        receiptArea = new JTextArea(15, 30);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        receiptArea.setText("Выберите блюда из меню и нажмите 'Рассчитать заказ'");

        totalLabel = new JLabel("Общая сумма: 0.00 руб.");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JScrollPane(receiptArea), BorderLayout.CENTER);
        panel.add(totalLabel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateSpinnerState(String dish, boolean selected) {
        JSpinner spinner = dishSpinners.get(dish);
        spinner.setEnabled(selected);
        if (selected) {
            spinner.setValue(1);
        } else {
            spinner.setValue(1);
        }
    }

    private void calculateOrder() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("---ЧЕК РЕСТОРАНА ---\n\n");
        receipt.append(String.format("%-20s %-10s %-10s\n", "Блюдо", "Кол-во", "Стоимость"));
        receipt.append("----------------------------------------\n");

        double total = 0.0;
        boolean hasSelection = false;

        for (String dish : menuPrices.keySet()) {
            JCheckBox checkBox = dishCheckboxes.get(dish);
            JSpinner spinner = dishSpinners.get(dish);

            if (checkBox.isSelected()) {
                hasSelection = true;
                int quantity = (Integer) spinner.getValue();
                double price = menuPrices.get(dish);
                double dishTotal = price * quantity;
                total += dishTotal;

                receipt.append(String.format("%-20s %-10d %-10.2f руб.\n",
                        dish, quantity, dishTotal));
            }
        }

        if (!hasSelection) {
            receiptArea.setText("Не выбрано ни одного блюда!\nВыберите блюда из меню.");
            totalLabel.setText("Общая сумма: 0.00 руб.");
        } else {
            receipt.append("----------------------------------------\n");
            receipt.append(String.format("%-20s %-10s %-10.2f руб.",
                    "ИТОГО:", "", total));

            receiptArea.setText(receipt.toString());
            totalLabel.setText(String.format("Общая сумма: %.2f руб.", total));
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }


        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new restaurantorder().setVisible(true);
            }
        });
    }
}