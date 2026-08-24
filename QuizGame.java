/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quizgame;

/**
 *
 * @author Creator
 */


import javax.swing.SwingUtilities;

public class QuizGame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Launches the original game
            new HedgeYourBet().setVisible(true);
            
            // If you want to run the file persistence version instead, 
            // comment out the line above and uncomment the line below:
            // new HedgeYourBetUsingFile().setVisible(true);
        });
    }
}
