public class TurtleFollowAlong {
  public static void main(String[] args) {
  Turtle Q = new Turtle();
  Q.setCanvasSize(600,600);
  Q.bgcolor("black");
  Q.penColor("yellow");
  Q.speed(1);

  
  Q.face(0,-1);
  for (int i = 0; i < 21; i++) {
    shapeType1(Q, 20 + i * 20, 3, "yellow");
    Q.right(60);
  }
  
  

  }

  public static void shapeType1 (Turtle t, double sideLength, int sides, String color) {
    double outerAngle = 360.0 / sides;
    t.left(outerAngle / 2);
    double firstLength = sideLength / 2.0 / Math.sin(Math.toRadians(outerAngle / 2));
    t.penColor("transparent");
    t.forward(firstLength);
    t.penColor(color);
    t.left(90 + outerAngle / 2);
    t.forward(sideLength);
    for (int i = 0; i < sides - 1; i++) {
      t.left(outerAngle);
      t.forward(sideLength);
    }
    t.left(90 + outerAngle / 2);
    t.penColor("transparent");
    t.forward(firstLength);
    t.penColor(color);
    if (sides % 2 == 0) {
      t.right(outerAngle / 2);
    }
  }

  public static void shapeType2 (Turtle t, double sideLength, int sides, String color) {
    for (int i = 0; i < sides; i++) {
      t.penColor(color);
      t.forward(sideLength);
      t.left(360 / sides);
    }
  }

  public static void circle (Turtle t, double radius, int times, String color) {
    double single = 2 * Math.PI * radius / times;
    t.penColor("transparent");
    t.forward(radius);
    t.penColor(color);
    t.left(90);
    for (int i = 0; i < times; i++) {
      t.forward(single);
      t.left(360 / times);
    }
    t.left(90);
    t.penColor("transparent");
    t.forward(radius);
    t.penColor(color);
  } 

  public static void arc(Turtle t, double radius, double angle, int times) {
    
    
  }

} 
