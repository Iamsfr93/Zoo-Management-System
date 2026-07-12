public class Animal{

  // requiretd feilds are per assignment
  private String name;
  private String color;
  private int age;
  private String favFood;

// now contructor is being created

public Animal(String name, String color, int age, String favFood){
this.name = name;
this.color = color;
this.age = age;
this. favFood = favFood;

}
 //using getname();

 public String getName() {
 return this.name;

 }

 public String getColor() {
 return this.color;

 }

 public int getAge() {
 return this.age;

 }

 public String getFavFood() {
 return this.favFood;

 }

 //print method 

 public void printDetails(){
System.out.printf(" name: %s color %s %nAge   %d%n Favfood %s%n",
        this.name, this.color, this.age, this.favFood); 
      
      }


// using SetName()

public void setName(String name){
this.name = name;

}
public void setColor(String color){
this.color = color;

}

public void set(int age){
this.age = age;

}
public void setFavFood(String favfood){
this.favFood = favfood;

}

}// class