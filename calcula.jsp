<!DOCTYPE html>
<html>
<head>
    <title>Calculadora JSP</title>
</head>
<body>

<h2>Calculadora</h2>

<form action="Calculo" method="post">

    Valor 1: <input type="text" name="valor1" value="${valor1 != null ? valor1 : ''}">
    <span style="color:red">${erroValor1}</span>
    <br><br>

    Valor 2: <input type="text" name="valor2" value="${valor2 != null ? valor2 : ''}">
    <span style="color:red">${erroValor2}</span>
    <br><br>

    Operação:
    <select name="operacao">
        <option value="+">+</option>
        <option value="-">-</option>
        <option value="*">*</option>
        <option value="/">/</option>
    </select>
    <span style="color:red">${erroDivisao}</span>
    <br><br>

    <button type="submit">Calcular</button>
</form>

<br>

<c:if test="${not empty resultado}">
    <h3>Resultado: ${expressao} = ${resultado}</h3>
</c:if>

</body>
</html>
