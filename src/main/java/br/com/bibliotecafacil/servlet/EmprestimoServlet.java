package br.com.bibliotecafacil.servlet;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import br.com.bibliotecafacil.service.*;
import br.com.bibliotecafacil.dao.*;
import br.com.bibliotecafacil.model.*;

@WebServlet("/emprestimos")
public class EmprestimoServlet extends HttpServlet {
    private static final long serialVersionUID=1L;
    private final EmprestimoService service=new EmprestimoService();
    private final LivroDAO livroDAO=new LivroDAO();
    private final UsuarioDAO usuarioDAO=new UsuarioDAO();

    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        try {
            req.setAttribute("emprestimos",service.listar());
            req.setAttribute("livros",livroDAO.listar());
            req.setAttribute("usuarios",usuarioDAO.listar());
            req.getRequestDispatcher("/WEB-INF/views/emprestimos.jsp").forward(req,resp);
        } catch(SQLException e){throw new ServletException("Erro ao consultar empréstimos.",e);}
    }

    @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            if("devolver".equals(req.getParameter("acao"))) {
                service.devolver(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath()+"/emprestimos?sucesso=devolvido");
            } else {
                service.registrar(Integer.parseInt(req.getParameter("livroId")),Integer.parseInt(req.getParameter("usuarioId")));
                resp.sendRedirect(req.getContextPath()+"/emprestimos?sucesso=registrado");
            }
        } catch(IllegalArgumentException e) {
            resp.sendRedirect(req.getContextPath()+"/emprestimos?erro=operacao");
        } catch(SQLException e) {
            throw new ServletException("Erro ao processar empréstimo.",e);
        }
    }
}
