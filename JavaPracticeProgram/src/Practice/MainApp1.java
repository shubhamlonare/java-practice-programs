package Practice;

class Address{
    String City;
    String State;

    Address(String city, String state ){
        this.City = city;
        this.State = state;
    }

    void displayAddress(){
        System.out.println("Address " + City + " " + State);
    }
}

class Student{

    String Name;
    int Rollno;

    Address addr = new Address("Pune", "Maharashtra");

    Student(String name, int rollno){
        Name = name;
        Rollno = rollno;
    }

    void displayStudentDetail(){
        System.out.println(Name + Rollno);
        addr.displayAddress();
    }

}

public class MainApp1 {

    public static void main(String[] args) {
        Student stud = new Student("shubham", 21);
        stud.displayStudentDetail();
    }

}
