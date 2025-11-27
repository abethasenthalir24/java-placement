class Person {
    // Private fields
    private String name;
    private int age;
    private String email;

    // Getter and Setter for Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for Age (with validation)
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 40) {
            this.age = age;
        } else {
            System.out.println("Invalid age! Age must be between 18 and 40.");
        }
    }

    // Getter and Setter for Email (with validation)
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email! Email must contain '@' symbol.");
        }
    }
}

// Testing the Person class
public class Main {
    public static void main(String[] args) {

        Person p = new Person();

        p.setName("Rahul");
        p.setAge(25);          // valid
        p.setEmail("rahul@example.com"); // valid

        System.out.println("Name : " + p.getName());
        System.out.println("Age  : " + p.getAge());
        System.out.println("Email: " + p.getEmail());

        // Trying invalid values
        p.setAge(50);         // invalid
        p.setEmail("rahul.com"); // invalid
    }
}

