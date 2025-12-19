import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;

public class RoundedButton extends JButton{
	/**
	 * 
	 */
	private static final long serialVersionUID = 4212215327882431443L;
	String bgButton = "#301934"; //Dark Purple
	int radius = 50;
	
	RoundedButton(){
		super();
		setFocusable(false);
		setContentAreaFilled(false); // We draw background ourselves
        setCursor(new Cursor(Cursor.HAND_CURSOR));
	}
	
	@Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Determine which color to paint
        Color fill = Color.decode(bgButton);

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        
        g2.setColor(fill);
        g2.fillRoundRect(1, 1, getWidth()-2, getHeight()-2, radius, radius);

        super.paintComponent(g);
        g2.dispose();
    }
	
	@Override
    //Leave Empty to Paint No Borders
    protected void paintBorder(Graphics g) {}
}
