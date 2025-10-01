<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>NETS1038 Assignment 2</title>
</head>
<body background="https://png.pngtree.com/background/20210709/original/pngtree-badminton-simple-yellow-banner-picture-image_888500.jpg">
	
	<div align="center">
		<h1>Registration Form</h1>

		<!-- form action ="RegistrationServlet" method="post"> -->
		<form action="<%=request.getContextPath()%>/SignupServlet"
			method="post">
			<table style="width: 50%">
				<tr>
					<td><label for="userId">User id:</label></td>
					<td><input type="text" name="userId" id="userId" minlength="5" maxlength="12" pattern="^\d{5,12}$" inputmode="numeric" required /></td>
					<td><small>Numbers only, 5–12 digits.</small></td>
				</tr>
				
				<tr>
					<td><label for="password">Password:</label></td>
					<td><input type="password" name="password" id="password" minlength="7" maxlength="12" pattern="^[A-Za-z0-9$%&*]{7,12}$" required /></td>
					<td><small>Letters, numbers, $, %, &, * only, length 7–12.</small></td>
				</tr>
				
				<tr>
					<td><label for="name">Name:</label></td>
					<td><input type="text" id="name" name="name" pattern="^[A-Za-z\s]{1,20}$" maxlength="20" required /></td>
					<td><small>Up to 20 characters, letters only.</small></td>
				</tr>
				
				<tr>
					<td><label for="address">Address:</label></td>
					<td><input type="text" id="address" name="address" pattern="[A-Za-z0-9.\s]+" /></td>
					<td><small>Optional.</small></td>
				</tr>
				
				<tr>
					<td><label for="country">Country:</label></td>
					<td>
						<select id="country" name="country" required>
							<option value="">(Please select a country)</option>
						    <option value="USA">USA</option>
						    <option value="Canada">Canada</option>
						    <option value="England">England</option>
					  	</select>
					</td>
				</tr>
				
				<tr>
					<td><label for="zip">ZIP Code:</label></td>
					<td><input id="zip" name="zip" type="text" inputmode="numeric" pattern="^\d{5}$" minlength="5" maxlength="5" required />
					<td><small>Exactly 5 digits.</small></td>
				</tr>
				
				<tr>
					<td><label for="email">Email:</label></td>
    				<td><input id="email" name="email" type="email" required></td>
    				<td><small>Must be a valid email.</small></td>
				</tr>
				
				<tr>
					<td>Sex:</td>
				    <td>
				    	<input type="radio" id="sexMale" name="sex" value="Male" required>
				    	<label for="sexMale">Male</label>
				    	<input type="radio" id="sexFemale" name="sex" value="Female" required>
				    	<label for="sexFemale">Female</label>
				    	<td><small>Required.</small>
				    </td>
				</tr>
				
				<tr>
					<td>Language:</td>
				    <td>
				    	<input type="checkbox" id="langEnglish" name="language" value="English" checked required>
				    	<label for="langEnglish">English</label>
				    	<input type="checkbox" id="langNonEnglish" name="language" value="Non English" >
				    	<label for="langNonEnglish">Non English</label>
				    	<td><small>Required.</small>
				    </td>
				</tr>
				
				<tr>
					<td><label for="about">About:</label></td>
					<td><textarea id="about" name="about" rows="5"></textarea></td>
					<td><small>Optional.</small></td>
				</tr>
			</table>
			<input type="submit" value="Submit" />
		</form>
		
		<img src="https://upload.wikimedia.org/wikipedia/commons/thumb/1/15/Cat_August_2010-4.jpg/1200px-Cat_August_2010-4.jpg" alt="cat" width="20%" height="20%" style="padding:10px" />
	</div>
	
</body>
</html>