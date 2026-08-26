package ca.jrvs.apps.trading.dao;

import ca.jrvs.apps.trading.model.AlphaVantageQuote;

import java.util.List;
import java.util.Optional;

public class MarketDataDao {

    /**
     * Get an AlphaVantageQuote
     *
     * @param ticker stock ticker
     * @return an AlphaVantageQuote if found
     * @throws IllegalArgumentException if ticker is invalid
     */
    public Optional<AlphaVantageQuote> findById(String ticker) {
        return Optional.empty();
    }

    /**
     * Get quotes from Alpha Vantage
     *
     * @param tickers list of tickers
     * @return a list of AlphaVantageQuote objects
     */
    public List<AlphaVantageQuote> findAllById(Iterable<String> tickers) {
        return null;
    }

    /**
     * Execute a GET request and return the response body.
     *
     * @param url resource URL
     * @return response body
     */
    private Optional<String> executeHttpGet(String url) {
        return Optional.empty();
    }
}