package Models;


import java.util.HashMap;
import java.util.Map;

public class ShopModel {
    private Map<String, Integer> itemPrices;

    public ShopModel() {
        itemPrices = new HashMap<>();

        itemPrices.put("food", 10);
        itemPrices.put("soap", 5);
    }

    public int getItemPrice(String item) {
        return itemPrices.getOrDefault(item, -1);
    }

    public boolean buyItem(String item, int playerGold){
        int itemPrice = getItemPrice(item);
        if(playerGold < itemPrice){
            return false;
        }
        return true;

    }
}
