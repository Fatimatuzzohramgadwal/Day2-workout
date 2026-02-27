class Shape {
    public static int area(int side) {
        return side * side;
    }
    public static int area(int length, int breadth) {
        return length * breadth;
    }
}
public class Area{
    public static void main(String[] args) {
        int squareArea = Shape.area(5);
        System.out.println("Area of square: " + squareArea);
        int rectangleArea = Shape.area(10, 6);
        System.out.println("Area of rectangle: " + rectangleArea);
    }
}