 abstract class Animal {
}
class Baby extends Animal {
    public double age;
}
class Cat extends Animal {
    public void sleep(int time) {
        System.out.println("Sleeping");
    }
}
  class Main {
     public void speak(Animal target) {
         if (target instanceof Baby) {
             System.out.println("WAAHHH");
         } else if (target instanceof Cat) {
             System.out.println("Meow");
         } else {
             System.out.println("Grrrrr");
         }
//write your code here
     }

     public static void main(String[] args) {
         Main main = new Main();

         Baby baby = new Baby();//Animal baby=new Baby()
         Cat cat = new Cat();//Animal Cat=new Cat;
         //Animal otherAnimal = new Animal();we can create abstract class object

         main.speak(baby); // Output: WAAHHH
         main.speak(cat); // Output: Meow
     }
 }

