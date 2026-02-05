package session09;

import java.util.ArrayList;
import java.util.List;

public class session09_6 {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();


        shapes.add(new Circle(5));


        shapes.add(new Rectangle(3, 4));


        shapes.add(new Rectangle(6));


        double totalArea = 0;

        for (int i = 0; i < shapes.size(); i++) {
            Shape s = shapes.get(i);
            double area = s.calculateArea();
            totalArea += area;

            System.out.printf(
                    "%d. %s - Diện tích: %.2f\n\n",
                    i + 1,
                    s.getInfo(),
                    area
            );
        }

        System.out.printf("=> Tổng diện tích các hình: %.2f", totalArea);
    }

    }

