class Vehicle{
    Vehicle(){
        System.out.println("This is a vehicle");
    }
}
class Car extends Vehicle{
    Car(){
        System.out.println("This vehicle is a car");
    }
}
class Bus extends Vehicle{
    Bus(){
        System.out.println("This vehicle is a bus");
    }
}
public class Hierarchial{
    public static void main(String[] args){
        new Car();
        new Bus();
    }
}