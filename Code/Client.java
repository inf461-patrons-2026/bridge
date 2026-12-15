public class Client {
    public static void main(String[] args) {
        System.out.println("=== Exemple du cours : Bridge (formes / couleurs) ===");

        Shape redCircle = new Circle(new RedColor());
        redCircle.draw();
        redCircle.colorIt();

        System.out.println();

        Shape blueRectangle = new Rectangle(new BlueColor());
        blueRectangle.draw();
        blueRectangle.colorIt();
    }
}
