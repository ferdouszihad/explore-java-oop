package classes;

import java.time.LocalDate;
import java.util.ArrayList;


public class Employee {
    String name , designation;
    int id;
   private ArrayList<Skill> skills;
    public Employee(){
        this.skills=new ArrayList<>();
        this.display();

    }

    public Employee(int id, String name , String designation){
        this.name=name;
        this.id=id;
        this.designation=designation;
        this.skills=new ArrayList<>();
        this.display();

    }

    public Employee(int id, String name){
        this.name=name;
        this.id=id;
        this.designation= "NOT INITIATED";
        this.display();
        this.skills=new ArrayList<>();

    }

    public Employee(String name , int id){
        this.name=name;
        this.id=id;
        this.designation= "NOT INITIATED";
        this.display();
        this.skills=new ArrayList<>();

    }

    public Employee(int id){
        this.id=id;
        this.name="NOT INITIATED";
        this.designation= "NOT INITIATED";
        this.display();
        this.skills=new ArrayList<>();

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

    public void addSkill(Skill s){
        this.skills.add(s);
        System.out.println(s.skill +" Added Successfully to Employee" + this.name+"-"+this.id);
    }

//
//    public  ArrayList<Skill> getSkills() {
//        return this.skills;
//    }


    public void showSkills(){
        System.out.println("Skills of " + this.name + "-" + this.id + ":");

        if (skills.isEmpty()) {
            System.out.println("No skills added yet.");
            return;
        }

        for(Skill s : skills){
            System.out.println(s.skill);
        }
    }




}
