package session09;

public class session09_4 {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();
       // animal.hobby(); //cannot find symbol method hobby()
        if (animal instanceof Dog ){
            Dog downcasting = (Dog) animal;
            System.out.println("sở thích"+downcasting.hobby());;
        }
    }
}
