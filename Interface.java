interface Student{
    void display();
}
class Section implements Student{

    @Override
    public void display(){
        System.out.println("Hello all");
    }
}
public class Interface{
    public static void main(String[] args){
        Section section=new Section();
        section.display();
    }
}