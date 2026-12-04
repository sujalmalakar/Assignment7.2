package application;

import controller.CurrencyController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.CurrencyView;

public class CurrencyApp extends Application {

    @Override
    public void start(Stage stage) {
        CurrencyView view = new CurrencyView();
        CurrencyController controller = new CurrencyController(view);

        Scene scene = new Scene(view, 420, 280);
        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();

        controller.loadCurrencies();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
