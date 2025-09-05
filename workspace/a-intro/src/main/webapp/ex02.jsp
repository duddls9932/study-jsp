<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
   #error-message1{
      color:black;
   }
   #error-message1.active  {
      color: red;
   }
      #error-message2{
      color:black;
   }
   #error-message2.active  {
      color: red;
   }
</style>
</head>
<body>
	  <form action="ex02" method="post" name="plusForm">
      <input type="text" name="number1" placeholder="정수를 입력해주세요.">
      <p id="error-message1"></p>
      <input type="text" name="number2" placeholder="정수를 입력해주세요.">
      <p id="error-message2"></p>
      <input type="submit" value="전송">
   </form>
</body>
<script>
   
</script>
</html>