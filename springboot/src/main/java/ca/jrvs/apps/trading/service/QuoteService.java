package ca.jrvs.apps.trading.service;

import ca.jrvs.apps.trading.dao.MarketDataDao;
import ca.jrvs.apps.trading.model.AlphaVantageQuote;
import org.springframework.stereotype.Service;

@Service
public class QuoteService {

    private final MarketDataDao marketDataDao;

    public QuoteService(MarketDataDao marketDataDao) {
        this.marketDataDao = marketDataDao;
    }

    public AlphaVantageQuote findIexQuoteByTicker(String ticker) {
        return marketDataDao.findById(ticker)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid ticker: " + ticker));
    }
}