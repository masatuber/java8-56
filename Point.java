public class Point {
public static void main(String[] args) {
int x = 5; Point p = new Point(); p.move(x);
}
public void move(int y) { System.out.println(x++ + " " + --y); }
}