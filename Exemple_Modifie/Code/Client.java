public class Client {
    public static void main(String[] args) {
        System.out.println("=== Exemple modifie : Bridge (ajout Triangle + GreenColor) ===");

        Shape redCircle = new Circle(new RedColor());
        redCircle.draw();
        redCircle.colorIt();

        System.out.println();

        Shape blueRectangle = new Rectangle(new BlueColor());
        blueRectangle.draw();
        blueRectangle.colorIt();

        System.out.println();

        Shape greenTriangle = new Triangle(new GreenColor());
        greenTriangle.draw();
        greenTriangle.colorIt();

        System.out.println();

        Shape greenCircle = new Circle(new GreenColor());
        greenCircle.draw();
        greenCircle.colorIt();
    }
}
