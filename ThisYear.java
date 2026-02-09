import org.code.theater.*;
import org.code.media.*;

public class ThisYear extends Scene{

  private String [] goals2026;
  private String [] grades2026;
  private String [] images2026;

public void drawScene() {
  draw2026();
  drawEnding();
}

public void drawBackground(){
  drawImage("codeWallpaper.jpg",0,0,800);
}

public void draw2026() {
  drawBackground();
  setTextColor("red");
  drawText("Here are some of my photos so far! " + photoAmount() + " photos", 20, 20);
  int centerX = 200;  
  int centerY = 150; 
  int size = 200;
  int index = 0;
    
for (String image : images2026) {
      
  // choose a random degree to rotate (0-20)
  int angle = (int) (Math.random() * 21);
   // if odd angle, rotate other direction
  if (angle % 2 == 1) {
     angle = (-1) * angle;
   }
 double dAngle = (double) angle;
      
   // calculate position for center-based rotation
   // standard 2D rotation: 
   // newX = x * cos(angle) - y * sin(angle)
   // newY = x * sin(angle) + y * cos(angle)
   double radians = Math.toRadians(dAngle);
   double halfSize = size / 2.0;
   int adjustedX = (int)(centerX - (halfSize * Math.cos(radians) - halfSize * Math.sin(radians)));
   int adjustedY = (int)(centerY - (halfSize * Math.sin(radians) + halfSize * Math.cos(radians)));
      
      
// Image on black border 
  drawImage(image, adjustedX, adjustedY, size, dAngle);
  setFillColor("black");
  drawRectangle(0, 350, 400, 100);
  drawText(captions2026[index], 20, 380);
  index++;
  pause(3);
}

  pause(1.5);
  clear("white"); 
}


  
  public void drawEnding(){
    drawBackground();
    setFillColor("Blue");
    drawRectangle(50,100,300,200);
    drawText("Happy New Year!", 63, 150);
    drawText("This year, I want to", 63, 255);
    drawText("be academically successful", 63, 285);
  }

}
