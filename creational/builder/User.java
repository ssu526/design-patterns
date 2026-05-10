package creational.builder;

public class User {
    private final String name;
    private final int age;
    private final String email;
    private final String phone;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
    }

    public static class Builder {

        // Required
        private final String name;
        private final int age;

        // Optional
        private String email;
        private String phone;

        public Builder(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public User build() {
            return new User(this);
            // this refers to the current Builder object
            // new User(this) calls the private constructor of User
        }
    }

    public static void main(String[] args){
        User user = new User.Builder("Mario", 20)
                            .email("mario@mushroomkindom.com")
                            .build();
        System.out.println(user.name);
        System.out.println(user.age);
        System.out.println(user.email);
    }
}
