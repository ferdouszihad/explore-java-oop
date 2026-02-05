package classes;

public class Skill {
  public  String skill;
    double rating;
    int experience;


    public Skill(String skill,double rating , int experience){
        this.skill=skill;
        this.rating=rating;
        this.experience=experience;
    }
    public Skill(String skill,double rating){
        this.skill=skill;
        this.rating=rating;

    }
    public Skill(String skill){
        this.skill=skill;
    }

}
