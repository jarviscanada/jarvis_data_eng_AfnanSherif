package ca.jrvs.apps.trading.dao;

import ca.jrvs.apps.trading.model.AlphaVantageQuote;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class MarketDataDaoIntTest {

    @Autowired
    private MarketDataDao marketDataDao;

    @Test
    void findById_shouldReturnQuote() {
        Optional<AlphaVantageQuote> result =
                marketDataDao.findById("IBM");

        assertTrue(result.isPresent());
        assertEquals("IBM", result.get().getSymbol());
    }
}