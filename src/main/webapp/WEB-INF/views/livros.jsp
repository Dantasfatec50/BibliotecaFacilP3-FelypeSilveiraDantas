<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="partials/header.jspf" %>
<div class="page-heading"><div><p class="eyebrow">ACERVO</p><h1>Livros</h1><p>Cadastre e mantenha os exemplares da biblioteca.</p></div></div>
<c:if test="${not empty param.sucesso}"><div class="alert success">Operação realizada com sucesso (${param.sucesso}).</div></c:if>
<c:if test="${not empty param.erro}"><div class="alert error">
<c:choose><c:when test="${param.erro == 'duplicado'}">Este ISBN já está cadastrado.</c:when><c:when test="${param.erro == 'vinculado'}">O livro possui empréstimos vinculados e não pode ser excluído.</c:when><c:otherwise>Não foi possível concluir. Confira os dados informados.</c:otherwise></c:choose>
</div></c:if>
<section class="panel">
<h2>${empty livro ? 'Cadastrar livro' : 'Editar livro'}</h2>
<form class="form-grid" method="post" action="${pageContext.request.contextPath}/livros">
<input type="hidden" name="acao" value="${empty livro ? 'cadastrar' : 'atualizar'}">
<c:if test="${not empty livro}"><input type="hidden" name="id" value="${livro.id}"></c:if>
<label class="wide">Título<input name="titulo" maxlength="150" required value="<c:out value='${livro.titulo}'/>"></label>
<label>Autor<input name="autor" maxlength="120" required value="<c:out value='${livro.autor}'/>"></label>
<label>ISBN<input name="isbn" maxlength="20" value="<c:out value='${livro.isbn}'/>"></label>
<label>Ano de publicação<input type="number" name="ano" min="1" max="2100" required value="${livro.anoPublicacao}"></label>
<label>Quantidade total<input type="number" name="quantidade" min="1" required value="${livro.quantidade}"></label>
<div class="wide form-actions"><button class="btn primary" type="submit">${empty livro ? 'Cadastrar livro' : 'Salvar alterações'}</button><c:if test="${not empty livro}"><a class="btn secondary" href="${pageContext.request.contextPath}/livros">Cancelar</a></c:if></div>
</form></section>
<section class="panel"><div class="section-title"><h2>Acervo cadastrado</h2><span class="muted">${livros.size()} registro(s)</span></div>
<div class="table-wrap"><table><thead><tr><th>Título</th><th>Autor</th><th>ISBN</th><th>Ano</th><th>Disponíveis</th><th>Ações</th></tr></thead><tbody>
<c:forEach var="l" items="${livros}"><tr><td><strong><c:out value="${l.titulo}"/></strong></td><td><c:out value="${l.autor}"/></td><td><c:out value="${l.isbn}"/></td><td>${l.anoPublicacao}</td><td>${l.disponiveis} / ${l.quantidade}</td><td class="actions"><a class="text-link" href="${pageContext.request.contextPath}/livros?acao=editar&id=${l.id}">Editar</a>
<form method="post" action="${pageContext.request.contextPath}/livros" onsubmit="return confirm('Excluir este livro?')"><input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${l.id}"><button class="link-danger" type="submit">Excluir</button></form></td></tr></c:forEach>
<c:if test="${empty livros}"><tr><td colspan="6" class="empty">Nenhum livro cadastrado.</td></tr></c:if>
</tbody></table></div></section>
<%@ include file="partials/footer.jspf" %>
