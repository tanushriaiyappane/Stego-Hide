<img width="1344" height="756" alt="image" src="https://github.com/user-attachments/assets/24444b47-4782-45fc-8a5b-40fe072ad2a2" />

# Stego-Hide 🕵️‍♂️
An impactful Java tool that demonstrates **Information Hiding** (Steganography). This project hides secret text inside an image's pixels without altering the image's appearance.

## 🚀 How to Run
1. Open your terminal.
2. Compile: `javac StegoHide.java`
3. Hide a message: `java StegoHide encode your_image.png "Your Secret Message"`
4. Reveal a message: `java StegoHide decode encoded_output.png`

## 🧠 The Science
This project uses **Least Significant Bit (LSB)** manipulation. It extracts the Red channel of each pixel and modifies the last bit to store the binary data of your message.
