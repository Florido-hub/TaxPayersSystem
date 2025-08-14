package service;

import entities.Company;
import entities.TaxPayer;

public class CompanyService implements TaxService{
    @Override
    public double tax(TaxPayer taxPayer) {
        Company company = (Company) taxPayer;
        double anualIncome = company.getAnualIncome();
        int numberOfEmployees = company.getNumberEmployee();

        if (numberOfEmployees > 10) {
            return anualIncome * 0.14;
        } else {
            return anualIncome * 0.16;
        }
    }
}
