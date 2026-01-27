import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class StegoHide {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java StegoHide <encode|decode> <file_path> [message]");
            return;
        }

        String mode = args[0];
        String filePath = args[1];

        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("Error: File not found at " + filePath);
                return;
            }
            BufferedImage img = ImageIO.read(file);

            if (mode.equalsIgnoreCase("encode")) {
                if (args.length < 3) {
                    System.err.println("Encoding requires a message: java StegoHide encode <file> \"message\"");
                    return;
                }
                String message = args[2];
                BufferedImage encodedImg = encode(img, message);
                File outputFile = new File("encoded_output.png");
                ImageIO.write(encodedImg, "png", outputFile);
                System.out.println("Success! Message hidden in 'encoded_output.png'");
            } else if (mode.equalsIgnoreCase("decode")) {
                String hiddenMessage = decode(img);
                System.out.println("Hidden Message: " + hiddenMessage);
            }
        } catch (IOException e) {
            System.err.println("Error processing image: " + e.getMessage());
        }
    }

    public static BufferedImage encode(BufferedImage img, String message) {
        int width = img.getWidth();
        int height = img.getHeight();

        // Convert message to bit array (including null terminator)
        byte[] msgBytes = (message + '\0').getBytes();
        int totalBits = msgBytes.length * 8;
        
        if (totalBits > width * height) {
            throw new IllegalArgumentException("Message is too long for this image size!");
        }

        // Use TYPE_INT_RGB to avoid alpha channel complications
        BufferedImage outImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        int bitIdx = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);

                if (bitIdx < totalBits) {
                    int byteIdx = bitIdx / 8;
                    int bitPos = 7 - (bitIdx % 8);
                    int bit = (msgBytes[byteIdx] >> bitPos) & 1;

                    // Extract Red channel, modify LSB, and put it back
                    int r = (rgb >> 16) & 0xFF;
                    r = (r & 0xFE) | bit; 
                    
                    rgb = (rgb & 0xFF00FFFF) | (r << 16);
                    bitIdx++;
                }
                outImg.setRGB(x, y, rgb);
            }
        }
        return outImg;
    }

    public static String decode(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();
        StringBuilder message = new StringBuilder();
        int bitCount = 0;
        int currByte = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int lsb = r & 1;

                currByte = (currByte << 1) | lsb;
                bitCount++;

                if (bitCount == 8) {
                    if (currByte == 0) return message.toString(); // Found null terminator
                    message.append((char) currByte);
                    currByte = 0;
                    bitCount = 0;
                }
            }
        }
        return message.toString();
    }
}
