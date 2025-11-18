package ipo;

public class IPO {
    private final String exchange;
    private final String ticker;
    private final String name;
    private final String date;
    private final String price;
    private final int shares;
    private final String Stat;
    private final int valueOfTotalShares;

    public IPO(
            String exchange,
            String ticker,
            String name,
            String date,
            String price,
            int shares,
            String Stat,
            int valueOfTotalShares){

        this.exchange = exchange;
        this.ticker = ticker;
        this.name = name;
        this.date = date;
        this.price = price;
        this.shares = shares;
        this.Stat = Stat;
        this.valueOfTotalShares = valueOfTotalShares;

    }
    public String getExchange(){
        return this.exchange;
    }
    public String getTicker(){
        return this.ticker;
    }
    public String getName(){
        return this.name;
    }
    public String getDate(){
        return this.date;
    }
    public String getPrice(){
        return this.price;
    }
    public int getShares(){
        return this.shares;
    }
    public String getStat(){
        return this.Stat;
    }
    public int getValueOfTotalShares(){
        return this.valueOfTotalShares;
    }

}
