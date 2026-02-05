import session09.Employee9_5;
import session09.OfficeEmployee;
import session09.ProductionEmployee;


public class session09_5 {
    public static void main(String[] args) {
        Employee9_5[] listEmployee = new  Employee9_5[3];
        listEmployee[0]=new OfficeEmployee("Nguyễn văn a",10000000);
        listEmployee[1]=new ProductionEmployee("Nguyễn văn b",300,20000);
        listEmployee[2]=new ProductionEmployee("Nguyễn văn c",150,30000);

        System.out.println("danh sách nhân viên:");
        for (int i =0; i<listEmployee.length;i++){
            System.out.printf("%d. %s(%s) - Lương:%.0f ",
                    i,
                    listEmployee[i].name,
                    listEmployee[i] instanceof OfficeEmployee? "Office" :"Production",
                    listEmployee[i].calculateSalary());

            if(listEmployee[i] instanceof ProductionEmployee){
                ProductionEmployee downcasting = (ProductionEmployee) listEmployee[i] ;
                System.out.printf("(%d sản phẩm * %f)\n",downcasting.getNumOfProducts(),downcasting.getPrice() );
            }else {
                System.out.print("\n");
            }
        }
    }
}
