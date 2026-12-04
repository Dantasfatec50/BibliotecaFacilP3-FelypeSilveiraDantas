package br.com.bibliotecafacil.servlet;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import br.com.bibliotecafacil.model.Livro;
import br.com.bibliotecafacil.service.BibliotecaService;

@WebServlet("/livros")
public class LivroServlet extends HttpServlet {
    private static final long serialVersionUID=1L;
    private final BibliotecaService service=new BibliotecaService();

    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        try {
            String acao=req.getParameter("acao");
            if("editar".equals(acao)) {
                Livro livro=service.buscarLivro(Integer.parseInt(req.getParameter("id")));
                if(livro==null){resp.sendError(404);return;}
                req.setAttribute("livro",livro);
            }
            req.setAttribute("livros",service.listarLivros());
            req.getRequestDispatcher("/WEB-INF/views/livros.jsp").forward(req,resp);
        } catch(IllegalArgumentException e) {
            resp.sendRedirect(req.getContextPath()+"/livros?erro=entrada");
        } catch(SQLException e) { throw new ServletException("Erro ao consultar livros.",e); }
    }

    @Override protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
        req.setCharacterEncoding("UTF-8");
        String acao=req.getParameter("acao");
        try {
            if("excluir".equals(acao)) {
                service.excluirLivro(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath()+"/livros?sucesso=excluido"); return;
            }
            Livro l=new Livro();
            l.setTitulo(req.getParameter("titulo")); l.setAutor(req.getParameter("autor"));
            String isbn=req.getParameter("isbn"); l.setIsbn(isbn==null||isbn.isBlank()?null:isbn.trim());
            l.setAnoPublicacao(Integer.parseInt(req.getParameter("ano")));
            l.setQuantidade(Integer.parseInt(req.getParameter("quantidade")));
            if("atualizar".equals(acao)) {
                l.setId(Integer.parseInt(req.getParameter("id"))); service.atualizarLivro(l);
                resp.sendRedirect(req.getContextPath()+"/livros?sucesso=atualizado");
            } else {
                service.cadastrarLivro(l);
                resp.sendRedirect(req.getContextPath()+"/livros?sucesso=cadastrado");
            }
        } catch(IllegalArgumentException e) {
            resp.sendRedirect(req.getContextPath()+"/livros?erro=validacao");
        } catch(SQLException e) {
            if(e.getErrorCode()==1062) resp.sendRedirect(req.getContextPath()+"/livros?erro=duplicado");
            else if(e.getErrorCode()==1451) resp.sendRedirect(req.getContextPath()+"/livros?erro=vinculado");
            else throw new ServletException("Erro ao salvar livro.",e);
        }
    }
}
