<html>
<body>

    <h2>
         Add Students
    </h2>
    
    <form action="update" method="post">
          <input type="hidden" name="id" value="${student.id}">
          <input type="text" name="fname" value="${student.fname }">
          <br>
          <input type="text" name="city" value="${student.city }">
          <br>
          
          <button type="submit">update</button>
    </form>
    
    <br>
    <br>
    
    <a href="list">Show All Students</a>
</body>
</html>
