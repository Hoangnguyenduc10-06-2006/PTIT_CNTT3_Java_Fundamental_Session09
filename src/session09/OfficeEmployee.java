package session09;

public class OfficeEmployee  extends Employee9_5{
    private double baseSalary;
    public OfficeEmployee(String name,double baseSalary){
        super(name);
        this.baseSalary=baseSalary;
    }

    public double calculateSalary(){
        return baseSalary;
    }
}
