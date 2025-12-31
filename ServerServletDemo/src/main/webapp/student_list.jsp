<%@page import="com.technolearn.model.Student"%>
<%@page import="java.util.List"%>
<html>
<body>

    <h2>
        Students
    </h2>
    <hr>
  
    <hr>
    
    <br>
    <a href="index.jsp">Add Students</a>
    <table>
         <tr>
              <th>Name</th>
              <th>City</th>
         </tr>
         <%
              List<Student> list = (List<Student>) request.getAttribute("student");
               if(list != null && !list.isEmpty()){
            	   for(Student s : list){
           %>
           <tr>
               <td><%= s.getFname() %></td>
               <td><%= s.getCity() %></td>
              <td>
               <a href="delete?id=<%= s.getId() %>" style="color:red;">Delete</a>

            </td>
            <td>
               <a href="edit?id=<%= s.getId() %>" style="color:blue;">Update</a>

            </td>
           </tr>
           
           <% 		   
            	   }
               } else {
            	   
            %>
               <tr>
                   <td>No student</td>
                   <td>No city</td>
               </tr>
            <%  
               }
         %>
         </table>
         </body>
         </html>
