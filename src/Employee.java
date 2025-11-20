public class Employee {

    protected String name;
    protected int age;

    Employee(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String works(){
        return name + ", is " + age + " years old.";
    }

}
