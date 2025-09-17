package Browser;
 import java.awt.*;

public class java extends Frame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public java() {
        // Create a Canvas to draw on
        Canvas canvas = new Canvas() {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			// Override the paint method to draw complex shapes
            public void paint(Graphics g) {
                // Casting Graphics to Graphics2D for more advanced features
                Graphics2D g2d = (Graphics2D) g;

                // Set the rendering hints for better quality rendering
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Set up the background color
                g2d.setColor(Color.LIGHT_GRAY);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Draw a gradient rectangle
                GradientPaint gradient = new GradientPaint(50, 50, Color.BLUE, 300, 300, Color.GREEN);
                g2d.setPaint(gradient);
                g2d.fillRect(50, 50, 300, 200);
                
                // Draw circles with varying sizes and colors
                g2d.setColor(Color.RED);
                g2d.fillOval(100, 150, 100, 100); // Circle 1
                g2d.setColor(Color.ORANGE);
                g2d.fillOval(250, 250, 150, 150); // Circle 2
                g2d.setColor(Color.YELLOW);
                g2d.fillOval(450, 100, 80, 80); // Circle 3
                g2d.setColor(Color.BLUE);
                g2d.fillOval(200, 100, 150, 150); // Circle 1
                g2d.setColor(Color.BLACK);
                g2d.fillOval(100, 200, 180, 180); // Circle 2
                g2d.setColor(Color.GREEN);
                g2d.fillOval(350, 200, 80, 100);

                // Draw a diagonal line
                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke(3)); // Line thickness
                g2d.drawLine(50, 50, 400, 400);
                
                // Draw some text
                g2d.setColor(Color.yellow);
                g2d.setFont(new Font("Arial", Font.BOLD, 20));
                g2d.drawString("Mohammed", 100, 450);
                g2d.setFont(new Font("Arial", Font.BOLD, 20));
                g2d.drawString("Fazil", 100, 500);
            }
        };
        
        // Set the canvas size
        canvas.setSize(600, 600);
        
        // Add the canvas to the frame
        this.add(canvas);
        
        // Set up frame properties
        this.setSize(600, 600);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new java(); // Create and show the window
    }
}