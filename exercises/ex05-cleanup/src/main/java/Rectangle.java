/**
 * Defines a rectangle by its width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Sets the length and height of the rectangle.

   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of the rectangle.

   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.

   * @param factor the amount to multiply width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determines whether one rectangle is larger than another.

   * @param other the other rectangle
   * @return true if this rectangle's area is greater than {@code other}'s
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
