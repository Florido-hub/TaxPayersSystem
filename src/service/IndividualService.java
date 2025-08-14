package service;

import entities.Individual;
import entities.TaxPayer;

public class IndividualService implements TaxService{
    @Override
    public double tax(TaxPayer taxPayer) {
        Individual individual = (Individual) taxPayer;
        double anualIncome = individual.getAnualIncome();
        double healthExpenditures = individual.getHealthExpenditures();


        if(anualIncome <= 20000.00){
            return (anualIncome * 0.15) - (healthExpenditures * 0.5);
        }else{
            return (anualIncome * 0.25) - (healthExpenditures * 0.5);
        }
    }
}
