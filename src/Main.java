import classes.Employee;

public  class Main{
    public static void main(String[] args) {

        Employee e1=new Employee(101,"Zihad","Officer");
        Employee e2=new Employee(102,"Emu","Asst. Officer");
        Employee e3=new Employee(103,"Mohiuddin","Manager");
        e1.assignTask(e2);
        e3.assignTask(e1,"Set up TOAD + Start working in staarts");

    }
}