public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog("Bruno");
        Cat cat = new Cat("Kitty");
        Cow cow = new Cow("Molly");

        // Dog
        System.out.println("[Dog]");
        dog.display();
        dog.sound();
        System.out.println();

        // Cat
        System.out.println("[Cat]");
        cat.display();
        cat.sound();
        System.out.println();

        // Cow
        System.out.println("[Cow]");
        cow.display();
        cow.sound();
    }
}
