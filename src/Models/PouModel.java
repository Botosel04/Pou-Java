package Models;

import Controller.DbConnection;

import java.util.Objects;

public class PouModel {
    private int hunger;
    private int happiness;
    private int cleanliness;
    private int gold;
    private int foodCount;
    private int soapCount;
    private DbConnection dbHelper;


    private final int MAX_STAT = 100;
    private final int MIN_STAT = 0;

    public PouModel(){
        dbHelper = new DbConnection();
        int[] stats = dbHelper.loadStats();
        this.hunger = stats[3];
        this.happiness = stats[5];
        this.cleanliness = stats[4];
        this.gold = stats[0];
        this.foodCount = stats[2];
        this.soapCount = stats[1];
    }

    public int GetHunger(){
        return this.hunger;
    }
    public int GetHappiness(){
        return this.happiness;
    }
    public int GetCleanliness(){
        return this.cleanliness;
    }

    public void feed(){
        hunger = Math.min(MAX_STAT, hunger + 20);
    }
    public void play(int count){
        happiness = Math.min(MAX_STAT, happiness + count);
    }
    public void clean(){
        cleanliness = Math.max(MIN_STAT, cleanliness + 25);
    }

    public void decreaseStatsOverTime(){
        hunger = Math.min(MAX_STAT, hunger - 5);
        happiness = Math.max(MIN_STAT, happiness - 5);
        cleanliness = Math.min(MAX_STAT, cleanliness - 3);

    }

    public boolean isHungry(){
        return hunger <= 20;
    }
    public boolean isUnhappy(){
        return happiness <= 20;
    }
    public boolean isDirty(){
        return cleanliness <= 20;
    }

    public int getGold() {
        return gold;
    }

    public int getFoodCount() {
        return foodCount;
    }

    public int getSoapCount() {
        return soapCount;
    }

    public void buyItem(String item, int price){
        gold -= price;
        if(Objects.equals(item, "food")){
            foodCount++;
        }
        else if(Objects.equals(item, "soap")){
            soapCount++;
        }

    }

    public void setFoodCount(int foodCount){
        this.foodCount = foodCount;
    }

    public void setSoapCount(int soapCount){
        this.soapCount = soapCount;
    }

    public void addGold(int gold){
        this.gold += gold;
    }

    public int getHunger(){
        return hunger;
    }
    public int getHappiness(){
        return happiness;
    }
    public int getCleanliness(){
        return cleanliness;
    }
}
