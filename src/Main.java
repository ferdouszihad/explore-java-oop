import classes.Employee;
import classes.Skill;

public  class Main{
    public static void main(String[] args) {

        Employee e1=new Employee(101,"Zihad","Officer");
        Employee e2=new Employee(102,"Emu","Asst. Officer");
        Employee e3=new Employee(103,"Mohiuddin","Manager");
        Skill react=new Skill("React",4.5);

        e1.showSkills();
        e1.addSkill(react);
        e1.showSkills();



    }
}