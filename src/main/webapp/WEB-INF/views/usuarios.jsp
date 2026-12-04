<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="partials/header.jspf" %>
<div class="page-heading"><div><p class="eyebrow">LEITORES</p><h1>Usuários</h1><p>Cadastro dos leitores da biblioteca.</p></div></div>
<c:if test="${not empty param.sucesso}"><div class="alert success">Operação realizada com sucesso.</div></c:if>
<c:if test="${not empty param.erro}"><div class="alert error"><c:choose><c:when test="${param.erro == 'duplicado'}">Este e-mail já está cadastrado.</c:when><c:when test="${param.erro == 'vinculado'}">O usuário possui empréstimos vinculados e não pode ser excluído.</c:when><c:otherwise>Confira os dados informados.</c:otherwise></c:choose></div></c:if>
<section class="panel"><h2>${empty usuario ? 'Cadastrar usuário' : 'Editar usuário'}</h2>
<form class="form-grid" method="post" action="${pageContext.request.contextPath}/usuarios">
<input type="hidden" name="acao" value="${empty usuario ? 'cadastrar' : 'atualizar'}"><c:if test="${not empty usuario}"><input type="hidden" name="id" value="${usuario.id}"></c:if>
<label>Nome completo<input name="nome" maxlength="120" required value="<c:out value='${usuario.nome}'/>"></label>
<label>E-mail<input type="email" name="email" maxlength="150" required value="<c:out value='${usuario.email}'/>"></label>
<label>Telefone<input name="telefone" maxlength="30" value="<c:out value='${usuario.telefone}'/>"></label>
<div class="wide form-actions"><button class="btn primary" type="submit">${empty usuario ? 'Cadastrar usuário' : 'Salvar alterações'}</button><c:if test="${not empty usuario}"><a class="btn secondary" href="${pageContext.request.contextPath}/usuarios">Cancelar</a></c:if></div>
</form></section>
<section class="panel"><div class="section-title"><h2>Usuários cadastrados</h2><span class="muted">${usuarios.size()} registro(s)</span></div>
<div class="table-wrap"><table><thead><tr><th>Nome</th><th>E-mail</th><th>Telefone</th><th>Ações</th></tr></thead><tbody>
<c:forEach var="u" items="${usuarios}"><tr><td><strong><c:out value="${u.nome}"/></strong></td><td><c:out value="${u.email}"/></td><td><c:out value="${u.telefone}"/></td><td class="actions"><a class="text-link" href="${pageContext.request.contextPath}/usuarios?acao=editar&id=${u.id}">Editar</a>
<form method="post" action="${pageContext.request.contextPath}/usuarios" onsubmit="return confirm('Excluir este usuário?')"><input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${u.id}"><button class="link-danger" type="submit">Excluir</button></form></td></tr></c:forEach>
<c:if test="${empty usuarios}"><tr><td colspan="4" class="empty">Nenhum usuário cadastrado.</td></tr></c:if>
</tbody></table></div></section>
<%@ include file="partials/footer.jspf" %>
