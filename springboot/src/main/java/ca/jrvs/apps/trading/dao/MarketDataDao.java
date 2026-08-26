package ca.jrvs.apps.trading.dao;

import ca.jrvs.apps.trading.model.AlphaVantageQuote;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class MarketDataDao {

    @Value("${alphavantage.api.url}")
    private String apiUrl;

    @Value("${alphavantage.api.key}")
    private String apiKey;

    public AlphaVantageQuote findQuoteByTicker(String ticker) {
        return null;
    }
}