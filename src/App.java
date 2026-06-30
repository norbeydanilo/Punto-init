public class App {
    public static void main(String[] args) throws Exception {
        Punto p = new Punto();
        System.out.println(p.getX());
        System.out.println(p.getY());
        p.setX(3);
        p.setY(4);
        System.out.println(p.getX());
        System.out.println(p.getY());
        System.out.println(p.modulo());
    }
}
