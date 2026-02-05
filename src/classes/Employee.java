package classes;

import java.time.LocalDate;


public class Employee {
    String name , designation;
    int id;

    public Employee(){

        this.display();

    }

    public Employee(int id, String name , String designation){
        this.name=name;
        this.id=id;
        this.designation=designation;
        this.display();

    }

    public Employee(int id, String name){
        this.name=name;
        this.id=id;
        this.designation= "NOT INITIATED";
        this.display();

    }

    public Employee(String name , int id){
        this.name=name;
        this.id=id;
        this.designation= "NOT INITIATED";
        this.display();

    }

    public Employee(int id){
        this.id=id;
        this.name="NOT INITIATED";
        this.designation= "NOT INITIATED";
        this.display();

    }

    public void display(){
        System.out.println("New Employee Created~~~~~~~~~~~~~");
        System.out.println("ID\t\t\t " +this.id );
        System.out.println("Name\t\t " +this.name );
        System.out.println("Position\t " +this.designation );
        System.out.println("Created at "+ LocalDate.now());
        System.out.println("--------------------------------");

    }

    public void assignTask(Employee e){
        System.out.println("Mr. "+this.name+"-"+this.id);
        System.out.println("Assigning Task to "+e.name+"-"+e.id);
    }

    public void assignTask(Employee e , String task){
        System.out.println("Mr. "+this.name+"-"+this.id);
        System.out.println("Assigning Task to "+e.name+"-"+e.id);
        System.out.println("Task = "+task);
    }
}
