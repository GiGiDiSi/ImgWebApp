package Servlets;

import java.awt.Color;
import java.awt.image.*;
import java.io.*;
import java.util.*;
import javax.imageio.*;
import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "ImgAve", urlPatterns = {"/ImgAve"})
@MultipartConfig( //for image uploading
    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
    maxFileSize = 1024 * 1024 * 10,      // 10MB
    maxRequestSize = 1024 * 1024 * 50    // 50MB
)
public class ImgAve extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try {
            Part imgpath = request.getPart("imgfile");
            BufferedImage image = ImageIO.read(imgpath.getInputStream());
            
            //to get average color
            int width = image.getWidth();
            int height = image.getHeight();
            long totalPixels = (long) width * height;
            long Sred = 0, Sgreen = 0, Sblue = 0; //S = sum
            
            for(int x = 0; x < width; x++){
                for(int y = 0; y < height; y++){
                    Color pxl = new Color(image.getRGB(x,y));
                    Sred += pxl.getRed();
                    Sgreen += pxl.getGreen();
                    Sblue += pxl.getBlue();
                }
            }
            
            int avgRed = (int) (Sred/ totalPixels);
            int avgGreen = (int) (Sgreen/ totalPixels);
            int avgBlue = (int) (Sblue/ totalPixels);
            
            request.setAttribute("red", avgRed);
            request.setAttribute("green", avgGreen);
            request.setAttribute("blue", avgBlue);
            request.setAttribute("Hexcode", String.format("#%02x%02x%02x", avgRed, avgGreen, avgBlue).toUpperCase());
            
            //to display image
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            ImageIO.write(image, "png", output);
            String imageAsBase64 = Base64.getEncoder().encodeToString(output.toByteArray());
            request.setAttribute("imageAsBase64", imageAsBase64);
            
            RequestDispatcher rd = request.getRequestDispatcher("ImgAve.jsp");
            rd.forward(request, response);  
        } catch (Exception e) {
            request.setAttribute("err", "No image");
            RequestDispatcher rd = request.getRequestDispatcher("ImgAve.jsp");
            rd.forward(request, response);  
        }        
    }
    
    private String getFileType(String filename){
        if(filename.toLowerCase().endsWith(".jpg") || filename.toLowerCase().endsWith(".jpeg")){
            return "jpg";
        } else if(filename.toLowerCase().endsWith(".png")) {
            return "png";
        } else if(filename.toLowerCase().endsWith(".gif")) {
            return "gif";
        } else if(filename.toLowerCase().endsWith(".webp")) {
            return "webp";
        } else {
            return null;
        }
    }
}
