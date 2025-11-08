import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Shape> shapes = new ArrayList<>();

        System.out.println("Сколько фигур хотите добавить?");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.printf("Выберите тип фигуры #%d (1 - Circle, 2 - Rectangle, 3 - Triangle): ", i + 1);
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Радиус круга: ");
                    double r = scanner.nextDouble();
                    shapes.add(new Circle(r));
                }
                case 2 -> {
                    System.out.print("Ширина прямоугольника: ");
                    double w = scanner.nextDouble();
                    System.out.print("Высота прямоугольника: ");
                    double h = scanner.nextDouble();
                    shapes.add(new Rectangle(w, h));
                }
                case 3 -> {
                    System.out.print("Основание треугольника: ");
                    double b = scanner.nextDouble();
                    System.out.print("Высота треугольника: ");
                    double h = scanner.nextDouble();
                    shapes.add(new Triangle(b, h));
                }
                default -> {
                    System.out.println("Неверный выбор, попробуйте ещё раз.");
                    i--;
                }
            }
        }

        System.out.println("\nРезультаты:");
        for (Shape shape : shapes) {
            AreaVisitor areaVisitor = new AreaVisitor();
            PerimeterVisitor perimeterVisitor = new PerimeterVisitor();

            shape.accept(areaVisitor);
            shape.accept(perimeterVisitor);

            System.out.printf("Shape: %s\n", shape.getClass().getSimpleName());
            System.out.printf("  Area: %.1f\n", areaVisitor.getArea());
            System.out.printf("  Perimeter: %.1f\n\n", perimeterVisitor.getPerimeter());
        }

        scanner.close();
    }
}
