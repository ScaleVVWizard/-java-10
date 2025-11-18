package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class textflag extends JFrame {
    private JRadioButton[] stripe1Buttons;
    private JRadioButton[] stripe2Buttons;
    private JRadioButton[] stripe3Buttons;
    private JButton drawButton;
    private JLabel resultLabel;

    private String[] colors = {"Красный", "Синий", "Зеленый", "Желтый", "Белый"};
    private Color[] colorValues = {
            Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.WHITE
    };

    public textflag() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Текстовый флаг");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));


        JPanel selectionPanel = createSelectionPanel();

        // Кнопка рисования
        drawButton = new JButton("Нарисовать");
        drawButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Метка для вывода результата
        resultLabel = new JLabel("Выберите цвета для трех полос флага");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Обработчик кнопки
        drawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                drawFlag();
            }
        });

        // Добавляем компоненты на форму
        add(selectionPanel, BorderLayout.CENTER);
        add(drawButton, BorderLayout.SOUTH);
        add(resultLabel, BorderLayout.NORTH);


        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false); // Запрещаем изменение размера окна
    }

    private JPanel createSelectionPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));

        // Создаем группы для RadioButton
        ButtonGroup group1 = new ButtonGroup();
        ButtonGroup group2 = new ButtonGroup();
        ButtonGroup group3 = new ButtonGroup();

        stripe1Buttons = new JRadioButton[colors.length];
        stripe2Buttons = new JRadioButton[colors.length];
        stripe3Buttons = new JRadioButton[colors.length];


        JPanel stripe1Panel = createStripePanel("Первая полоса:", stripe1Buttons, group1);

        JPanel stripe2Panel = createStripePanel("Вторая полоса:", stripe2Buttons, group2);

        JPanel stripe3Panel = createStripePanel("Третья полоса:", stripe3Buttons, group3);

        panel.add(stripe1Panel);
        panel.add(stripe2Panel);
        panel.add(stripe3Panel);

        return panel;
    }

    private JPanel createStripePanel(String title, JRadioButton[] buttons, ButtonGroup group) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder(title));

        for (int i = 0; i < colors.length; i++) {
            buttons[i] = new JRadioButton(colors[i]);
            buttons[i].setBackground(colorValues[i]);
            buttons[i].setOpaque(true);
            group.add(buttons[i]);
            panel.add(buttons[i]);
        }

        // Выбираем первый вариант по умолчанию
        if (buttons.length > 0) {
            buttons[0].setSelected(true);
        }

        return panel;
    }

    private void drawFlag() {
        String color1 = getSelectedColor(stripe1Buttons);
        String color2 = getSelectedColor(stripe2Buttons);
        String color3 = getSelectedColor(stripe3Buttons);

        if (color1 != null && color2 != null && color3 != null) {
            String result = String.format("\"%s, %s, %s\"", color1, color2, color3);
            resultLabel.setText(result);
        } else {
            resultLabel.setText("Пожалуйста, выберите цвета для всех полос!");
        }
    }

    private String getSelectedColor(JRadioButton[] buttons) {
        for (int i = 0; i < buttons.length; i++) {
            if (buttons[i].isSelected()) {
                return colors[i];
            }
        }
        return null;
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
                new textflag().setVisible(true);
            }
        });
    }
}