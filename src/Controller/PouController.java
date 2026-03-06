package Controller;

import Models.ShopModel;
import Views.FlappyBird;
import Views.MainView;
import Models.PouModel;
import Views.ShopView;

import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import javax.swing.*;
import java.util.TimerTask;


public class PouController {
    private MainView mainView;
    private PouModel pouModel;
    private ShopModel shopModel;
    private FlappyBird flappyBird;

    public PouController(MainView mainView, PouModel pouModel, ShopModel shopModel, FlappyBird flappyBird) {
        this.mainView = mainView;
        this.pouModel = pouModel;
        this.shopModel = shopModel;
        this.flappyBird = flappyBird;

        mainView.SetFoodButtonText(pouModel.getFoodCount());
        mainView.SetSoapButtonText(pouModel.getSoapCount());
        mainView.updateMoney(pouModel.getGold());

        mainView.getCleanButton().addActionListener(e -> cleanPou());
        mainView.getFeedButton().addActionListener(e -> feedPou());
        mainView.getShopButton().addActionListener(e -> openShop());
        Timer statsDecayTimer = new Timer();
        final TimerTask[] statsDecayTask = {new TimerTask() {

            @Override
            public void run() {
                updateStats();
            }
        }};
        statsDecayTimer.schedule(statsDecayTask[0], 0, 10000);

        mainView.getPlayButton().addActionListener(e -> {
            JFrame gameFrame = new JFrame("Flappy Bird");
            gameFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            gameFrame.setSize(800, 600);
            gameFrame.add(this.flappyBird);
            gameFrame.setVisible(true);
            statsDecayTask[0].cancel();
            flappyBird.getCloseButton().addActionListener(event -> {
                pouModel.addGold(this.flappyBird.getScore() * 2);
                mainView.updateMoney(pouModel.getGold());
                playPou(this.flappyBird.getScore() * 2);
                gameFrame.dispose();
                statsDecayTask[0] = new TimerTask() {

                    @Override
                    public void run() {
                        updateStats();
                    }
                };
                statsDecayTimer.schedule(statsDecayTask[0], 0, 120000);
            });
        });

        mainView.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveStatsOnExit();
            }
        });



    }
    private void saveStatsOnExit() {
        System.out.println("Saving stats before exiting...");
        DbConnection dbHelper = new DbConnection();
        dbHelper.saveStats(pouModel.getGold(), pouModel.getSoapCount(), pouModel.getFoodCount(), pouModel.getHunger(), pouModel.getCleanliness(), pouModel.getHappiness());
    }

    private void updateStats(){
        pouModel.decreaseStatsOverTime();
        updateViews();
    }
    private void openShop(){
        ShopView shopView = new ShopView();
        shopView.updateGold(pouModel.getGold());
        shopView.getBuyFoodButton().addActionListener(e -> {
            int price = shopModel.getItemPrice("food");
            if(shopModel.buyItem("food", pouModel.getGold())){
                pouModel.buyItem("food", price);
                shopView.updateGold(pouModel.getGold());
                mainView.updateMoney(pouModel.getGold());
                mainView.SetFoodButtonText(pouModel.getFoodCount());
            }else {
                JOptionPane.showMessageDialog(shopView, "Not enough gold ");
            }
        });

        shopView.getBuySoapButton().addActionListener(e -> {
            int price = shopModel.getItemPrice("soap");
            if(shopModel.buyItem("soap", pouModel.getGold())){
                pouModel.buyItem("soap", price);
                shopView.updateGold(pouModel.getGold());
                mainView.updateMoney(pouModel.getGold());
                mainView.SetSoapButtonText(pouModel.getSoapCount());
            }else {
                JOptionPane.showMessageDialog(shopView, "Not enough gold");
            }
        });
    }

    private void updateViews(){
        this.mainView.setHungerBar(this.pouModel.GetHunger());
        this.mainView.setCleanBar(this.pouModel.GetCleanliness());
        this.mainView.setHappyBar(this.pouModel.GetHappiness());

        if(!pouModel.isHungry() && !pouModel.isUnhappy() && !pouModel.isDirty()){
            mainView.getPouView().setIsSmiling(true);
        }
        else{
            mainView.getPouView().setIsSmiling(false);
        }

        int clean = pouModel.GetCleanliness();
        if(clean > 80)
            mainView.getPouView().setBodyColor(new Color(207, 143, 130));
        else if(clean > 50)
            mainView.getPouView().setBodyColor(new Color(137, 97, 89));
        else if(clean > 20)
            mainView.getPouView().setBodyColor(new Color(97, 70, 64));
        else
            mainView.getPouView().setBodyColor(new Color(70, 51, 47));
    }



    public void feedPou(){
        if(pouModel.getFoodCount() > 0)
        {
            pouModel.feed();
            pouModel.setFoodCount(pouModel.getFoodCount() - 1);
            mainView.SetFoodButtonText(pouModel.getFoodCount());
        }
        updateViews();
    }
    public void cleanPou(){
        if(pouModel.getSoapCount() > 0)
        {
            pouModel.clean();
            pouModel.setSoapCount(pouModel.getSoapCount() - 1);
            mainView.SetSoapButtonText(pouModel.getSoapCount());
        }
        updateViews();
    }
    public void playPou(int count){
        this.pouModel.play(count);
        updateViews();
    }

}
