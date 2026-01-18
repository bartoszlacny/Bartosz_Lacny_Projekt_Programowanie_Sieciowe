package com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.repository;

import com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.model.CurrencyItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyRepository extends JpaRepository<CurrencyItem, Long> {
}