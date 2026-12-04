<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="partials/header.jspf" %>
<section class="hero">
  <div><p class="eyebrow">VISÃO GERAL</p><h1>Bem-vindo ao Biblioteca Fácil</h1><p>Gerencie o acervo, os leitores e as movimentações em um só lugar.</p></div>
  <span class="hero-mark">BF</span>
</section>
<section class="stats">
  <article class="stat"><span>Livros cadastrados</span><strong>${totalLivros}</strong></article>
  <article class="stat"><span>Usuários cadastrados</span><strong>${totalUsuarios}</strong></article>
  <article class="stat"><span>Empréstimos ativos</span><strong>${emprestimosAtivos}</strong></article>
  <article class="stat"><span>Exemplares disponíveis</span><strong>${totalDisponiveis}</strong></article>
</section>
<section class="panel"><h2>Acesso rápido</h2><div class="quick-links">
  <a class="quick" href="${pageContext.request.contextPath}/livros">＋ Cadastrar e consultar livros</a>
  <a class="quick" href="${pageContext.request.contextPath}/usuarios">＋ Cadastrar e consultar usuários</a>
  <a class="quick" href="${pageContext.request.contextPath}/emprestimos">⇄ Registrar empréstimo ou devolução</a>
</div></section>
<%@ include file="partials/footer.jspf" %>
