public class Triangle extends Shape {

    public Triangle(Color color) {
        super(color);
    }

    @Override
    public void colorIt() {
        System.out.print("Le triangle est en ");
        color.fillColor();
    }

    @Override
    public void draw() {
        System.out.println("Dessin d'un triangle");
    }
}
