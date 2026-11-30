<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Admin | Voyago</title><link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"><link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet"></head>
<body><nav class="navbar nav-dark"><div class="container"><a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">✈ Voyago Admin</a><a class="text-white" href="${pageContext.request.contextPath}/logout">Logout</a></div></nav>
<main class="container py-5"><span class="eyebrow">ADMINISTRATION</span><h1>Package builder</h1><p class="text-muted">Create travel packages from the admin workspace.</p>
<div class="admin-box mt-4"><form method="post" action="${pageContext.request.contextPath}/admin"><input type="hidden" name="action" value="create"><div class="row g-3">
<div class="col-md-6"><label class="form-label">Package title</label><input class="form-control" name="title" required></div>
<div class="col-md-6"><label class="form-label">Destination</label><input class="form-control" name="destination" required></div>
<div class="col-12"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="4" required></textarea></div>
<div class="col-md-3"><label class="form-label">Days</label><input class="form-control" type="number" name="days" min="1" required></div>
<div class="col-md-3"><label class="form-label">Price</label><input class="form-control" type="number" name="price" min="0" step="0.01" required></div>
<div class="col-md-3"><label class="form-label">Seats</label><input class="form-control" type="number" name="seats" min="1" required></div>
<div class="col-md-3"><label class="form-label">Image URL</label><input class="form-control" name="image"></div>
<div class="col-12"><button class="btn btn-accent">Create package</button></div></div></form></div></main></body></html>
