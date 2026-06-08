package com.wellsfargo.counselor.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Security {

    @Id
    @GeneratedValue()
    private long securityId;

    @Column(nullable = false)
    private String ticker;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    private SecurityCategory category;

    protected Security() {
    }

    public Security(String ticker, String name, SecurityCategory category) {
        this.ticker = ticker;
        this.name = name;
        this.category = category;
    }

    public long getSecurityId() {
        return securityId;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SecurityCategory getCategory() {
        return category;
    }

    public void setCategory(SecurityCategory category) {
        this.category = category;
    }
}