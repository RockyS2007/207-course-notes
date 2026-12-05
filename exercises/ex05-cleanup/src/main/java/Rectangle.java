/**
* Class for a rectangle.
*/
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructor for a rectangle.
   *
   * @param w The width of the rectangle.
   * @param h The height of the rectangle.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate the area of a rectangle.
   *
   * @return A double with the area of this rectangle.
   * */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor The scaling factor for this rectangle.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Check if this rectangle is larger in area than another.
   *
   * @param other The other rectangle.
   * @return True if this rectangle is larger than the one provided.
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}

// stupidest checkstyle OAT?!?!?
