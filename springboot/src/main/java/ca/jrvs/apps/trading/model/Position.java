package ca.jrvs.apps.trading.model;

public class Position {

    private int accountId;
    private String ticker;
    private int position;

    public Position() {
    }

    public Position(int accountId, String ticker, int position) {
        this.accountId = accountId;
        this.ticker = ticker;
        this.position = position;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}