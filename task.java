import java.util.Arrays;
import java.util.Objects;

/*
 * Предметная область: геометрические фигуры - треугольники.
 * Программа создаёт иерархию классов, хранит разные виды треугольников
 * в массиве родительского типа, сортирует их и вычисляет площади.
 */


abstract class Triangle implements Comparable<Triangle> {
    private double a;  
    private double b;
    private double c;

    public Triangle(double a, double b, double c) {  
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными!");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Треугольник с такими сторонами не существует!");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    public double getPerimeter() {
        return a + b + c;
    }

    public double getArea() {
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }


    @Override
    public int compareTo(Triangle other) {
        return Double.compare(this.getArea(), other.getArea());
    }

    public String getDescription() {
        return String.format("Треугольник(%.1f, %.1f, %.1f) | S = %.2f", a, b, c, getArea());
    }

    @Override
    public String toString() {
        return "Triangle{a=" + a + ", b=" + b + ", c=" + c + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Triangle t = (Triangle) o;
        return Double.compare(t.a, a) == 0
            && Double.compare(t.b, b) == 0
            && Double.compare(t.c, c) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }
}

class RightTriangle extends Triangle {
    private final double leg1;
    private final double leg2;

    public RightTriangle(double leg1, double leg2) {
        super(leg1, leg2, Math.sqrt(leg1 * leg1 + leg2 * leg2));
        if (leg1 <= 0 || leg2 <= 0) {
            throw new IllegalArgumentException("Катеты должны быть положительными!");
        }
        this.leg1 = leg1;
        this.leg2 = leg2;
    }

    public double getHypotenuse() {
        return getC();
    }

    @Override
    public double getArea() {
        return leg1 * leg2 / 2.0;
    }

    @Override
    public String getDescription() {
        return String.format("Прямоугольный(катеты %.1f, %.1f, гипотенуза %.2f) | S = %.2f",
                leg1, leg2, getHypotenuse(), getArea());
    }

    @Override
    public String toString() {
        return "RightTriangle{leg1=" + leg1 + ", leg2=" + leg2 + "}";
    }
}

class EquilateralTriangle extends Triangle {
    public EquilateralTriangle(double side) {
        super(side, side, side);
    }

    public double getAltitude() {
        return getA() * Math.sqrt(3) / 2;
    }

    @Override
    public String getDescription() {
        return String.format("Равносторонний(сторона %.1f, высота %.2f) | S = %.2f",
                getA(), getAltitude(), getArea());
    }

    @Override
    public String toString() {
        return "EquilateralTriangle{side=" + getA() + "}";
    }
}

class ScaleneTriangle extends Triangle {
    public ScaleneTriangle(double a, double b, double c) {
        super(a, b, c);
    }

    @Override
    public String getDescription() {
        return String.format("Разносторонний(%.1f, %.1f, %.1f) | S = %.2f", getA(), getB(), getC(), getArea());
    }

    @Override
    public String toString() {
        return "ScaleneTriangle{a=" + getA() + ", b=" + getB() + ", c=" + getC() + "}";
    }
}

public class task {
    public static void main(String[] args) {

        Triangle t1 = new RightTriangle(3, 4);
        Triangle t2 = new EquilateralTriangle(6);
        Triangle t3 = new ScaleneTriangle(5, 5, 8); 

        Triangle[] figures = new Triangle[6];
        figures[0] = t1;
        figures[1] = t2;
        figures[2] = t3;
        figures[3] = new RightTriangle(6, 8);
        figures[4] = new EquilateralTriangle(10);
        figures[5] = new ScaleneTriangle(3, 4, 5); 

        System.out.println("Обход массива ДО сортировки");
        for (int i = 0; i < figures.length; i++) {
            Triangle t = figures[i];
            System.out.println("[" + i + "] " + t.getDescription());
        }

        Arrays.sort(figures);

        System.out.println("Обход массива ПОСЛЕ сортировки (по возрастанию площади)");
        double totalArea = 0;
        for (int i = 0; i < figures.length; i++) {
            Triangle t = figures[i];
            System.out.println("[" + i + "] " + t.getDescription());      // полиморфизм
            totalArea += t.getArea();                                     // полиморфизм
        }

        System.out.println("Суммарная площадь всех фигур: " + String.format("%.2f", totalArea));

        System.out.println("equals и hashCode");
        Triangle copy = new RightTriangle(3, 4);
        System.out.println("t1.equals(copy): " + t1.equals(copy));   // true
        System.out.println("t1.hashCode(): " + t1.hashCode());
        System.out.println("copy.hashCode(): " + copy.hashCode()); 

        Triangle base345 = new ScaleneTriangle(3, 4, 5);
        System.out.println("t1.equals(base345): " + t1.equals(base345)); // false! Разные getClass()

        System.out.println("Демонстрация валидации (перехват исключений)");
        try {
            Triangle bad = new ScaleneTriangle(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }
        
        try {
            RightTriangle badR = new RightTriangle(-3, 4);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }
    }
}