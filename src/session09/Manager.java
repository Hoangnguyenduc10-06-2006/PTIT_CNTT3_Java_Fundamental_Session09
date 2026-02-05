package session09;

public class Manager extends Employee{
    private String department ;

    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

   public void showInfo(){
       System.out.println("tên: "+getName());
       System.out.println("lương: "+getSalary());
       System.out.println("phòng ban: "+department);
   }
}
