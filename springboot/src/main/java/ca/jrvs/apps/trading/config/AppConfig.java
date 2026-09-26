package ca.jrvs.apps.trading.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    private static final Logger logger =
            LoggerFactory.getLogger(AppConfig.class);

    @Value("${alphavantage.api.url}")
    private String apiUrl;

    @Value("${alphavantage.api.key}")
    private String apiKey;

    @Bean
    public MarketDataConfig marketDataConfig() {
        MarketDataConfig config = new MarketDataConfig();
        config.setHost(apiUrl);
        config.setToken(apiKey);

        logger.info("MarketDataConfig bean created");

        return config;
    }
}