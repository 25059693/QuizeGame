/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quizgame;

/**
 *
 * @author Creator
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HedgeYourBet extends JFrame implements ActionListener {
    // UI Components
    private JLabel questionLabel;
    private JCheckBox check1, check2, check3;
    private JButton submitButton;
    private JLabel scoreLabel;

    // Game Data
    private String[] questions = {
        "1. Which state is known as the Golden State?",
        "2. Which state is home to the Everglades?",
        "3. Which state features the city of New York?",
        "4. Which state is famous for Hollywood?",
        "5. Which state has the Statue of Liberty?"
    };

    private String[] options = {"California", "Florida", "New York"};
    private int[] correctAnswers = {0, 1, 2, 0, 2}; // Indexes corresponding to options array

    private int currentQuestionIndex = 0;
    private int totalPoints = 0;

    public HedgeYourBet() {
        setTitle("Hedge Your Bet Quiz");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        check1 = new JCheckBox(options[0]);
        check2 = new JCheckBox(options[1]);
        check3 = new JCheckBox(options[2]);

        submitButton = new JButton("Submit Answer");
        submitButton.addActionListener(this);

        scoreLabel = new JLabel("Current Score: 0", SwingConstants.CENTER);

        add(questionLabel);
        add(check1);
        add(check2);
        add(check3);
        add(submitButton);
        add(scoreLabel);

        loadQuestion();
    }

    private void loadQuestion() {
        if (currentQuestionIndex < questions.length) {
            questionLabel.setText(questions[currentQuestionIndex]);
            check1.setSelected(false);
            check2.setSelected(false);
            check3.setSelected(false);
        } else {
            finishGame();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int selectedCount = 0;
        if (check1.isSelected()) selectedCount++;
        if (check2.isSelected()) selectedCount++;
        if (check3.isSelected()) selectedCount++;

        if (selectedCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one option.");
            return;
        }

        int correctAnswer = correctAnswers[currentQuestionIndex];
        boolean isCorrectSelected = false;

        if (correctAnswer == 0 && check1.isSelected()) isCorrectSelected = true;
        if (correctAnswer == 1 && check2.isSelected()) isCorrectSelected = true;
        if (correctAnswer == 2 && check3.isSelected()) isCorrectSelected = true;

        // Scoring rules
        if (isCorrectSelected && selectedCount == 1) {
            totalPoints += 5;
        } else if (isCorrectSelected && selectedCount == 2) {
            totalPoints += 2;
        } else if (selectedCount == 3) {
            totalPoints += 1;
        } else {
            totalPoints += 0; // Incorrect and < 3 selections
        }

        scoreLabel.setText("Current Score: " + totalPoints);
        currentQuestionIndex++;
        loadQuestion();
    }

    protected void finishGame() {
        String resultMessage;
        if (totalPoints > 21) {
            resultMessage = "Fantastic!";
        } else if (totalPoints > 15) {
            resultMessage = "Very good";
        } else {
            resultMessage = "OK";
        }

        JOptionPane.showMessageDialog(this, "Game Over!\nFinal Score: " + totalPoints + " / 25\nRating: " + resultMessage);
        submitButton.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HedgeYourBet().setVisible(true);
        });
    }
}
