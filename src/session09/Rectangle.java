package session09;

public class Rectangle extends Shape {
    private double width;
    private double height;


    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }


    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
    @Override
    public String getInfo() {
        if (width == height) {
            return String.format("Hình vuông (cạnh %.1f)", width);
        }
        return String.format("Hình chữ nhật (%.1f x %.1f)", width, height);
    }
}
