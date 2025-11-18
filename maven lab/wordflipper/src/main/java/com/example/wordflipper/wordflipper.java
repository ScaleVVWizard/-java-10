package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class wordflipper extends JFrame {
    private JTextField leftTextField;
    private JTextField rightTextField;
    private JButton flipButton;
    private boolean isLeftToRight = true;

    private final String RIGHT_ARROW = "→";
    private final String LEFT_ARROW = "←";

    public wordflipper() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Перекидыватель слов");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        leftTextField = new JTextField();
        rightTextField = new JTextField();
        rightTextField.setEditable(false);

        inputPanel.add(leftTextField);
        inputPanel.add(rightTextField);

        flipButton = new JButton(RIGHT_ARROW);
        flipButton.setFont(new Font("Arial", Font.BOLD, 20));
        flipButton.setPreferredSize(new Dimension(80, 40));

        flipButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                flipText();
            }
        });

        add(inputPanel, BorderLayout.CENTER);
        add(flipButton, BorderLayout.SOUTH);

        setSize(400, 150);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void flipText() {
        if (isLeftToRight) {
            // Перекидываем текст слева направо
            String text = leftTextField.getText();
            rightTextField.setText(text);
            leftTextField.setText("");
            flipButton.setText(LEFT_ARROW);
        } else {
            // Перекидываем текст справа налево
            String text = rightTextField.getText();
            leftTextField.setText(text);
            rightTextField.setText("");
            flipButton.setText(RIGHT_ARROW);
        }

        // Меняем направление
        isLeftToRight = !isLeftToRight;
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
                new wordflipper().setVisible(true);
            }
        });
    }
}