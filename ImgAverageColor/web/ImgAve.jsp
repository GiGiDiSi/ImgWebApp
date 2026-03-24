<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="CSS/styles.css">
        <title>Average Color</title>
    </head>
    <body>
        <h1>Get Average Color of Image!!</h1>
        <%
            Object red = request.getAttribute("red");
            Object green = request.getAttribute("green");
            Object blue = request.getAttribute("blue");
            Object Hexcode = request.getAttribute("Hexcode");
            Object imageAsBase64 = request.getAttribute("imageAsBase64");
            Object err = request.getAttribute("err");
        %>
        <form class="input_sec" action="ImgAve" method="post" enctype="multipart/form-data">
            <label for="imgupload" class="upload">Select an Image</label>
            <input  id="imgupload" type="file" name="imgfile" accept="image/*" /><br/>
            
            <input type="submit" value="Upload"/>
        </form>
               
        <div class="color" style="background-color: rgb(<%=red!=null?red:255%>, <%=green!=null?green:255%>, <%=blue!=null?blue:255%>)"></div>
            
        <ul>
            <li>rgb(<%=red!=null?red:255%>, <%=green!=null?green:255%>, <%=blue!=null?blue:255%>)</li>
            <li><%=Hexcode != null ? Hexcode : 000000%></li>
            <li><%=err!=null ? err : ""%></li>
        </ul>
            
        <img id="imgdisplay" src="data:image/png;base64,${imageAsBase64}" alt = "image to display"/>
        <a href="PixelCounter.jsp"><button>Get Dimensions of an image</button></a>
        <a href="AlbumAve.jsp"><button>Get Average Color of an Album</button></a>
        
        <script src="JS/JScript.js"></script>
    </body>
</html>
