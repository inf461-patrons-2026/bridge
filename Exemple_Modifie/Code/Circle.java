public class Circle extends Shape {

    public Circle(Color color) {
        super(color);
    }

    @Override
    public void colorIt() {
        System.out.print("Le cercle est en ");
        color.fillColor();
    }

    @Override
    public void draw() {
        System.out.println("Dessin d'un cercle");
    }
}
