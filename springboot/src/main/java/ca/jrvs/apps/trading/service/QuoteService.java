package ca.jrvs.apps.trading.service;

import ca.jrvs.apps.trading.dao.MarketDataDao;
import ca.jrvs.apps.trading.model.AlphaVantageQuote;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class QuoteService {

    private static final Logger logger =
            LoggerFactory.getLogger(QuoteService.class);

    private final MarketDataDao marketDataDao;

    public QuoteService(MarketDataDao marketDataDao) {
        this.marketDataDao = marketDataDao;
    }

    public AlphaVantageQuote findIexQuoteByTicker(String ticker) {

        logger.info("Finding quote for ticker: {}", ticker);

        return marketDataDao.findById(ticker)
                .orElseThrow(() -> {
                    logger.error("Quote not found for ticker: {}", ticker);
                    return new IllegalArgumentException(
                            "Invalid ticker: " + ticker);
                });
    }
}