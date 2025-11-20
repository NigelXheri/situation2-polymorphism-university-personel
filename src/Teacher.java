public class Teacher extends Employee{

    Teacher(String name, int age){
        super(name, age);
    }

    @Override
    public String works(){
        return "Teacher " + name + " Holds lectures and grades assignments";
    }

}
