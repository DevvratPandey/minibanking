package com.devvrat.minibanking.model;

import java.math.BigDecimal;

public class Account {
    private Long id;
    private String holderName;
    private BigDecimal balance;

    public Account(Long id, String holderName, BigDecimal balance){
        this.id = id;
        this.holderName = holderName;
        this.balance = balance;
    }

    public Long getId(){
        return this.id;
    }

    public String getHolderName(){
        return this.holderName;
    }

    public BigDecimal getBalance(){
        return this.balance;
    }
}
