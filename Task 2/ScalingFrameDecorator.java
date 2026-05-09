/*
 * ScalingFrameDecorator Class
 * This decorator adds scaling functionality to a frame object.
 */

public class ScalingFrameDecorator extends FrameDecorator {

  // stores the scale factor
  private double scaleFactor;

  /*
   * constructor for scaling decorator.
   */
  public ScalingFrameDecorator(Frame frame, double scaleFactor) {

    // call parent constructor
    super(frame);

    this.scaleFactor = scaleFactor;
  }

  @Override
  public void render() {

    // render original frame first
    super.render();

    // add scaling behaviour
    System.out.println(
        String.format(
            "Imagine making the frame %.1f times bigger",
            scaleFactor));
  }

  /*
   * updates the scale factor.
   */
  public void scale(double factor) {
    scaleFactor = factor;
  }
}
