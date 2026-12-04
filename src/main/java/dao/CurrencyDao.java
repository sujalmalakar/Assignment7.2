
package dao;

import datasource.MariaDbConnection;
import entity.Currency;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public List<Currency> getAllCurrencies() throws SQLException {
        List<Currency> currencies = new ArrayList<>();
        String sql = "SELECT abbreviation, name, rate FROM currency";

        try (Connection connection = MariaDbConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                Currency currency = new Currency(
                        result.getString("abbreviation"),
                        result.getString("name"),
                        result.getDouble("rate")
                );

                currencies.add(currency);
            }
        }

        return currencies;
    }

    public double getExchangeRate(String abbreviation) throws SQLException {
        String sql = "SELECT rate FROM currency WHERE abbreviation = ?";

        try (Connection connection = MariaDbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, abbreviation);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getDouble("rate");
                }
            }
        }

        throw new SQLException("Currency not found: " + abbreviation);
    }
}

