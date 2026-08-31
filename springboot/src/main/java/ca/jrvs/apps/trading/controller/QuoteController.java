package ca.jrvs.apps.trading.controller;

import ca.jrvs.apps.trading.model.AlphaVantageQuote;
import ca.jrvs.apps.trading.service.QuoteService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
@RequestMapping("/quote")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping("/iex/ticker/{ticker}")
    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    public AlphaVantageQuote getQuote(@PathVariable String ticker) {
        return quoteService.findIexQuoteByTicker(ticker);
    }
}