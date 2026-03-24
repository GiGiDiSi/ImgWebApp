<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="CSS/styles.css">
        <title>Average Color of album</title>
    </head>
    <body>
        <h1>Get Average Color of an Album!!</h1>
        <%
            Object red = request.getAttribute("red");
            Object green = request.getAttribute("green");
            Object blue = request.getAttribute("blue");
            Object Hexcode = request.getAttribute("Hexcode");
            Object imagesAsBase64 = request.getAttribute("imagesAsBase64");
            Object err = request.getAttribute("err");
        %>
        <form class="input_sec" action="AlbumAve" method="post" enctype="multipart/form-data">
            <label for="imgupload" class="upload">Select an Image</label>
            <input  id="imgupload" type="file" name="imgfiles" accept="image/*" multiple/><br/>
            
            <input type="submit" value="Upload"/>
        </form>
               
        <div class="color" style="background-color: rgb(<%=red!=null?red:255%>, <%=green!=null?green:255%>, <%=blue!=null?blue:255%>)"></div>
            
        <ul>
            <li>rgb(<%=red!=null?red:255%>, <%=green!=null?green:255%>, <%=blue!=null?blue:255%>)</li>
            <li><%=Hexcode != null ? Hexcode : 000000%></li>
            <li><%=err!=null ? err : ""%></li>
        </ul>
            
        <div id="imgContainer"></div>
        <a href="PixelCounter.jsp"><button>Get Dimensions of an image</button></a>
        <a href="ImgAve.jsp"><button>Get Average color of an image</button></a>
        <%--   
        
        <script>
            const imgs = '<%=imagesAsBase64%>';
            const container = document.getElementById("imgContainer");
            console.log(imgs);
            
            for(let Base64 of imgs){
                var src = "data:image/png;base64, " + Base64;
                var imgElement = document.createElement('img');
                imgElement.src = src;
                container.appendChild(imgElement);
            }
        </script>
        
        --%>
        
    </body>
</html>
