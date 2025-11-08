class PerimeterVisitor implements ShapeVisitor {
    private double perimeter;

    @Override
    public void visit(Circle circle) {
        perimeter = 2 * Math.PI * circle.radius;
    }

    @Override
    public void visit(Rectangle rectangle) {
        perimeter = 2 * (rectangle.width + rectangle.height);
    }

    @Override
    public void visit(Triangle triangle) {
        // Для простоты считаем равносторонний треугольник
        perimeter = 3 * triangle.base;
    }

    public double getPerimeter() {
        return perimeter;
    }
}
