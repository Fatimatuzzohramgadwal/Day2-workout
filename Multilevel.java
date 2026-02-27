class Vehicle{
    Vehicle(){
        System.out.println("This is a vehicle");
        }
    }
class Fourwheeler extends Vehicle{
    Fourwheeler(){
        System.out.println("4 wheeler vehicles");
    }
}
class Car extends Fourwheeler{
    Car(){
        System.out.println("This is a wheeler vehicle is a car");
    }
}
public class Multilevel{
    public static void main(String[] args){
        new Car();
    }
}