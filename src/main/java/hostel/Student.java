package hostel;

public class Student extends Person {
    int roomNo;

    @Override
    public void display() {
        System.out.println("Student: " + name + " Room: " + roomNo);
    }
}
