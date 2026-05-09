/*
 * FrameDecorator Class
 * This class acts as the base decorator class.
 * It wraps a Frame object and allows additional functionality to be added dynamically.
 */

public class FrameDecorator implements Frame {

  // reference to the wrapped frame object
  private Frame decoratedFrame;

  /*
   * constructor that accepts a Frame object to be decorated.
   */
  public FrameDecorator(Frame frame) {
    this.decoratedFrame = frame;
  }

  @Override
  public void render() {

    // call the wrapped object's render method
    decoratedFrame.render();
  }

  /*
   * getter method for decorated frame.
   */
  protected Frame getDecoratedFrame() {
    return decoratedFrame;
  }
}
