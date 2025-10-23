package drawing;
public class Shape {
public void draw() {
System.out.println("Drawing a shape");
}
}
class Circle extends Shape
{
public void draw() {
System.out.println("Drawing a circle");
}
}
class Rectangle extends Shape {
public void draw() {
System.out.println("Drawing a rectangle");
}
}
class Triangle extends Shape {
public void draw() {
System.out.println("Drawing a triangle");
}
}
