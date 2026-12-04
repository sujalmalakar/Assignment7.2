package view;

import entity.Currency;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class CurrencyView extends GridPane {

    private final TextField amountField = new TextField();
    private final ComboBox<Currency> fromBox = new ComboBox<>();
    private final ComboBox<Currency> toBox = new ComboBox<>();
    private final Button convertButton = new Button("Convert");
    private final Label resultLabel = new Label();
    private final Label messageLabel = new Label();

    public CurrencyView() {
        setPadding(new Insets(20));
        setHgap(10);
        setVgap(12);

        add(new Label("Amount:"), 0, 0);
        add(amountField, 1, 0);
        add(new Label("From currency:"), 0, 1);
        add(fromBox, 1, 1);
        add(new Label("To currency:"), 0, 2);
        add(toBox, 1, 2);
        add(convertButton, 1, 3);
        add(resultLabel, 1, 4);
        add(messageLabel, 0, 5, 2, 1);

        fromBox.setPrefWidth(220);
        toBox.setPrefWidth(220);
    }

    public TextField getAmountField() {
        return amountField;
    }

    public ComboBox<Currency> getFromBox() {
        return fromBox;
    }

    public ComboBox<Currency> getToBox() {
        return toBox;
    }

    public Button getConvertButton() {
        return convertButton;
    }

    public void setResult(String text) {
        resultLabel.setText(text);
    }

    public void setMessage(String text) {
        messageLabel.setText(text);
    }

    public void setCurrencies(java.util.List<Currency> currencies) {
        fromBox.getItems().setAll(currencies);
        toBox.getItems().setAll(currencies);

        if (!currencies.isEmpty()) {
            fromBox.getSelectionModel().selectFirst();
            toBox.getSelectionModel().select(1 < currencies.size() ? 1 : 0);
        }
    }
}
