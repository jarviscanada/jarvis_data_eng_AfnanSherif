package ca.jrvs.apps.trading.dao;

import ca.jrvs.apps.trading.model.AlphaVantageQuote;

import ca.jrvs.apps.trading.model.AlphaVantageResponse;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataRetrievalFailureException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

@Repository
public class MarketDataDao {

    @Value("${alphavantage.api.url}")
    private String apiUrl;

    @Value("${alphavantage.api.key}")
    private String apiKey;

    private final ObjectMapper objectMapper;

    private final CloseableHttpClient httpClient;

    public MarketDataDao(ObjectMapper objectMapper, CloseableHttpClient httpClient) {
        this.objectMapper = objectMapper;
        this.httpClient = httpClient;
    }
    public Optional<AlphaVantageQuote> findById(String ticker) {

        String url = apiUrl
                + "?function=GLOBAL_QUOTE"
                + "&symbol=" + ticker
                + "&apikey=" + apiKey;

        Optional<String> response = executeHttpGet(url);

        if (response.isEmpty()) {
            return Optional.empty();
        }

        try {
            AlphaVantageResponse apiResponse =
                    objectMapper.readValue(response.get(), AlphaVantageResponse.class);

            return Optional.of(apiResponse.getGlobalQuote());

        } catch (Exception e) {
            throw new DataRetrievalFailureException(
                    "Failed to parse Alpha Vantage response", e);
        }
    }

    public List<AlphaVantageQuote> findAllById(Iterable<String> tickers) {

        List<AlphaVantageQuote> quotes = new ArrayList<>();

        for (String ticker : tickers) {
            Optional<AlphaVantageQuote> quote = findById(ticker);

            quote.ifPresent(quotes::add);
        }

        return quotes;
    }

    private Optional<String> executeHttpGet(String url) {

        HttpGet request = new HttpGet(url);

        try (CloseableHttpResponse response = httpClient.execute(request)) {

            int statusCode = response.getStatusLine().getStatusCode();

            if (statusCode == 404) {
                return Optional.empty();
            }

            if (statusCode != 200) {
                throw new DataRetrievalFailureException(
                        "HTTP request failed with status code: " + statusCode);
            }

            HttpEntity entity = response.getEntity();

            if (entity == null) {
                return Optional.empty();
            }

            return Optional.of(EntityUtils.toString(entity));

        } catch (DataRetrievalFailureException e) {
            throw e;
        } catch (Exception e) {
            throw new DataRetrievalFailureException(
                    "Failed to execute HTTP GET", e);
        }
    }
}