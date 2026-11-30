<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Login | Voyago</title><link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"><link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet"></head>
<body class="auth"><div class="auth-card"><a class="brand-dark" href="${pageContext.request.contextPath}/">✈ Voyago</a><span class="eyebrow">WELCOME BACK</span><h1>Sign in</h1>
<% if("1".equals(request.getParameter("registered"))){ %><div class="alert alert-success">Account created successfully.</div><% } %>
<% if(request.getAttribute("error")!=null){ %><div class="alert alert-danger"><%=request.getAttribute("error")%></div><% } %>
<form method="post" action="${pageContext.request.contextPath}/login" class="needs-validation" novalidate>
<label class="form-label">Email</label><input class="form-control mb-3" type="email" name="email" required>
<label class="form-label">Password</label><input class="form-control mb-4" type="password" name="password" required>
<button class="btn btn-accent w-100 btn-lg">Sign in</button></form>
<p class="text-center mt-4">New traveler? <a href="${pageContext.request.contextPath}/register">Create account</a></p></div>
<script src="${pageContext.request.contextPath}/js/app.js"></script></body></html>
