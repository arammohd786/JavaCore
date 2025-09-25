<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1"> <title>Login Page</title>
    <style>
        #ab{
        
            background-color: white;
            width: 240px;
            height: 400px;
            border: 2px solid black;
            border-radius: 10px;
            padding-right: 20px;
           
            
        }
        .ba{
            
            background: rgb(231, 0, 252);
            display: flex;
            align-items: center;
            justify-content: center;
        }
        #cen{
            text-align: center;
        }
        .bot{
            text-align: center;
            color: rgb(0, 0, 0);
            background-color: rgb(2, 69, 255);
            border: 2px solid black;
            border-radius: 15px;
            padding-left: 25px;
            padding-right: 25px;
            

        }
        .ct{
            text-align: center;
        }
        input{
            border: none;
            border-bottom: 0.5px solid black;
            display: inline;
        }
        
    </style>
</head>
<body>
	<form action="LoginServlet" method="post">
	<div class="ba">
        <fieldset id="ab"  >
            <h1 id="cen">Login</h1> 
            <table>
                <tr>
                    <td><label for="log" ><h4>Username:</h4></label></td>
                    <td><input type="text" id="log" name=" textname"></td>
                </tr>
                <tr>
                    <td> <label for="pass"><h4>Password:</h4></label></td>
                    <td> <input type="password" id="pass" name=" textpass"></td>
                </tr>

            </table>
            <br>
            <br>
           <div class="ct">
            <input type="submit" value="LOGIN" class="bot">
           </div>
        </fieldset>
    </div>
	</form>

</body>
</html>