class Person {
    private int age;
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Age cannot be negative. Setting age to 0.");
            this.age = 0;
        } else {
            this.age = age;
        }
    }
    public int getAge() {
        return age;
    }
}

public class Persons{
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.setAge(-5);
        System.out.println("Person's age: " + p1.getAge());
        p1.setAge(25);
        System.out.println("Person's age: " + p1.getAge());
    }
}
