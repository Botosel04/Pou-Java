package Views;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {
    private PouView pouView;
    private JButton playButton;
    private JProgressBar hungerBar;
    private JProgressBar cleanBar;
    private JProgressBar happyBar;
    private JLabel moneyLabel;
    private JLabel iconLabel;
    private JButton shopButton;
    private JButton foodButton;
    private JButton soapButton;

    public MainView() {
        // Set up the main window
        setTitle("Pou Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);

        // Initialize Pou view
        pouView = new PouView();


        // Initialize buttons
        playButton = new JButton("Play");
        shopButton = new JButton("Shop");
        foodButton = new JButton("Food: 0");
        soapButton = new JButton("Soap: 0");

        hungerBar = new JProgressBar();
        hungerBar.setStringPainted(true);
        hungerBar.setString("Hunger");
        cleanBar = new JProgressBar();
        cleanBar.setStringPainted(true);
        cleanBar.setString("Cleanness");
        happyBar = new JProgressBar();
        happyBar.setStringPainted(true);
        happyBar.setString("Happiness");


        JPanel moneyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        moneyLabel = new JLabel("100"); // Default money value
        moneyLabel.setFont(new Font("Arial", Font.BOLD, 18));
        iconLabel = new JLabel();
        moneyPanel.setBackground(new Color(173, 216, 230));
        moneyPanel.add(moneyLabel);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));
        buttonPanel.add(playButton);
        buttonPanel.add(shopButton);


        JPanel inventoryPanel = new JPanel();
        inventoryPanel.setLayout(new GridLayout(2, 1));
        inventoryPanel.add(foodButton);
        inventoryPanel.add(soapButton);
        inventoryPanel.setBackground(new Color(173, 216, 230));



        JPanel barPanel = new JPanel(new GridLayout(1, 3));
        barPanel.add(hungerBar);
        barPanel.add(happyBar);
        barPanel.add(cleanBar);


        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(barPanel, BorderLayout.NORTH); // Bars at the top
        topPanel.add(moneyPanel, BorderLayout.SOUTH);




        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.PAGE_START);
        add(inventoryPanel, BorderLayout.LINE_END);
        add(pouView, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.PAGE_END);

        pack();
        setVisible(true);
    }

    // Getters for buttons to allow the controller to add action listeners
    public JButton getFeedButton() {
        return foodButton;
    }

    public JButton getPlayButton() {
        return playButton;
    }

    public JButton getCleanButton() {
        return soapButton;
    }

    public PouView getPouView() {
        return pouView;
    }

    public void setHungerBar(int hunger){
        hungerBar.setValue(hunger);
    }
    public void setCleanBar(int clean){
        cleanBar.setValue(clean);
    }
    public void setHappyBar(int happy){
        happyBar.setValue(happy);
    }
    public void updateMoney(int newAmount) {
        moneyLabel.setText(String.valueOf(newAmount));
    }
    public JButton getShopButton() {
        return shopButton;
    }
    public void SetFoodButtonText(int quantity){
        foodButton.setText("Food: " + quantity);
    }
    public void SetSoapButtonText(int quantity){
        soapButton.setText("Soap: " + quantity);
    }
}
