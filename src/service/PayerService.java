package service;

import entities.TaxPayer;

public class PayerService {
    private TaxService taxService;

    public PayerService() {
    }

    public PayerService(TaxService taxService) {
        this.taxService = taxService;
    }

    public double CalculateTax(TaxPayer taxPayer){
        return taxService.tax(taxPayer);
    }
}
