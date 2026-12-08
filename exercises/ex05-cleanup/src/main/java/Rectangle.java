/**
 * Class defining a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle based on its width and height.
   *
   * @param w width of rectangle
   * @param h height of rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return rectangle area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor by which to scale the rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares this rectangle with another rectangle. Returns whether this rectangle is larger.
   *
   * @param other the comparison rectangle
   * @return true or false based on whether the rectangle is larger
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
