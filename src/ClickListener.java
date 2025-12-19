import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class ClickListener implements ActionListener{
	/**
	 * @param captchaGenerator
	 */
	private final CAPTCHAGenerator captchaGenerator;
	String successIconPath = "images/success-icon.png";
	int mipMapSize = 32;
	String noCodeMessage = "No Code Entered...";
	String noCAPTCHAMessage = "No CAPTCHA Found...";
	String errorMessage = "You Entered the Wrong Code!";
	String successMessage = "You Entered the Correct Code!";
	String warning = "Warning";
	String error = "Error";
	String success = "Success";
	
	
	ClickListener(CAPTCHAGenerator captchaGenerator) {
		this.captchaGenerator = captchaGenerator;
	}
	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		if(arg0.getActionCommand().equals(captchaGenerator.gB_command)) {
			captchaGenerator.generateTextCAPTCHA();
			try {
				captchaGenerator.generateImageCAPTCHA(captchaGenerator.captchaText);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			captchaGenerator.drawCaptcha();
		}
		
		if(arg0.getActionCommand().equals(this.captchaGenerator.sB_command)) {
			if(this.captchaGenerator.inputField.getText().equals("")) {
				JOptionPane.showMessageDialog(null, noCodeMessage, warning, JOptionPane.WARNING_MESSAGE);
				return;
			}
			if(this.captchaGenerator.captchaImage == null) {
				JOptionPane.showMessageDialog(null, noCAPTCHAMessage, warning, JOptionPane.WARNING_MESSAGE);
				return;
			}
			if(this.captchaGenerator.inputField.getText().toLowerCase().equals(this.captchaGenerator.captchaText.toLowerCase())) {
				ImageIcon successIcon = new ImageIcon(successIconPath);
				successIcon = captchaGenerator.resizeImage(successIcon, mipMapSize);
				JOptionPane.showMessageDialog(null, successMessage, success, JOptionPane.INFORMATION_MESSAGE, 
						successIcon);
				this.captchaGenerator.clearCaptcha();
				return;
			}else{
				JOptionPane.showMessageDialog(null, errorMessage, error, JOptionPane.ERROR_MESSAGE);
				return;
			}
		}
	}

}
