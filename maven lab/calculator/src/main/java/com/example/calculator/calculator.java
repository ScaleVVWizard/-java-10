package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class calculator extends JFrame {
    private JTextField display;
    private JButton[] numberButtons;
    private JButton[] functionButtons;
    private JButton addButton, subButton, mulButton, divButton;
    private JButton decButton, equButton, delButton, clrButton, negButton;

    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public calculator() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Поле вывода
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setText("0");

        // Панель кнопок
        JPanel buttonPanel = createButtonPanel();

        // Добавляем компоненты на форму
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        // Настройки окна
        setSize(300, 400);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 5, 5));


        initializeButtons();


        panel.add(clrButton);
        panel.add(delButton);
        panel.add(negButton);
        panel.add(divButton);


        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);


        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);


        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);

        // Пятый ряд
        panel.add(numberButtons[0]);
        panel.add(decButton);
        panel.add(equButton);

        return panel;
    }

    private void initializeButtons() {

        numberButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            final int digit = i;
            numberButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (display.getText().equals("0")) {
                        display.setText(String.valueOf(digit));
                    } else {
                        display.setText(display.getText() + digit);
                    }
                }
            });
        }


        addButton = createFunctionButton("+");
        subButton = createFunctionButton("-");
        mulButton = createFunctionButton("×");
        divButton = createFunctionButton("÷");
        decButton = createFunctionButton(".");
        equButton = createFunctionButton("=");
        delButton = createFunctionButton("DEL");
        clrButton = createFunctionButton("C");
        negButton = createFunctionButton("±");


        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation('+');
            }
        });

        subButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation('-');
            }
        });

        mulButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation('×');
            }
        });

        divButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performOperation('÷');
            }
        });

        decButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            }
        });

        equButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateResult();
            }
        });

        delButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = display.getText();
                if (text.length() > 1) {
                    display.setText(text.substring(0, text.length() - 1));
                } else {
                    display.setText("0");
                }
            }
        });

        clrButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display.setText("0");
                num1 = 0;
                num2 = 0;
                result = 0;
            }
        });

        negButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = display.getText();
                if (!text.equals("0")) {
                    if (text.startsWith("-")) {
                        display.setText(text.substring(1));
                    } else {
                        display.setText("-" + text);
                    }
                }
            }
        });
    }

    private JButton createFunctionButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(new Color(200, 200, 200));
        return button;
    }

    private void performOperation(char op) {
        num1 = Double.parseDouble(display.getText());
        operator = op;
        display.setText("0");
    }

    private void calculateResult() {
        num2 = Double.parseDouble(display.getText());

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '×':
                result = num1 * num2;
                break;
            case '÷':
                if (num2 == 0) {
                    display.setText("Ошибка: деление на 0!");
                    return;
                }
                result = num1 / num2;
                break;
        }

        // Форматируем результат (убираем .0 если число целое)
        if (result == (long) result) {
            display.setText(String.format("%d", (long) result));
        } else {
            display.setText(String.format("%.6f", result).replaceAll("0*$", "").replaceAll("\\.$", ""));
        }

        num1 = result;
    }

    public static void main(String[] args) {
        // Устанавливаем Look and Feel системы
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Запускаем приложение в Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new calculator().setVisible(true);
            }
        });
    }
}