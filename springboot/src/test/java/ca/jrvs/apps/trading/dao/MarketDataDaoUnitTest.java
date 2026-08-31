package ca.jrvs.apps.trading.dao;

import ca.jrvs.apps.trading.model.AlphaVantageQuote;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.impl.client.CloseableHttpClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MarketDataDaoUnitTest {

    @Mock
    private CloseableHttpClient httpClient;

    @Mock
    private CloseableHttpResponse response;

    @Mock
    private HttpEntity entity;

    private MarketDataDao marketDataDao;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        marketDataDao = new MarketDataDao(
                new ObjectMapper(),
                httpClient
        );

        ReflectionTestUtils.setField(
                marketDataDao,
                "apiUrl",
                "https://www.alphavantage.co/query"
        );

        ReflectionTestUtils.setField(
                marketDataDao,
                "apiKey",
                "test-key"
        );
    }

    @Test
    void findById_shouldReturnQuote() throws Exception {

        String json = """
                {
                  "Global Quote": {
                    "01. symbol": "IBM",
                    "02. open": "100.00",
                    "03. high": "105.00",
                    "04. low": "99.00",
                    "05. price": "103.00",
                    "06. volume": "100000",
                    "07. latest trading day": "2026-08-31",
                    "08. previous close": "101.00",
                    "09. change": "2.00",
                    "10. change percent": "1.98%"
                  }
                }
                """;

        when(httpClient.execute(any())).thenReturn(response);
        when(response.getStatusLine()).thenReturn(
                new org.apache.http.message.BasicStatusLine(
                        org.apache.http.HttpVersion.HTTP_1_1,
                        200,
                        "OK"
                )
        );
        when(response.getEntity()).thenReturn(entity);

        when(entity.getContent()).thenReturn(
                new java.io.ByteArrayInputStream(json.getBytes())
        );

        Optional<AlphaVantageQuote> result =
                marketDataDao.findById("IBM");

        assertTrue(result.isPresent());
        assertEquals("IBM", result.get().getSymbol());
        assertEquals(103.00, result.get().getLatestPrice());
    }
}