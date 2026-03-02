import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SpiralTicTacToe extends JFrame {
    private JButton[][] buttons;
    private char currentPlayer;

    public SpiralTicTacToe() {
        buttons = new JButton[3][3];
        currentPlayer = 'X';

        initializeUI();
    }

    private void initializeUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Spiral Tic-Tac-Toe");
        setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.PLAIN, 40));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].addActionListener(new ButtonClickListener());
                add(buttons[i][j]);
            }
        }

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton clickedButton = (JButton) e.getSource();

            if (clickedButton.getText().equals("")) {
                clickedButton.setText(String.valueOf(currentPlayer));

                if (checkForWin()) {
                    JOptionPane.showMessageDialog(SpiralTicTacToe.this, "Player " + currentPlayer + " wins!");
                    resetGame();
                } else if (checkForDraw()) {
                    JOptionPane.showMessageDialog(SpiralTicTacToe.this, "It's a draw!");
                    resetGame();
                } else {
                    switchPlayer();
                }
            }
        }

        private boolean checkForWin() {
            // Check rows, columns, and diagonals for a win
            return checkRows() || checkColumns() || checkDiagonals();
        }

        private boolean checkRows() {
            for (int i = 0; i < 3; i++) {
                if (buttons[i][0].getText().equals(String.valueOf(currentPlayer)) &&
                        buttons[i][1].getText().equals(String.valueOf(currentPlayer)) &&
                        buttons[i][2].getText().equals(String.valueOf(currentPlayer))) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkColumns() {
            for (int i = 0; i < 3; i++) {
                if (buttons[0][i].getText().equals(String.valueOf(currentPlayer)) &&
                        buttons[1][i].getText().equals(String.valueOf(currentPlayer)) &&
                        buttons[2][i].getText().equals(String.valueOf(currentPlayer))) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkDiagonals() {
            return (buttons[0][0].getText().equals(String.valueOf(currentPlayer)) &&
                    buttons[1][1].getText().equals(String.valueOf(currentPlayer)) &&
                    buttons[2][2].getText().equals(String.valueOf(currentPlayer))) ||
                    (buttons[0][2].getText().equals(String.valueOf(currentPlayer)) &&
                            buttons[1][1].getText().equals(String.valueOf(currentPlayer)) &&
                            buttons[2][0].getText().equals(String.valueOf(currentPlayer)));
        }

        private boolean checkForDraw() {
            // Check if all buttons are filled
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (buttons[i][j].getText().equals("")) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void switchPlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
        currentPlayer = 'X';
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SpiralTicTacToe());
    }
}

