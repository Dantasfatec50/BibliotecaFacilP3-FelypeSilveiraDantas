package br.com.bibliotecafacil.servlet;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import br.com.bibliotecafacil.util.Conexao;

@WebServlet(urlPatterns={"","/dashboard"})
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID=1L;
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        try(Connection c=Conexao.conectar(); Statement st=c.createStatement()) {
            req.setAttribute("totalLivros",contar(st,"SELECT COUNT(*) FROM livros"));
            req.setAttribute("totalUsuarios",contar(st,"SELECT COUNT(*) FROM usuarios"));
            req.setAttribute("emprestimosAtivos",contar(st,"SELECT COUNT(*) FROM emprestimos WHERE status='ATIVO'"));
            req.setAttribute("totalDisponiveis",contar(st,"SELECT COALESCE(SUM(disponiveis),0) FROM livros"));
            req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req,resp);
        } catch(SQLException e) { throw new ServletException("Não foi possível carregar o painel. Verifique o banco.",e); }
    }
    private int contar(Statement st,String sql) throws SQLException {
        try(ResultSet rs=st.executeQuery(sql)){rs.next();return rs.getInt(1);}
    }
}
