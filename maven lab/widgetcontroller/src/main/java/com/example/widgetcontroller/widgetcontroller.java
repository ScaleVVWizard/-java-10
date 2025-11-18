package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class widgetcontroller extends JFrame {
    private JCheckBox textFieldCheckBox;
    private JCheckBox buttonCheckBox;
    private JCheckBox labelCheckBox;
    private JCheckBox comboBoxCheckBox;

    private JTextField textField;
    private JButton button;
    private JLabel label;
    private JComboBox<String> comboBox;

    public widgetcontroller() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Контроллер виджетов");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        // Создаем чекбоксы
        textFieldCheckBox = new JCheckBox("Показать текстовое поле", true);
        buttonCheckBox = new JCheckBox("Показать кнопку", true);
        labelCheckBox = new JCheckBox("Показать метку", true);
        comboBoxCheckBox = new JCheckBox("Показать выпадающий список", true);

        // Создаем виджеты
        textField = new JTextField("Текстовое поле");
        button = new JButton("Нажми меня");
        label = new JLabel("Это метка");
        comboBox = new JComboBox<>(new String[]{"Пункт 1", "Пункт 2", "Пункт 3"});

        // Добавляем обработчики для чекбоксов
        textFieldCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setVisible(textFieldCheckBox.isSelected());
            }
        });

        buttonCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                button.setVisible(buttonCheckBox.isSelected());
            }
        });

        labelCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setVisible(labelCheckBox.isSelected());
            }
        });

        comboBoxCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                comboBox.setVisible(comboBoxCheckBox.isSelected());
            }
        });

        // Добавляем компоненты на форму
        add(textFieldCheckBox);
        add(textField);

        add(buttonCheckBox);
        add(button);

        add(labelCheckBox);
        add(label);

        add(comboBoxCheckBox);
        add(comboBox);

        // Настройки окна
        setSize(500, 200);
        setLocationRelativeTo(null);
        setResizable(false);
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
                new widgetcontroller().setVisible(true);
            }
        });
    }
}