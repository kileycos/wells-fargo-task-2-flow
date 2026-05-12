package com.wellsfargo.counselor.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDate;

@Entity
public class Portfolio {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long portfolioId;

    @OneToMany(mappedBy = "portfolio")
    private java.util.List<Security> securities;

    @ManyToOne
    @JoinColumn(name = "clientId", referencedColumnName = "clientId", nullable = false)
    private Client client;

    @Column(nullable = false)
    private LocalDate dateCreated;

    protected Portfolio() {

    }

    public Portfolio(Client client, LocalDate dateCreated) {
        this.client = client;
        this.dateCreated = dateCreated;
    }

    public Long getPortfolioId() {
        return portfolioId;
    }

    public Long getClientId() {
        return client.getClientId();
    }

    public void setClientId(Client client) {
        this.client = client;
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDate dateCreated) {
        this.dateCreated = dateCreated;
    }

}