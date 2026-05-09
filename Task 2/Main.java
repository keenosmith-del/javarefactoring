/*
 * Main Class
 * This program demonstrates the Decorator Design Pattern by dynamically adding new features to frame objects.
 */

public class Main {

  public static void main(String[] args) {

    // create a basic frame
    System.out.println("Basic Frame:");

    Frame basicFrame = new BasicFrame();
    basicFrame.render();

    System.out.println();

    // add scrolling functionality
    System.out.println("Scrolling Frame:");

    Frame scrollingFrame = new ScrollingFrameDecorator(basicFrame, 2);

    scrollingFrame.render();

    System.out.println();

    // add scaling functionality
    System.out.println("Scaled Frame:");

    Frame scaledFrame = new ScalingFrameDecorator(scrollingFrame, 7.0);

    scaledFrame.render();
  }
}
