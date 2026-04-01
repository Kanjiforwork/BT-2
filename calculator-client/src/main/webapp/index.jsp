<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Calculator Web Service Client</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
            background-color: #f0f2f5;
        }
        .container {
            background: white;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.15);
            width: 360px;
        }
        h2 {
            text-align: center;
            margin-bottom: 24px;
            color: #333;
        }
        .form-group {
            margin-bottom: 16px;
        }
        label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            color: #555;
        }
        input[type="number"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 16px;
            box-sizing: border-box;
        }
        .buttons {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 10px;
            margin-top: 20px;
        }
        button {
            padding: 12px;
            font-size: 18px;
            font-weight: bold;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            color: white;
            background-color: #4a90d9;
            transition: background-color 0.2s;
        }
        button:hover {
            background-color: #357abd;
        }
        .result {
            margin-top: 20px;
            padding: 14px;
            background-color: #e8f4e8;
            border: 1px solid #a3c993;
            border-radius: 6px;
            font-size: 18px;
            text-align: center;
            color: #2d6a2d;
            font-weight: bold;
        }
        .result.error {
            background-color: #fde8e8;
            border-color: #f5a0a0;
            color: #a32d2d;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Calculator</h2>
    <form method="post" action="calculate">
        <div class="form-group">
            <label>Number 1</label>
            <input type="number" name="num1" value="${num1}" required>
        </div>
        <div class="form-group">
            <label>Number 2</label>
            <input type="number" name="num2" value="${num2}" required>
        </div>
        <div class="buttons">
            <button type="submit" name="operation" value="add">+</button>
            <button type="submit" name="operation" value="subtract">-</button>
            <button type="submit" name="operation" value="multiply">×</button>
            <button type="submit" name="operation" value="divide">÷</button>
        </div>
    </form>
    <% if (request.getAttribute("result") != null) { %>
    <div class="result <%= ((String)request.getAttribute("result")).startsWith("Error") ? "error" : "" %>">
        Result: ${result}
    </div>
    <% } %>
</div>
</body>
</html>
