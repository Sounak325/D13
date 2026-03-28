import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AnimationSquare extends JFrame implements Runnable {
    private JLabel imageLabel, messageLabel;
    private JButton startBtn, stopBtn;
    private int x = 50, y = 50; // Initial position
    private String[] messages = {"Welcome", "Enjoy", "Thanks", "Visit Again"};
    private int msgIndex = 0;
    private boolean running = false;
    private Thread animationThread;

    public AnimationSquare() {
        setTitle("Square Animation");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Absolute layout to move components freely
        getContentPane().setBackground(Color.YELLOW);

        // 1. Image Label (Make sure you have an image file or use an icon)
        imageLabel = new JLabel(new ImageIcon("doll.png"));
        imageLabel.setBounds(x, y, 100, 100);

        // 2. Message Label
        messageLabel = new JLabel(messages[0], SwingConstants.CENTER);
        messageLabel.setFont(new Font("Serif", Font.BOLD, 24));
        messageLabel.setBounds(200, 200, 200, 50);

        // 3. Buttons
        startBtn = new JButton("Start Animation");
        startBtn.setBounds(100, 350, 150, 40);

        stopBtn = new JButton("Stop Animation");
        stopBtn.setBounds(350, 350, 150, 40);

        // Event Listeners
        startBtn.addActionListener(e -> startAnimation());
        stopBtn.addActionListener(e -> running = false);

        add(imageLabel);
        add(messageLabel);
        add(startBtn);
        add(stopBtn);

        setVisible(true);
    }

    private void startAnimation() {
        if (!running) {
            running = true;
            animationThread = new Thread(this);
            animationThread.start();
        }
    }

    @Override
    public void run() {
        int step = 5;
        while (running) {
            // Square Logic:
            if (x < 450 && y == 50) x += step;       // Move Right
            else if (x >= 450 && y < 300) y += step; // Move Down
            else if (x > 50 && y >= 300) x -= step;  // Move Left
            else if (x <= 50 && y > 50) y -= step;   // Move Up

            // Update UI components
            imageLabel.setLocation(x, y);

            // Cycle through messages
            msgIndex = (msgIndex + 1) % messages.length;
            messageLabel.setText(messages[msgIndex]);

            try {
                Thread.sleep(10); // 10ms gap as requested
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new AnimationSquare();
    }
}