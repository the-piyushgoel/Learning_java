class Animal {
    void eat() {
        System.out.println("This Animal eats food");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("The Dog barks");
    }
}

public class inh{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}