package com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.model;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class CurrencyItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    private String currencyCode;
    private Double amount;

    public CurrencyItem(String currencyCode, Double amount) {
        this.currencyCode = currencyCode;
        this.amount = amount;
    }
}