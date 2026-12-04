<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="partials/header.jspf" %>
<div class="page-heading"><div><p class="eyebrow">CIRCULAÇÃO</p><h1>Empréstimos</h1><p>Registre retiradas e acompanhe as devoluções.</p></div></div>
<c:if test="${not empty param.sucesso}"><div class="alert success">Operação realizada com sucesso.</div></c:if>
<c:if test="${not empty param.erro}"><div class="alert error">Não foi possível realizar a operação. Verifique o livro, o usuário e a disponibilidade.</div></c:if>
<section class="panel"><h2>Novo empréstimo</h2>
<form class="form-grid" method="post" action="${pageContext.request.contextPath}/emprestimos">
<label>Livro<select name="livroId" required><option value="">Selecione um livro</option><c:forEach var="l" items="${livros}"><option value="${l.id}" ${l.disponiveis <= 0 ? 'disabled' : ''}><c:out value="${l.titulo}"/> — disponíveis: ${l.disponiveis}</option></c:forEach></select></label>
<label>Usuário<select name="usuarioId" required><option value="">Selecione um usuário</option><c:forEach var="u" items="${usuarios}"><option value="${u.id}"><c:out value="${u.nome}"/></option></c:forEach></select></label>
<div class="wide form-actions"><button class="btn primary" type="submit">Registrar empréstimo</button></div>
</form></section>
<section class="panel"><h2>Histórico de empréstimos</h2><div class="table-wrap"><table><thead><tr><th>Livro</th><th>Leitor</th><th>Retirada</th><th>Devolução</th><th>Status</th><th>Ação</th></tr></thead><tbody>
<c:forEach var="e" items="${emprestimos}"><tr><td><c:out value="${e.livro.titulo}"/></td><td><c:out value="${e.usuario.nome}"/></td><td>${e.dataEmprestimo}</td><td>${empty e.dataDevolucao ? '—' : e.dataDevolucao}</td><td><span class="status ${e.status == 'ATIVO' ? 'active' : 'done'}">${e.status}</span></td><td>
<c:if test="${e.status == 'ATIVO'}"><form method="post" action="${pageContext.request.contextPath}/emprestimos" onsubmit="return confirm('Confirmar devolução?')"><input type="hidden" name="acao" value="devolver"><input type="hidden" name="id" value="${e.id}"><button class="btn small secondary" type="submit">Registrar devolução</button></form></c:if>
<c:if test="${e.status != 'ATIVO'}">—</c:if></td></tr></c:forEach>
<c:if test="${empty emprestimos}"><tr><td colspan="6" class="empty">Nenhum empréstimo registrado.</td></tr></c:if>
</tbody></table></div></section>
<%@ include file="partials/footer.jspf" %>
