package application;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;
import service.CompanyService;
import service.IndividualService;
import service.PayerService;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        ArrayList<TaxPayer> list = new ArrayList<>();


        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i <= n; i++){
            System.out.print("Individual or company (i/c)? ");
            char tp = sc.next().charAt(0);

            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Anual Income: ");
            Double income = sc.nextDouble();

            if(tp == i){
                System.out.print("Health expenditures: ");
                Double healthExpenditures = sc.nextDouble();
                sc.nextLine();

                Individual individual = new Individual(name,income,healthExpenditures);

                PayerService payerService = new PayerService(new IndividualService());
                payerService.CalculateTax(individual);
            }else{
                System.out.print("Number employees: ");
                Integer employees = sc.nextInt();
                sc.nextLine();

                list.add(new Company(name,income,employees));

                PayerService payerService = new PayerService(new CompanyService());
                payerService.CalculateTax(Individua
            }
        }

    }
}
