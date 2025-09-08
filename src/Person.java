import java.util.Scanner;

public class Person {
   private String name;

   public  Person(String name){
       this.name=name;
   }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void updatePerson(Person p,String personName,String updateName){

       if (p!=null&&p.getName().equals(personName)){
           p.setName(updateName);
       }
    }


}
