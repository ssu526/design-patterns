package creational.prototype;

public class SimpleExample {
    public static void main(String[] args) {
        User original = new User("Mario", 20);

        User copy1 = original.clone();
        User copy2 = original.clone();

        copy1.name = "Luigi";

        original.show(); // Mario - 20
        copy1.show();    // Luigi - 20
        copy2.show();    // Mario - 20
    }
}

class User implements Cloneable {
    String name;
    int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // clone method
    public User clone() {
        return new User(this.name, this.age);
    }

    public void show() {
        System.out.println(name + " - " + age);
    }
}