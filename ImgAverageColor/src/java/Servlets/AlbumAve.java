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

@WebServlet(name = "AlbumAve", urlPatterns = {"/AlbumAve"})
@MultipartConfig( //for image uploading
    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
    maxFileSize = 1024 * 1024 * 10,      // 10MB
    maxRequestSize = 1024 * 1024 * 50    // 50MB
)
public class AlbumAve extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try {
            
            int imgcnt = 0;
            int AlbumAvgRed = 0;
            int AlbumAvgGreen = 0;
            int AlbumAvgBlue = 0;
            ArrayList<String> imagesAsBase64 = new ArrayList<>();
            
            
            for(Part imgPart: request.getParts()){
                BufferedImage image = ImageIO.read(imgPart.getInputStream());
            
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

                AlbumAvgRed += (int) (Sred/ totalPixels);
                AlbumAvgGreen += (int) (Sgreen/ totalPixels);
                AlbumAvgBlue += (int) (Sblue/ totalPixels);
                
                //to display image
                ByteArrayOutputStream output = new ByteArrayOutputStream();
                ImageIO.write(image, "png", output);
                String imageAsBase64 = Base64.getEncoder().encodeToString(output.toByteArray());
                imagesAsBase64.add(imageAsBase64);
                
                imgcnt++;  
            }
            //Part imgpath = request.getPart("imgfiles");
            
            
            AlbumAvgRed /= imgcnt;
            AlbumAvgGreen /= imgcnt;
            AlbumAvgBlue /= imgcnt;
            
            request.setAttribute("red", AlbumAvgRed);
            request.setAttribute("green", AlbumAvgGreen);
            request.setAttribute("blue", AlbumAvgBlue);
            request.setAttribute("Hexcode", String.format("#%02x%02x%02x", AlbumAvgRed, AlbumAvgGreen, AlbumAvgBlue).toUpperCase());
            
            
            request.setAttribute("imagesAsBase64", imagesAsBase64);
            
            RequestDispatcher rd = request.getRequestDispatcher("AlbumAve.jsp");
            rd.forward(request, response);  
        } catch (Exception e) {
            request.setAttribute("err", "No image");
            RequestDispatcher rd = request.getRequestDispatcher("AlbumAve.jsp");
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
