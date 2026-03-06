package Views;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class FlappyBird extends JPanel {
    private int birdX = 100;
    private int birdY = 250;
    private int birdVelocity = 0;
    private int gravity = 1;
    private List <Rectangle> pipes;
    private Timer timer;
    private boolean gameOver = false;
    private int score = 0;
    private int flapStrength = -10;
    private Random random = new Random();
    private List<Boolean> pipePassed;
    private double pipeVelocity = 5;
    private JButton closeButton;

    public FlappyBird(){
        setBackground(Color.CYAN);
        setFocusable(true);
        pipes = new ArrayList<>();
        pipePassed = new ArrayList<>();

        closeButton = new JButton("Close");
        add(closeButton);

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode() == KeyEvent.VK_SPACE && !gameOver){
                    birdVelocity = flapStrength;
                }else if(gameOver && e.getKeyCode() == KeyEvent.VK_R){
                    restartGame();
                }
            }
        });

        timer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
            }
        });
        timer.start();

        for(int i = 0; i < 5; i++)
            addPipe(600 + i * 200);
    }

    private void updateGame(){
        if(gameOver){
            return;
        }
        birdVelocity += gravity;
        birdY += birdVelocity;


        for(int i = 0; i < pipes.size(); i++){
            Rectangle pipe = pipes.get(i);
            pipe.x -= pipeVelocity;

            if (pipe.x + pipe.width < birdX && !pipePassed.get(i)) {
                pipePassed.set(i, true);
                if (i % 2 == 0) {
                    score++;
                    pipeVelocity += 0.1;
                }
            }
            if(pipe.x + pipe.width < 0){
                pipes.remove(i);
                pipePassed.remove(i);
                i--;
            }

        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < getWidth() - 200) {
            addPipe(getWidth());
        }

        if(birdY <= 0 || birdY >= getHeight()){
            gameOver = true;
            timer.stop();
        }
        for(Rectangle pipe : pipes){
            if(pipe.intersects(new Rectangle(birdX, birdY, 30, 30))){
                gameOver = true;
                timer.stop();
            }
        }

        repaint();
    }

    private void addPipe(int x){
        int gap = 150;
        int pipeHeight = 100 + random.nextInt(200);
        pipes.add(new Rectangle(x, 0, 50, pipeHeight));
        pipePassed.add(false);
        pipes.add(new Rectangle(x, pipeHeight + gap, 50, 600 - pipeHeight - gap));
        pipePassed.add(false);
    }

    private void restartGame(){
        birdY = 250;
        birdVelocity = 0;
        pipes.clear();
        score = 0;
        gameOver = false;
        pipeVelocity = 5;
        for(int i = 0; i < 5; i++)
            addPipe(600 + i * 200);

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);


        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, 30, 30);


        g.setColor(Color.GREEN);
        for (Rectangle pipe : pipes) {
            g.fillRect(pipe.x, pipe.y, pipe.width, pipe.height);
        }


        g.setColor(Color.ORANGE);
        g.fillRect(0, getHeight() - 20, getWidth(), 20);


        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);


        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("Game Over!", getWidth() / 2 - 100, getHeight() / 2);
            g.drawString("Press R to Restart", getWidth() / 2 - 150, getHeight() / 2 + 50);
        }
    }

    public JButton getCloseButton() {
        return closeButton;
    }

    public int getScore(){
        return score;
    }
}
