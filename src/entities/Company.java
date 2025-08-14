package entities;

public class Company extends TaxPayer{
    private Integer numberEmployee;

    public Company() {
    }

    public Company(String name, double anualIncome, Integer numberEmployee) {
        super(name, anualIncome);
        this.numberEmployee = numberEmployee;
    }

    public Integer getNumberEmployee() {
        return numberEmployee;
    }

    public void setNumberEmployee(Integer numberEmployee) {
        this.numberEmployee = numberEmployee;
    }
}
