# Stego-Hide 🕵️‍♂️
A lightweight Java tool that hides secret messages inside image pixels using **Least Significant Bit (LSB) Steganography**.

### How it works:
It modifies the last bit of the Red channel in each pixel. The change is invisible to the human eye but readable by the computer.

### Usage:
1. **To Hide:** `java StegoHide encode image.png "Secret Message"`
2. **To Reveal:** `java StegoHide decode encoded_output.png`