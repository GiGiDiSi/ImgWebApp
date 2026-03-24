<%-- 
    Document   : PixelCounter
    Created on : 10 21, 25, 1:03:08 PM
    Author     : juliojosechavez
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="CSS/styles.css">
        <title>Pixel Counter</title>
    </head>
    <body>
        <h1>Welcome to Pixel Counter!!</h1>
        <%
            Object width = request.getAttribute("width");
            Object height = request.getAttribute("height");
            Object total = request.getAttribute("total");
            Object ratio = request.getAttribute("ratio");
            Object fileName = request.getAttribute("fileName");
            Object imgtype = request.getAttribute("imgtype");
            Object imageAsBase64 = request.getAttribute("imageAsBase64");
            Object err = request.getAttribute("err");
        %>
        <form class = "input_sec" action="PixelCounter" method="post" enctype="multipart/form-data">
            <label for="imgupload" class="upload">Select an Image</label>
            <input  id="imgupload" type="file" name="imgfile" accept="image/*" /><br/>
            
            <input type="submit" value="Upload"/>
        </form>
               
        <table border="1">
                <tr>
                    <td>Width: </td>
                    <td><%= width!=null ? width : 0 %></td>
                </tr><tr>
                    <td>Height: </td>
                    <td><%=height!=null ? height : 0%></td>
                </tr><tr>
                    <td>Total number of pixels: </td>
                    <td><%=total!=null ? total : 0%></td>
                </tr><tr>
                    <td>Aspect Ratio: </td>
                    <td><%=ratio!=null ? ratio : "0:0"%></td>
                </tr>
        </table>
        <p><%=err!=null ? err : ""%></p>
        <img id="imgdisplay" src="data:image/<%=imgtype%>;base64,${imageAsBase64}" alt = "image to display"/>
        <p><%=fileName!=null ? fileName : ""%></p>
        <a href="ImgAve.jsp"><button>Get Average Color of an Image</button></a>
        <a href="AlbumAve.jsp"><button>Get Average Color of an Album</button></a>
        
        <script src="JS/JScript.js"></script>
    </body>
</html>
