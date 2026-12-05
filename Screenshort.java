import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.*;

class ScreenShot {
    public static void main(String[] args) throws Exception {

        Robot r = new Robot();

        Rectangle rect = new Rectangle(
            Toolkit.getDefaultToolkit().getScreenSize()
        );

        BufferedImage img = r.createScreenCapture(rect);

        ImageIO.write(img, "png",
            new File("screenshot.png"));

        System.out.println("Screenshot saved successfully");
    }
}