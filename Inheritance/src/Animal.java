public class Animal {
    void sound(){
        System.out.println("Animal make sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("cat meows");
    }
}
class Cow extends Animal{
    void sound(){
        System.out.println("cow mows");
    }
}
class Main{
public static void main(String[]args){
    Animal= new Animal();
    Animal a;
    a= new Dog();
    a. sound();
    a= new Cat();
    a.sound();
    a= new Cow();
    a.sound();

}
}
