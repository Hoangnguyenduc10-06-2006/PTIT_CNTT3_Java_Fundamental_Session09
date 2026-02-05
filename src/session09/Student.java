package session09;

public class Student extends Person{
    private String studentid;
    private double avg;

    public Student(String fullname, int age, String studentid, double avg) {
        super(fullname, age);
        this.studentid = studentid;
        this.avg = avg;
    }
    public void dispaly(){
        System.out.println("mã sinh viên: "+studentid);
        super.showInfo();
        System.out.println("điểm trung bình: "+avg);

    }


}
