package com.pluralsight;

public class Quotes {
    private String faouseQuotes;

    public void listOfQoutes(){
        faouseQuotes = "";
    }

    public Quotes(String faouseQuotes) {
        this.faouseQuotes = faouseQuotes;
    }

    public String getFaouseQuotes() {
        return faouseQuotes;
    }

    public void setFaouseQuotes(String faouseQuotes) {
        this.faouseQuotes = faouseQuotes;
    }
}
