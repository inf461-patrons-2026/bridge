public class Rectangle extends Shape {

    public Rectangle(Color color) {
        super(color);
    }

    @Override
    public void colorIt() {
        System.out.print("Le rectangle est en ");
        color.fillColor();
    }

    @Override
    public void draw() {
        System.out.println("Dessin d'un rectangle");
    }
}
