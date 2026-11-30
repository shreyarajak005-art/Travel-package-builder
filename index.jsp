<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head>
<meta charset="UTF-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Voyago | Travel Package Builder</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet"></head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark nav-dark"><div class="container">
<a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">✈ Voyago</a>
<div class="ms-auto"><a class="btn btn-outline-light me-2" href="${pageContext.request.contextPath}/login">Login</a><a class="btn btn-accent" href="${pageContext.request.contextPath}/register">Get Started</a></div>
</div></nav>
<section class="hero"><div class="container"><div class="row align-items-center">
<div class="col-lg-7"><span class="eyebrow">TRAVEL • DISCOVER • EXPERIENCE</span><h1>Build your next<br><span>great escape.</span></h1><p class="lead">Discover curated travel packages, compare destinations and manage your bookings in one simple platform.</p>
<a class="btn btn-accent btn-lg me-2" href="${pageContext.request.contextPath}/packages">Explore packages</a>
<a class="btn btn-light btn-lg" href="${pageContext.request.contextPath}/register">Create account</a></div>
<div class="col-lg-5"><div class="hero-photo"><img src="https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?auto=format&fit=crop&w=1000&q=80" alt="Travel"></div></div>
</div></div></section>
<section class="container py-5"><div class="text-center mb-4"><span class="eyebrow">WHY VOYAGO</span><h2>Everything for your trip</h2></div>
<div class="row g-4"><div class="col-md-4"><div class="feature"><div>🧭</div><h4>Curated packages</h4><p>Ready-to-book itineraries for popular destinations.</p></div></div>
<div class="col-md-4"><div class="feature"><div>🧳</div><h4>Easy booking</h4><p>Choose dates and travelers and confirm your trip in seconds.</p></div></div>
<div class="col-md-4"><div class="feature"><div>📋</div><h4>Booking management</h4><p>View your trips and booking details from one dashboard.</p></div></div></div></section>
</body></html>
