import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CAPTCHAGenerator {
	
	JFrame mainWindow;
	String windowTitle = "CAPTCHA Generator";
	String iconPath = "images/captcha-icon.png";
	int windowWidth = 600;
	int windowHeight = 500;
	int windowX;
	int windowY;
	
	JPanel mainPanel;
	String bgColor = "#212121"; //Dark Gray
	
	JLabel topHeading;
	String topHeadingText = "Hit Generate CAPTCHA Button to Generate a New CAPTCHA";
	String fontFamily = "Singo Sans";
	int headingSize = 30;
	int iconSize = 96;
	int headingGap = 10;
	int tH_width = 550;
	int tH_height = 140;
	int marginTop = 20;
	
	JLabel captchaImage;
	int CAPTCHA_LENGTH = 6;
	String captchaText = "";
	int CaptialASCIIAlphabetStart = 65;
	int CapitalASCIIAlphabetEnd = 90;
	int SmallASCIIAlphabetStart = 97;
	int SmallASCIIAlphabetEnd = 122;
	int NumberASCIIStart = 48;
	int NumberASCIIEnd = 57;
	int cI_width = 300;
	int cI_height = 80;
	int lineNoiseFrequency = 15;
	int dotNoiseFrequency = 150;
	String captchaFontFamily = "Times New Roman";
	int captchaFontSizeLowerLimit = 30;
	int captchaFontSizeUpperLimit = 60;
	String defaultCaptchaPath = "images/captcha_export.png";
	Image cImage = null;
	int skewCharacterProbability = 50;
	int wobbleCharacterProbability = 20;
	Color midToneBlack;
	
	JButton generateButton;
	String gB_Text = "Generate CAPTCHA";
	String gB_command = "generate_captcha";
	int fontSize = 25;
	int buttonWidth = 200;
	int buttonHeight = 50;
	
	JTextField inputField;
	String inputFontFamily = "Arial Rounded";
	int inputFontSize = 20;
	int inputWidth = buttonWidth;
	int inputHeight = 25;
	
	JButton submitButton;
	String sB_Text = "Submit";
	String sB_command = "submit_captcha";
	
	int yPosition;
	
	ClickListener clickListener;
	
	int calculateCenter(int containerDimension, int elementDimension) {
		return containerDimension / 2 - elementDimension / 2;
	}
	
	ImageIcon resizeImage(ImageIcon icon, int newDimension) {
		return new ImageIcon(icon.getImage().getScaledInstance(newDimension, newDimension, Image.SCALE_SMOOTH));
	}
	
	void initialize() {
		Dimension screenResolution = Toolkit.getDefaultToolkit().getScreenSize();
		int screenWidth = screenResolution.width;
		int screenHeight = screenResolution.height;
		
		windowX = calculateCenter(screenWidth, windowWidth);
		windowY = calculateCenter(screenHeight, windowHeight);
		
		mainWindow = new JFrame();
		mainPanel = new JPanel();
		topHeading = new JLabel();
		captchaImage = new JLabel();
		generateButton = new RoundedButton();
		inputField = new JTextField();
		submitButton = new RoundedButton();
		clickListener = new ClickListener(this);
		midToneBlack = new Color(0, 0, 0, 180);
	}
	
	public CAPTCHAGenerator() {
		initialize();
		
		Font headingFont = new Font(fontFamily, Font.BOLD, headingSize);
		Font normalFont = new Font(fontFamily, Font.BOLD, fontSize);
		Font inputFont = new Font(inputFontFamily, Font.PLAIN, inputFontSize);
		
		mainWindow.setTitle(windowTitle);
		mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainWindow.setResizable(false);
		mainWindow.setSize(windowWidth, windowHeight);
		//Centralize the Window
		mainWindow.setBounds(windowX, windowY, windowWidth, windowHeight);
		
		ImageIcon icon = new ImageIcon(iconPath);
		mainWindow.setIconImage(icon.getImage());
		
		mainPanel.setBounds(0, 0, windowWidth, windowHeight);
		mainPanel.setBackground(Color.decode(bgColor));
		mainPanel.setLayout(null);
		
		topHeading.setText(topHeadingText);
		ImageIcon resizedLabelImage = resizeImage(icon, iconSize);
		topHeading.setIcon(resizedLabelImage);
		topHeading.setHorizontalTextPosition(JLabel.CENTER);
		topHeading.setVerticalTextPosition(JLabel.BOTTOM);
		topHeading.setHorizontalAlignment(JLabel.CENTER);
		topHeading.setVerticalAlignment(JLabel.TOP);
		topHeading.setForeground(Color.WHITE);
		topHeading.setFont(headingFont);
		topHeading.setIconTextGap(headingGap);
		topHeading.setBounds(calculateCenter(windowWidth, tH_width), marginTop, tH_width, tH_height);
		
		yPosition = tH_height + marginTop * 2;
		
		captchaImage.setIcon(new ImageIcon());
		captchaImage.setBounds(calculateCenter(windowWidth, cI_width), yPosition, cI_width, cI_height);
		
		yPosition += cI_height + marginTop;
		
		generateButton.setText(gB_Text);
		generateButton.setFont(normalFont);
		generateButton.setForeground(Color.WHITE);
		generateButton.setBounds(calculateCenter(windowWidth, buttonWidth), yPosition, buttonWidth, buttonHeight);
		generateButton.setActionCommand(gB_command);
		generateButton.addActionListener(clickListener);
		
		yPosition += buttonHeight + marginTop;
		
		inputField.setFont(inputFont);
		inputField.setForeground(Color.BLACK);
		inputField.setBounds(calculateCenter(windowWidth, inputWidth), yPosition, inputWidth, inputHeight);
		
		yPosition += inputHeight + marginTop;
		
		submitButton.setText(sB_Text);
		submitButton.setFont(normalFont);
		submitButton.setForeground(Color.WHITE);
		submitButton.setBounds(calculateCenter(windowWidth, buttonWidth), yPosition, buttonWidth, buttonHeight);
		submitButton.setActionCommand(sB_command);
		submitButton.addActionListener(clickListener);
		
		mainWindow.setVisible(true);
		mainPanel.add(topHeading);
		mainPanel.add(captchaImage);
		mainPanel.add(generateButton);
		mainPanel.add(inputField);
		mainPanel.add(submitButton);
		mainWindow.add(mainPanel);
	}
	
	boolean chance(Random random, int percentage) {
	    return random.nextInt(100) < percentage;
	}
	
	int generateRandomNumberInRange(Random random, int min, int max) {
		return random.nextInt((max - min) + 1) + min;
	}
	
	void generateTextCAPTCHA() {
		StringBuffer stringCAPTCHA = new StringBuffer();
		
		Random random = new Random();
		
		for(int i = 0; i < CAPTCHA_LENGTH; i++) {
			int charNumber = -1;
			//33% chance of getting a Capital Alphabet Character
			if(chance(random, 33))
				charNumber = generateRandomNumberInRange(random, CaptialASCIIAlphabetStart, CapitalASCIIAlphabetEnd);
			//33% chance of getting a Small Alphabet Character
			else if(chance(random, 33))
				charNumber = generateRandomNumberInRange(random, SmallASCIIAlphabetStart, SmallASCIIAlphabetEnd);
			//Remaining Chance of Getting a Number from 0 - 9
			else
				charNumber = generateRandomNumberInRange(random, NumberASCIIStart, NumberASCIIEnd);
			
			stringCAPTCHA.append((char)charNumber);
		}
		
		captchaText = stringCAPTCHA.toString();
	}
	
	BufferedImage applyWaterWobble(BufferedImage sourceImage, Random random) {
	    int width = sourceImage.getWidth();
	    int height = sourceImage.getHeight();

	    BufferedImage sineDisplacementField = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

	    double waveLength = generateRandomNumberInRange(random, 6, 12); // ripple width
	    double amplitude  = generateRandomNumberInRange(random, 4, 8); // ripple strength
	    double phase      = random.nextDouble() * Math.PI * 2;

	    for (int y = 0; y < height; y++) {
	        int displacementX = (int)(Math.sin((double)y / waveLength + phase) * amplitude);
	        for (int x = 0; x < width; x++) {
	            int newX = x + displacementX;
	            if (newX >= 0 && newX < width) {
	            	sineDisplacementField.setRGB(x, y, sourceImage.getRGB(newX, y));
	            }
	        }
	    }
	    return sineDisplacementField;
	}
	
	void generateImageCAPTCHA(String text) throws IOException {
		int width = cI_width;
		int height = cI_height;
		
		//Initializing the Image
	    BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
	    Graphics2D g2d = img.createGraphics();
	   
	    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    
	    //Creating the Background
	    g2d.setColor(Color.WHITE);
	    g2d.fillRect(0, 0, width, height);
	    
	    g2d.setColor(midToneBlack);	    
	    Random random = new Random();
	    
	    //Adding Background Noise
	    for(int i = 0; i < lineNoiseFrequency; i++) {
	    	g2d.drawLine(0, generateRandomNumberInRange(random, 0, height), 
	    			width, height - generateRandomNumberInRange(random, 0, height));
	    }
	    
	    for(int i = 0; i < dotNoiseFrequency; i++) {
	    	g2d.drawOval(generateRandomNumberInRange(random, 0, width), 
	    			generateRandomNumberInRange(random, 0, height), 1, 1);
	    }
	    
	    //Adding Text
	    g2d.setColor(Color.BLACK);
	    int xIncrement = (width - 10) / text.length();
	    int xOffset = 10;
	    int yOffset = 10;
	    
	    for(int i = 0; i < text.length(); i++) {
	    	int currentFontSize = 
	    			generateRandomNumberInRange(random, captchaFontSizeLowerLimit, captchaFontSizeUpperLimit); 
	    	Font currentFont = new Font(captchaFontFamily, Font.BOLD, currentFontSize);
	    	g2d.setFont(currentFont);
	    	yOffset = 10 + currentFontSize;
	    	if(yOffset > height ) yOffset -= (currentFontSize * 1.1f);

	    	String currentChar = String.valueOf(text.charAt(i));
	    	
	    	// Save original transform
	    	AffineTransform originalTransform = g2d.getTransform();
	    	// ----------------------
	    	// 1️. 50% Skew Effect
	    	// ----------------------
	    	if (chance(random, skewCharacterProbability)) {
	    	    double shearX = (random.nextDouble() - 0.5) * 0.6; // subtle skew
	    	    double rotate = (random.nextDouble() - 0.5) * 0.3; // slight tilt

	    	    g2d.translate(xOffset, yOffset);
	    	    g2d.shear(shearX, 0);
	    	    g2d.rotate(rotate);
	    	    g2d.drawString(currentChar, 0, 0);
	    	    g2d.setTransform(originalTransform);
	    	}
	    	// ----------------------
	    	// 2️. 20% Wobble Effect
	    	// ----------------------
	    	else if (chance(random, wobbleCharacterProbability)) {
	    		int charWidth = currentFontSize + 10;
	    	    int charHeight = currentFontSize + 10;

	    	    // 1️. Draw character to temporary image
	    	    BufferedImage characterImage = new BufferedImage(
	    	            charWidth, charHeight, BufferedImage.TYPE_INT_ARGB);

	    	    Graphics2D cg = characterImage.createGraphics();
	    	    cg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    	    cg.setFont(currentFont);
	    	    cg.setColor(Color.BLACK);
	    	    cg.drawString(currentChar, 5, currentFontSize);
	    	    cg.dispose();

	    	    // 2️. Apply water wobble
	    	    BufferedImage wobbled = applyWaterWobble(characterImage, random);

	    	    // 3️. Draw back to main image
	    	    g2d.drawImage(wobbled, xOffset - 5, yOffset - currentFontSize, null);
	    	}
	    	// ----------------------
	    	// 3️. Normal Draw
	    	// ----------------------
	    	else {
	    	    g2d.drawString(currentChar, xOffset, yOffset);
	    	}
	    	
	    	xOffset += xIncrement;
	    }
	    
	    g2d.dispose();

	    ImageIO.write(img, "png", new File(defaultCaptchaPath));
	}
	
	void clearCaptcha() {
		inputField.setText("");
		if(cImage != null) {
			cImage.flush();
			cImage = null;
		}
		captchaImage.setIcon(new ImageIcon());
	}
	
	void drawCaptcha() {
		clearCaptcha();
		cImage = new ImageIcon(defaultCaptchaPath).getImage();
		captchaImage.setIcon(new ImageIcon(cImage));
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new CAPTCHAGenerator();
	}

}
