package com.tictactoe;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe {
    int borderWidth = 600;
    int borderHeight = 650;

    JFrame frame = new JFrame();
    JPanel textPanel = new JPanel();
    JLabel textLabel = new JLabel();
    JPanel boardPanel = new JPanel();

    JButton[][] board = new JButton[3][3];
    String playerX = "X";
    String playerO = "O";
    String currentPlayer = playerX;

    boolean gameOver = false;
    int turns=0;

    TicTacToe() {
        frame.setTitle("Tic-Tac-Toe");
        frame.setSize(borderWidth, borderHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setText("X's turn.");
        textLabel.setBackground(Color.darkGray);
        textLabel.setOpaque(true);
        textLabel.setFont(new Font("Arial", Font.BOLD, 30));
        textLabel.setForeground(Color.white);
        textLabel.setHorizontalAlignment(JLabel.CENTER);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);

        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton tile = new JButton();
                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);

                board[r][c] = tile;

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (gameOver)
                            return;
                        JButton tile = (JButton) e.getSource();
                        if (tile.getText() == "") {
                            tile.setText(currentPlayer);

                            turns++;
                            checkWinner();

                            if (!gameOver) {
                                currentPlayer = currentPlayer == playerX ? playerO : playerX;
                                textLabel.setText(currentPlayer + "'s turn.");
                            }
                        }
                    }
                });

                boardPanel.add(tile);
            }
        }

        frame.add(textPanel, BorderLayout.NORTH);
        frame.add(boardPanel);
        frame.setVisible(true);
    }

    void checkWinner() {
        // horizontal
        for (int r = 0; r < 3; r++) {
            if (board[r][0].getText() == "")
                continue;
            if (board[r][0].getText() == board[r][1].getText() && board[r][1].getText() == board[r][2].getText()) {
                gameOver = true;
                for (int i = 0; i < 3; i++) {
                    setWinner(board[r][i]);
                }
                return;
            }
        }

        // vertical
        for (int c = 0; c < 3; c++) {
            if (board[0][c].getText() == "")
                continue;
            if (board[0][c].getText() == board[1][c].getText() && board[1][c].getText() == board[2][c].getText()) {
                gameOver = true;
                for (int i = 0; i < 3; i++) {
                    setWinner(board[i][c]);
                }
                return;
            }
        }

        // diagonal
        if (board[0][0].getText() == board[1][1].getText() && board[1][1].getText() == board[2][2].getText()
                && board[0][0].getText() != "") {
            gameOver = true;
            for (int i = 0; i < 3; i++) {
                setWinner(board[i][i]);
            }
            return;
        }

        // anti-diagonal
        if (board[0][2].getText() == board[1][1].getText() && board[1][1].getText() == board[2][0].getText()
                && board[0][2].getText() != "") {
            gameOver = true;
            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);
            return;
        }

        if(turns ==9 ){
            gameOver=true;
            for(int r=0;r<3;r++){
                for(int c=0;c<3;c++){
                    setTie(board[r][c]);
                }
            }
        }
    }

    void setWinner(JButton tile) {
        tile.setBackground(Color.gray);
        tile.setForeground(Color.green);
        tile.setBorder(null);
        textLabel.setText(currentPlayer + " is the winner");
    }

    void setTie(JButton tile){
        tile.setBackground(Color.gray);
        tile.setForeground(Color.orange);
        textLabel.setText("Its a tie");
    }
}
