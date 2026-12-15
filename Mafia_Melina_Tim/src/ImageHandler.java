import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageHandler
{
	public static void main(String[] args) throws IOException
	{

		BufferedImage image = null;
		try {
			File inputFile = new File("D:\\Tim\\Twitch.png");

			image = ImageIO.read(inputFile);
			System.out.println("Image read successfully.");
		} catch (IOException e) {
			System.out.println("Error while reading image: " + e.getMessage());
		}
		try {
			File outputFile = new File("D:\\Tim\\Twitch.png");

			ImageIO.write(image, "png", outputFile);
			System.out.println("Image written successfully.");
		} catch (IOException e) {
			System.out.println("Error while writing image: " + e.getMessage());
		}
	}
}

//import java.awt.image.BufferedImage;
//import java.io.File;
//import java.io.IOException;
//import javax.imageio.ImageIO;
//
//public class ImageHandler
//{
//	BufferedImage image = null;
//	
//	public void BildEinlesen()
//	{
//		try 
//		{
//			File inputFile = new File("D:\\Tim\\Twitch.png");
//	
//			image = ImageIO.read(inputFile);
//			System.out.println("Image read successfully.");
//		}
//		catch (IOException e) 
//		{
//			System.out.println("Error while reading image: " + e.getMessage());
//		}
//	}
//	
//	public String BildAusgeben()
//	{
//		try 
//		{
//			File outputFile = new File("D:\\Tim\\Twitch.png");
//	
//			System.out.println("Image written successfully.");
//			ImageIO.write(image, "png", outputFile);
//			
//			return image + "; " + outputFile;
//		}
//		catch (IOException e) 
//		{
//			System.out.println("Error while writing image: " + e.getMessage());
//		}
//	}
//}