package Shapes;

public class Main {
    public static void main(String[] args) {
        Triangle t = new Triangle("Tam giác", 5, 10);
        Circle c = new Circle("Hình tròn", 2);

        System.out.println(t.getName() + " có diện tích = " + t.getArea());
        System.out.println(c.getName() + " có diện tích = " + c.getArea());
    }
}
