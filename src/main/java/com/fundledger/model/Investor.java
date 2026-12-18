package com.fundledger.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "investors",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"client_id", "email"}
        )
)
public class Investor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    protected Investor() {
    }

    public Investor(String name, String email, Client client) {
        this.name = name;
        this.email = email;
        this.client = client;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Client getClient() {
        return client;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}