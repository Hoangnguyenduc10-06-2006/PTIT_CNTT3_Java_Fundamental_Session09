package session09;

public class Person {
    private String fullname ;
    private int age;

    public Person(String fullname, int age){
        this.fullname=fullname;
        this.age=age;
    }
    public void showInfo(){
        System.out.println("họ và tên: "+fullname);
        System.out.println("tuổi: "+age);
    }
}
