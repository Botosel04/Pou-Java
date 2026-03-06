import Controller.PouController;
import Models.PouModel;
import Models.ShopModel;
import Views.FlappyBird;
import Views.MainView;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        PouModel pouModel = new PouModel();
        ShopModel shopModel = new ShopModel();
        FlappyBird flappyBird = new FlappyBird();
        PouController pouController = new PouController(mainView, pouModel, shopModel, flappyBird);
    }
}