package Servlets;

import java.awt.image.*;
import java.io.*;
import java.util.*;
import javax.imageio.*;
import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "PixelCounter", urlPatterns = {"/ImgPixelCounter"})
@MultipartConfig( //for image uploading
    fileSizeThreshold = 1024 * 1024 * 2, // 2MB
    maxFileSize = 1024 * 1024 * 10,      // 10MB
    maxRequestSize = 1024 * 1024 * 50    // 50MB
)
public class PixelCounter extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try {
            Part imgpath = request.getPart("imgfile");
            BufferedImage image = ImageIO.read(imgpath.getInputStream());
            
            int width = image.getWidth();
            int height = image.getHeight();
            long totalPixels = (long) width * height;
            int gcd = gcd(width, height);
            String ratio = width/gcd + ":" + (height/gcd);

            request.setAttribute("width", width);
            request.setAttribute("height", height);         
            request.setAttribute("total", totalPixels);
            request.setAttribute("ratio", ratio);
            
            
            //to display image
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            String filename = imgpath.getSubmittedFileName();
            String imgtype = getFileType(filename);
            request.setAttribute("fileName", filename);
            request.setAttribute("imgtype", imgtype);
            
            ImageIO.write(image, imgtype, output);
            String imageAsBase64 = Base64.getEncoder().encodeToString(output.toByteArray());
            request.setAttribute("imageAsBase64", imageAsBase64);
            
            
            RequestDispatcher rd = request.getRequestDispatcher("PixelCounter.jsp");
            rd.forward(request, response);   
        } catch (Exception e) {
            request.setAttribute("err", "No image");
            RequestDispatcher rd = request.getRequestDispatcher("PixelCounter.jsp");
            rd.forward(request, response);   
        }
    }
    
    public String getFileType(String filename){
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
    
     public int gcd(int m, int n){
        return (n!=0) ? gcd(n, m%n): m;
    }
}
