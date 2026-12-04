package controller;

import dao.CurrencyDao;
import entity.Currency;
import javafx.scene.control.Alert;
import view.CurrencyView;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {

    private final CurrencyView view;
    private final CurrencyDao currencyDao;

    public CurrencyController(CurrencyView view) {
        this.view = view;
        this.currencyDao = new CurrencyDao();

        view.getConvertButton().setOnAction(event -> convert());
    }

    public void loadCurrencies() {
        try {
            List<Currency> currencies = currencyDao.getAllCurrencies();
            view.setCurrencies(currencies);
            view.setMessage("");
        } catch (SQLException e) {
            view.setMessage("Database connection failed. Check MariaDB and your login details.");
            view.getConvertButton().setDisable(true);
        }
    }

    private void convert() {
        try {
            String amountText = view.getAmountField().getText().trim();
            double amount = Double.parseDouble(amountText);

            if (amount < 0) {
                view.setMessage("Enter an amount that is zero or greater.");
                return;
            }

            Currency from = view.getFromBox().getValue();
            Currency to = view.getToBox().getValue();

            if (from == null || to == null) {
                view.setMessage("Select both currencies.");
                return;
            }

            double fromRate = currencyDao.getExchangeRate(from.getAbbreviation());
            double toRate = currencyDao.getExchangeRate(to.getAbbreviation());

            double result = amount * fromRate / toRate;

            view.setResult(String.format("%.2f %s", result, to.getAbbreviation()));
            view.setMessage("");

        } catch (NumberFormatException e) {
            view.setMessage("Please enter a valid amount.");
        } catch (SQLException e) {
            view.setMessage("Could not get exchange rates from the database.");
        }
    }
}
