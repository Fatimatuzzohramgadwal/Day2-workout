abstract class Student{
    abstract void display();
    void greet(){
        System.out.println("Hello");
    }
}
class Section extends Student{
    void display(){
        System.out.println("Hello all");
    }
}
class Abstract{
    public static void main(String[] args){
        Section sc=new Section();
        sc.greet();
        sc.display();
    }
}