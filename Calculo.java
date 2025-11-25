import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;

@WebServlet("/Calculo")
public class Calculo extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String v1 = request.getParameter("valor1");
        String v2 = request.getParameter("valor2");
        String operacao = request.getParameter("operacao");

        Float num1 = null, num2 = null;
        boolean erro = false;

        // valida valor 1
        try {
            num1 = Float.parseFloat(v1);
            request.setAttribute("valor1", v1);
        } catch (Exception e) {
            request.setAttribute("erroValor1", "Valor inválido!");
            erro = true;
        }

        // valida valor 2
        try {
            num2 = Float.parseFloat(v2);
            request.setAttribute("valor2", v2);
        } catch (Exception e) {
            request.setAttribute("erroValor2", "Valor inválido!");
            erro = true;
        }

        // só calcula se não houve erro nos valores
        if (!erro) {
            float resultado = 0;

            switch (operacao) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        request.setAttribute("erroDivisao", "Não é possível dividir por zero.");
                        erro = true;
                    } else {
                        resultado = num1 / num2;
                    }
                    break;
            }

            if (!erro) {
                request.setAttribute("resultado", resultado);
                request.setAttribute("expressao", num1 + " " + operacao + " " + num2);
            }
        }

        request.getRequestDispatcher("calcula.jsp").forward(request, response);
    }
}
