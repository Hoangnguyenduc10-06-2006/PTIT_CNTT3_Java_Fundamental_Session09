package session09;

public class ProductionEmployee extends Employee9_5{
    private int numOfProducts ;
    private double price;

    public ProductionEmployee(String name,int numOfProducts,double price){
        super(name);
        this.numOfProducts=numOfProducts;
        this.price=price;
    }

    public double calculateSalary(){
        return numOfProducts*price;
    }

    public int getNumOfProducts() {
        return numOfProducts;
    }

    public double getPrice() {
        return price;
    }
}
