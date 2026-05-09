/*
 * ScrollingFrameDecorator Class
 * This decorator adds scrolling functionality to a frame object.
 */

public class ScrollingFrameDecorator extends FrameDecorator {

  // number of scroll bars
  private int numberOfScrollBars;

  /*
   * constructor for scrolling decorator.
   */
  public ScrollingFrameDecorator(Frame frame, int numberOfScrollBars) {

    // call parent constructor
    super(frame);

    this.numberOfScrollBars = numberOfScrollBars;
  }

  @Override
  public void render() {

    // render original frame first
    super.render();

    // add scrolling behaviour
    System.out.println(
        String.format(
            "Imagine adding %d scroll bars to the frame",
            numberOfScrollBars));
  }

  /*
   * adds another scroll bar.
   */
  public void addScrollBar() {
    numberOfScrollBars++;
  }
}
