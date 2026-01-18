package com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.controller;
import com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.model.CurrencyItem;
import com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.repository.CurrencyRepository;
import com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.service.NbpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/wallet")
public class CurrencyController {

    @Autowired
    private CurrencyRepository repository;

    @Autowired
    private NbpService nbpService;

    @PostMapping
    public CurrencyItem addCurrency(@RequestBody CurrencyItem item) {
        return repository.save(item);
    }

    @GetMapping
    public List<Map<String, Object>> getWallet() {
        List<CurrencyItem> items = repository.findAll();

        return items.stream().map(item -> {
            Double currentRate = nbpService.getExchangeRate(item.getCurrencyCode());
            Double valueInPLN = item.getAmount() * currentRate;
            Map<String, Object> map = new java.util.HashMap<>();
            map.put("id", item.getId());
            map.put("currency", item.getCurrencyCode());
            map.put("amount", item.getAmount());
            map.put("rate", currentRate);
            map.put("valuePLN", valueInPLN);

            return map;
        }).collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public CurrencyItem updateCurrency(@PathVariable Long id, @RequestBody CurrencyItem updatedItem) {
        return repository.findById(id)
                .map(item -> {
                    item.setAmount(updatedItem.getAmount());
                    item.setCurrencyCode(updatedItem.getCurrencyCode());
                    return repository.save(item);
                })
                .orElseThrow(() -> new RuntimeException("Waluta nie znaleziona"));
    }

    @DeleteMapping("/{id}")
    public void deleteCurrency(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/available-currencies")
    public List<Map<String, String>> getAvailableCurrencies() {
        return nbpService.getAvailableCurrencies();
    }
}