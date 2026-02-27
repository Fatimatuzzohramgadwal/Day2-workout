class Car {
    private int speed;
    public void setSpeed(int speed) {
        if (speed >= 0) {
            this.speed = speed;
        } else {
            System.out.println("Speed cannot be negative. Setting speed to 0.");
            this.speed = 0;
        }
    }
    public int getSpeed() {
        return speed;
    }
}
public class Cars{
    public static void main(String[] args) {
        Car car = new Car();
        car.setSpeed(80);
        System.out.println("Car speed: " + car.getSpeed());
        car.setSpeed(-50);
        System.out.println("Car speed after invalid input: " + car.getSpeed());
    }
}