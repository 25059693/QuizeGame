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
import java.io.*;

public class HedgeYourBetUsingFile extends HedgeYourBet {
    private static final String FILE_NAME = "previous_score.txt";
    private int previousScore = 0;

    public HedgeYourBetUsingFile() {
        super();
        readPreviousScore();
        setTitle("Hedge Your Bet Quiz (File Persistence)");
        JOptionPane.showMessageDialog(this, "Welcome back!\nPrevious Game Score: " + previousScore);
    }

    private void readPreviousScore() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line = reader.readLine();
                if (line != null) {
                    previousScore = Integer.parseInt(line.trim());
                }
            } catch (IOException | NumberFormatException e) {
                previousScore = 0;
            }
        } else {
            previousScore = 0;
        }
    }

    private void saveCurrentScore(int score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(String.valueOf(score));
        } catch (IOException e) {
            System.err.println("Error saving score to file: " + e.getMessage());
        }
    }

    @Override
    protected void finishGame() {
        // Retrieve current score before calling super finishGame
        try {
            java.lang.reflect.Field field = HedgeYourBet.class.getDeclaredField("totalPoints");
            field.setAccessible(true);
            int currentScore = field.getInt(this);
            saveCurrentScore(currentScore);
        } catch (Exception e) {
            e.printStackTrace();
        }

        super.finishGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HedgeYourBetUsingFile().setVisible(true);
        });
    }
}
