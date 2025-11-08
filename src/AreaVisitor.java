class AreaVisitor implements ShapeVisitor {
    private double area;

    @Override
    public void visit(Circle circle) {
        area = Math.PI * circle.radius * circle.radius;
    }

    @Override
    public void visit(Rectangle rectangle) {
        area = rectangle.width * rectangle.height;
    }

    @Override
    public void visit(Triangle triangle) {
        area = 0.5 * triangle.base * triangle.height;
    }

    public double getArea() {
        return area;
    }
}
