package ca.jrvs.apps.trading.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AlphaVantageResponse {

    @JsonProperty("Global Quote")
    private AlphaVantageQuote globalQuote;

    public AlphaVantageQuote getGlobalQuote() {
        return globalQuote;
    }

    public void setGlobalQuote(AlphaVantageQuote globalQuote) {
        this.globalQuote = globalQuote;
    }
}