package finalexam.GuiSir;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;
import java.util.Random;

public class SnakeGame extends JFrame {

    private GamePanel gamePanel;

    public SnakeGame() {
        setTitle("Snake Game");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        gamePanel = new GamePanel();
        add(gamePanel);

        addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                gamePanel.processKeyInput(e.getKeyCode());
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });

        setFocusable(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.setVisible(true);
        });
    }
}

class GamePanel extends JPanel implements ActionListener {

    private LinkedList<Point> snake;
    private int direction;
    private boolean running;
    private Timer timer;
    private Point food;

    public GamePanel() {
        snake = new LinkedList<>();
        snake.add(new Point(50, 50));
        snake.add(new Point(40, 50));
        snake.add(new Point(30, 50));
        direction = KeyEvent.VK_RIGHT; // initial direction
        running = true;

        generateFood();

        timer = new Timer(100, this);
        timer.start();
    }

    public void processKeyInput(int keyCode) {
        if ((keyCode == KeyEvent.VK_LEFT) && (direction != KeyEvent.VK_RIGHT)) {
            direction = KeyEvent.VK_LEFT;
        } else if ((keyCode == KeyEvent.VK_RIGHT) && (direction != KeyEvent.VK_LEFT)) {
            direction = KeyEvent.VK_RIGHT;
        } else if ((keyCode == KeyEvent.VK_UP) && (direction != KeyEvent.VK_DOWN)) {
            direction = KeyEvent.VK_UP;
        } else if ((keyCode == KeyEvent.VK_DOWN) && (direction != KeyEvent.VK_UP)) {
            direction = KeyEvent.VK_DOWN;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (running) {
            drawSnake(g);
            drawFood(g);
        } else {
            drawGameOver(g);
        }
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x, point.y, 10, 10);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(food.x, food.y, 10, 10);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Game Over", getWidth() / 2 - 70, getHeight() / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkCollision();
            repaint();
        }
    }

    private void move() {
        Point head = snake.getFirst();
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
            case KeyEvent.VK_LEFT:
                newHead.x -= 10;
                break;
            case KeyEvent.VK_RIGHT:
                newHead.x += 10;
                break;
            case KeyEvent.VK_UP:
                newHead.y -= 10;
                break;
            case KeyEvent.VK_DOWN:
                newHead.y += 10;
                break;
        }

        snake.addFirst(newHead);

        if (newHead.equals(food)) {
            generateFood();
        } else {
            snake.removeLast();
        }
    }

    private void generateFood() {
        Random random = new Random();
        int x = random.nextInt(getWidth() / 10) * 10;
        int y = random.nextInt(getHeight() / 10) * 10;
        food = new Point(x, y);
    }

    private void checkCollision() {
        Point head = snake.getFirst();

        // Check if the snake collides with the walls
        if (head.x < 0 || head.x >= getWidth() || head.y < 0 || head.y >= getHeight()) {
            running = false;
            timer.stop();
        }

        // Check if the snake collides with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                running = false;
                timer.stop();
                break;
            }
        }
    }
}
