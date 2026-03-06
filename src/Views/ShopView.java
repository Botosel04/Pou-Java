package Views;
import javax.swing.*;
import java.awt.*;

public class ShopView extends JFrame {
    private JButton buyFoodButton;
    private JButton buySoapButton;
    private JLabel goldLabel;
    private JLabel foodPriceLabel;
    private JLabel soapPriceLabel;

    public ShopView() {
        setTitle("Shop");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(300, 200);


        setLayout(new BorderLayout());


        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        goldLabel = new JLabel("Gold: 100");
        goldLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(goldLabel);


        JPanel itemPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        foodPriceLabel = new JLabel("Food: 10 gold");
        soapPriceLabel = new JLabel("Soap: 5 gold");
        buyFoodButton = new JButton("Buy Food");
        buySoapButton = new JButton("Buy Soap");

        itemPanel.add(foodPriceLabel);
        itemPanel.add(buyFoodButton);
        itemPanel.add(soapPriceLabel);
        itemPanel.add(buySoapButton);


        add(topPanel, BorderLayout.NORTH);
        add(itemPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public JButton getBuyFoodButton() {
        return buyFoodButton;
    }

    public JButton getBuySoapButton() {
        return buySoapButton;
    }

    public void updateGold(int gold) {
        goldLabel.setText("Gold: " + gold);
    }

}
