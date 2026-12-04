package br.com.bibliotecafacil.servlet;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import br.com.bibliotecafacil.model.Usuario;
import br.com.bibliotecafacil.service.UsuarioService;

@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {
    private static final long serialVersionUID=1L;
    private final UsuarioService service=new UsuarioService();

    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        try {
            if("editar".equals(req.getParameter("acao"))) {
                Usuario u=service.buscar(Integer.parseInt(req.getParameter("id")));
                if(u==null){resp.sendError(404);return;}
                req.setAttribute("usuario",u);
            }
            req.setAttribute("usuarios",service.listar());
            req.getRequestDispatcher("/WEB-INF/views/usuarios.jsp").forward(req,resp);
        } catch(IllegalArgumentException e) { resp.sendRedirect(req.getContextPath()+"/usuarios?erro=entrada"); }
        catch(SQLException e){throw new ServletException("Erro ao consultar usuários.",e);}
    }

    @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String acao=req.getParameter("acao");
            if("excluir".equals(acao)) {
                service.excluir(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath()+"/usuarios?sucesso=excluido"); return;
            }
            Usuario u=new Usuario(req.getParameter("nome"),req.getParameter("email"),req.getParameter("telefone"));
            if("atualizar".equals(acao)) {
                u.setId(Integer.parseInt(req.getParameter("id"))); service.atualizar(u);
                resp.sendRedirect(req.getContextPath()+"/usuarios?sucesso=atualizado");
            } else {
                service.salvar(u); resp.sendRedirect(req.getContextPath()+"/usuarios?sucesso=cadastrado");
            }
        } catch(IllegalArgumentException e) { resp.sendRedirect(req.getContextPath()+"/usuarios?erro=validacao"); }
        catch(SQLException e) {
            if(e.getErrorCode()==1062) resp.sendRedirect(req.getContextPath()+"/usuarios?erro=duplicado");
            else if(e.getErrorCode()==1451) resp.sendRedirect(req.getContextPath()+"/usuarios?erro=vinculado");
            else throw new ServletException("Erro ao salvar usuário.",e);
        }
    }
}
