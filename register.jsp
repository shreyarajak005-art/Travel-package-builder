<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Register | Voyago</title><link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"><link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet"></head>
<body class="auth"><div class="auth-card"><a class="brand-dark" href="${pageContext.request.contextPath}/">✈ Voyago</a><span class="eyebrow">START YOUR JOURNEY</span><h1>Create account</h1>
<% if(request.getAttribute("error")!=null){ %><div class="alert alert-danger"><%=request.getAttribute("error")%></div><% } %>
<form method="post" action="${pageContext.request.contextPath}/register" class="needs-validation" novalidate>
<label class="form-label">Full name</label><input class="form-control mb-3" name="name" required maxlength="100">
<label class="form-label">Email</label><input class="form-control mb-3" type="email" name="email" required maxlength="150">
<label class="form-label">Password</label><input class="form-control mb-4" type="password" name="password" minlength="8" required>
<button class="btn btn-accent w-100 btn-lg">Create account</button></form>
<p class="text-center mt-4">Already registered? <a href="${pageContext.request.contextPath}/login">Sign in</a></p></div>
<script src="${pageContext.request.contextPath}/js/app.js"></script></body></html>
