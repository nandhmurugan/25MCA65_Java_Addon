package drawing;
public class PolymorphismExample {
public static void main(String[] args) {
Inner in = new Inner();
Shape circle = new Circle();
Shape rectangle = new Rectangle();
Shape triangle = new Triangle();
in.drawShape(circle);
in.drawShape(rectangle);
in.drawShape(triangle);
}
}
