# Build Your Own CAPTCHA 🧩

A complete **step-by-step CAPTCHA generation series** built using **Java Swing**, covering everything from UI design to image distortion techniques that help protect applications from bots.

This repository accompanies the **YouTube tutorial series** where we design, build, and evolve a real-world **Image-based CAPTCHA system**.

---
## 🎥 Final Generated CAPTCHA Image
![Final Render](./images/captcha_export.png)

---

## 🎥 YouTube Playlist

Follow the full video series here:

👉 [https://www.youtube.com/playlist?list=PLh8tSCp2f8enfpBC8M8VeRDTWiEmfb84H](https://www.youtube.com/playlist?list=PLh8tSCp2f8enfpBC8M8VeRDTWiEmfb84H)

Each part builds on the previous one, so watching in order is highly recommended.

---

## 📌 What This Project Covers

✔ Understanding what CAPTCHA is and why it exists

✔ Designing a clean CAPTCHA UI (Adobe Xd → Java Swing)

✔ Custom Swing components (rounded buttons, styling)

✔ Random CAPTCHA text generation

✔ Image-based CAPTCHA rendering using Graphics2D

✔ Noise generation (lines & dots)

✔ Character skewing and rotation

✔ Water wobble / ripple distortion (sine-wave based)

✔ CAPTCHA validation logic


This project focuses on **learning and experimentation**, not on replacing enterprise-grade CAPTCHA solutions.

---

## 🧠 How the CAPTCHA Works

1. **Random Text Generation**

   * Mix of uppercase letters, lowercase letters, and digits

2. **Image Rendering**

   * CAPTCHA text is drawn on a BufferedImage
   * Anti-aliasing enabled for smooth rendering

3. **Security Distortions**

   * Random background noise (lines & dots)
   * Per-character skew & rotation
   * Water wobble effect using sine wave displacement

4. **User Validation**

   * User input is matched against generated CAPTCHA text

---

## 🧩 Project Structure

```
Build-Your-Own-CAPTCHA/
│
├── src/
│   ├── CAPTCHAGenerator.java   # Main UI & CAPTCHA logic
│   ├── RoundedButton.java     # Custom capsule-shaped Swing button
│   └── ClickListener.java     # Event handling & validation
│
├── images/
│   ├── captcha-icon.png
│   ├── captcha_export.png
│   └── success-icon.png
│
└── readme.md
```

---

## 🛠️ Technologies Used

* Java (Core Java)
* Java Swing
* Graphics2D
* AffineTransform
* BufferedImage
* Eclipse IDE

---

## 🚀 How to Run

1. Clone the repository

```
git clone https://github.com/mni007nomi/Build-Your-Own-CAPTCHA.git
```

2. Open the project in **Eclipse** (or any Java IDE)

3. Ensure the `images` folder exists in the project root

4. Run `CAPTCHAGenerator.java`

---

## 🔮 Possible Future Enhancements

* Implement **OCR-based CAPTCHA breaking** in Python to test strength
* Add color-based distortions
* Introduce wave distortion in both X and Y directions
* Generate animated CAPTCHA (GIF-based)
* Web-based version using Node.js or Spring Boot

---

## ⚠️ Disclaimer

This project is intended for **educational purposes only**.
Do not use this CAPTCHA implementation as a replacement for production-grade security systems like Google reCAPTCHA.

---

## 🤝 Contributions

Ideas, improvements, and experiments are welcome!
Feel free to fork the repo or open an issue.

---

## ⭐ Support

If you find this project useful:

* Star ⭐ the repository
* Watch the YouTube series
* Share it with fellow learners

Happy coding! 🚀
