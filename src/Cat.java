public class Cat {
    int x;
    double direction;
    String name;

    public Cat() {
        this.x = 0;
        this.direction = 180.0;
        this.name = "Sofya";
    }

    public Cat(int x, double direction, String name) {
        this.x = x;
        this.direction = direction;
        this.name = name;
    }

    public void move() {
        x += 20;
    }

    public void move2(int a) {
        x += a;
    }

    public void turn(double angle) {
        direction += angle;
    }

    public void status() {
        System.out.println("x: " + x);
        System.out.println("direction: " + direction);
        System.out.println("name: " + name);
    }
}
