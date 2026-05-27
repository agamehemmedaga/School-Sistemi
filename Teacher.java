public class Teacher extends Person{
    String subject;

    public Teacher(String name , int age , String subject){
        super(name , age);
        this.subject = subject;
    }

    @Override
    public String getDetails() {
        return name + ": Tələbələr dərslərə yaxşı cavab verir!";


    }
}
