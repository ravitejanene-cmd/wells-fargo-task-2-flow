package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class PortfolioHolding {

    @Id
    @GeneratedValue()
    private long holdingId;

    @Column(nullable = false)
    private double quantity;

    @ManyToOne
    private Portfolio portfolio;

    @ManyToOne
    private Security security;

    protected PortfolioHolding() {
    }

    public PortfolioHolding(double quantity,
                            Portfolio portfolio,
                            Security security) {
        this.quantity = quantity;
        this.portfolio = portfolio;
        this.security = security;
    }

    public long getHoldingId() {
        return holdingId;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    public Security getSecurity() {
        return security;
    }

    public void setSecurity(Security security) {
        this.security = security;
    }
}