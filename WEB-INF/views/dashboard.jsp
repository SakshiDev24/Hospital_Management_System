<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hospital Management Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="dashboard-layout">

    <!-- SIDEBAR -->
    <aside class="sidebar">

        <div class="brand">
            <div class="brand-icon">✚</div>
            <div>
                <h2>CarePoint</h2>
                <span>Hospital Management</span>
            </div>
        </div>

        <p class="nav-heading">MAIN MENU</p>

        <nav class="side-nav">
            <a href="#overview" class="nav-link active">▦ Dashboard</a>
            <a href="#people" class="nav-link">♙ People</a>
            <a href="#operations" class="nav-link">▣ Operations</a>
            <a href="#clinical" class="nav-link">⚕ Clinical Care</a>
            <a href="#laboratory" class="nav-link">⚗ Laboratory</a>
            <a href="#billing" class="nav-link">₹ Billing</a>
        </nav>

        <div class="sidebar-bottom">

            <div class="sidebar-note">
                <span>✚</span>
                <p>Healthcare management made simpler.</p>
            </div>

            <form method="post"
                  action="${pageContext.request.contextPath}/logout">

                <input type="hidden" name="csrf"
                       value="${sessionScope.csrf}">

                <button type="submit" class="logout-button">
                    ⇥ Logout
                </button>
            </form>

        </div>
    </aside>


    <!-- MAIN CONTENT -->
    <main class="main-content" id="overview">

        <!-- HEADER -->
        <header class="topbar">

            <div>
                <p class="eyebrow">HOSPITAL ADMINISTRATION</p>
                <h1>Dashboard</h1>

                <p class="welcome-text">
                    Welcome! Manage your hospital activities from one place.
                </p>
            </div>

            <div class="admin-badge">
                <span class="admin-avatar">A</span>

                <div>
                    <strong>Administrator</strong>
                    <small>Admin Panel</small>
                </div>
            </div>

        </header>


        <!-- SUMMARY CARDS -->
        <section class="summary-grid">

            <div class="summary-card">
                <div class="summary-icon blue">▦</div>
                <div>
                    <p>Total Modules</p>
                    <h2>23</h2>
                    <span>Available sections</span>
                </div>
            </div>

            <div class="summary-card">
                <div class="summary-icon green">♙</div>
                <div>
                    <p>People Management</p>
                    <h2>05</h2>
                    <span>People-related modules</span>
                </div>
            </div>

            <div class="summary-card">
                <div class="summary-icon purple">⚕</div>
                <div>
                    <p>Clinical Services</p>
                    <h2>07</h2>
                    <span>Care and treatment</span>
                </div>
            </div>

            <div class="summary-card">
                <div class="summary-icon orange">₹</div>
                <div>
                    <p>Billing Services</p>
                    <h2>03</h2>
                    <span>Invoices and payments</span>
                </div>
            </div>

        </section>


        <!-- HOSPITAL MODULES -->
        <section class="modules-area">

            <div class="section-heading">

                <div>
                    <p class="eyebrow">WORKSPACE</p>
                    <h2>Hospital Modules</h2>
                    <p>Choose a module to manage its records.</p>
                </div>

                <input type="search"
                       id="moduleSearch"
                       placeholder="Search modules..."
                       aria-label="Search hospital modules">

            </div>


            <!-- PEOPLE MANAGEMENT -->
            <section class="module-section" id="people">

                <h3>♙ People Management</h3>

                <div class="module-grid">

                    <a class="module-card" data-search="role roles"
                       href="${pageContext.request.contextPath}/roles">
                        <span class="module-icon">🔐</span>
                        <span>
                            <strong>Role</strong>
                            <small>Manage roles</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="patient patients"
                       href="${pageContext.request.contextPath}/patients">
                        <span class="module-icon">🧑</span>
                        <span>
                            <strong>Patients</strong>
                            <small>Patient records</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="department departments"
                       href="${pageContext.request.contextPath}/departments">
                        <span class="module-icon">🏢</span>
                        <span>
                            <strong>Departments</strong>
                            <small>Hospital departments</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="doctor doctors"
                       href="${pageContext.request.contextPath}/doctors">
                        <span class="module-icon">👨‍⚕️</span>
                        <span>
                            <strong>Doctors</strong>
                            <small>Doctor information</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="staff"
                       href="${pageContext.request.contextPath}/staff">
                        <span class="module-icon">👥</span>
                        <span>
                            <strong>Staff</strong>
                            <small>Staff records</small>
                        </span>
                        <b>→</b>
                    </a>

                </div>
            </section>


            <!-- HOSPITAL OPERATIONS -->
            <section class="module-section" id="operations">

                <h3>▣ Hospital Operations</h3>

                <div class="module-grid">

                    <a class="module-card" data-search="appointment appointments"
                       href="${pageContext.request.contextPath}/appointments">
                        <span class="module-icon">📅</span>
                        <span>
                            <strong>Appointments</strong>
                            <small>Manage appointments</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="doctor schedule"
                       href="${pageContext.request.contextPath}/doctor_schedules">
                        <span class="module-icon">🗓️</span>
                        <span>
                            <strong>Doctor Schedule</strong>
                            <small>Doctor availability</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="room rooms"
                       href="${pageContext.request.contextPath}/rooms">
                        <span class="module-icon">🚪</span>
                        <span>
                            <strong>Rooms</strong>
                            <small>Room management</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="bed beds"
                       href="${pageContext.request.contextPath}/beds">
                        <span class="module-icon">🛏️</span>
                        <span>
                            <strong>Beds</strong>
                            <small>Bed availability</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="admission admissions"
                       href="${pageContext.request.contextPath}/admissions">
                        <span class="module-icon">🏥</span>
                        <span>
                            <strong>Admissions</strong>
                            <small>Patient admissions</small>
                        </span>
                        <b>→</b>
                    </a>

                </div>
            </section>


            <!-- CLINICAL CARE -->
            <section class="module-section" id="clinical">

                <h3>⚕ Clinical Care</h3>

                <div class="module-grid">

                    <a class="module-card" data-search="vital vitals"
                       href="${pageContext.request.contextPath}/vitals">
                        <span class="module-icon">❤️</span>
                        <span>
                            <strong>Vitals</strong>
                            <small>Patient vital records</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="medical record"
                       href="${pageContext.request.contextPath}/medical_records">
                        <span class="module-icon">📋</span>
                        <span>
                            <strong>Medical Records</strong>
                            <small>Patient history</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="disease diseases"
                       href="${pageContext.request.contextPath}/diseases">
                        <span class="module-icon">🦠</span>
                        <span>
                            <strong>Diseases</strong>
                            <small>Disease information</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="diagnosis diagnoses"
                       href="${pageContext.request.contextPath}/diagnoses">
                        <span class="module-icon">🩺</span>
                        <span>
                            <strong>Diagnosis</strong>
                            <small>Patient diagnosis</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="medicine medicines"
                       href="${pageContext.request.contextPath}/medicines">
                        <span class="module-icon">💊</span>
                        <span>
                            <strong>Medicines</strong>
                            <small>Medicine records</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="prescription prescriptions"
                       href="${pageContext.request.contextPath}/prescriptions">
                        <span class="module-icon">📝</span>
                        <span>
                            <strong>Prescriptions</strong>
                            <small>Manage prescriptions</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="prescription item"
                       href="${pageContext.request.contextPath}/prescription_items">
                        <span class="module-icon">📄</span>
                        <span>
                            <strong>Prescription Items</strong>
                            <small>Prescription details</small>
                        </span>
                        <b>→</b>
                    </a>

                </div>
            </section>


            <!-- LABORATORY -->
            <section class="module-section" id="laboratory">

                <h3>⚗ Laboratory</h3>

                <div class="module-grid">

                    <a class="module-card" data-search="lab test tests"
                       href="${pageContext.request.contextPath}/lab_tests">
                        <span class="module-icon">🧪</span>
                        <span>
                            <strong>Lab Tests</strong>
                            <small>Test information</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="lab order orders"
                       href="${pageContext.request.contextPath}/lab_orders">
                        <span class="module-icon">🔬</span>
                        <span>
                            <strong>Lab Orders</strong>
                            <small>Manage lab orders</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="lab order item"
                       href="${pageContext.request.contextPath}/lab_order_items">
                        <span class="module-icon">📑</span>
                        <span>
                            <strong>Lab Order Items</strong>
                            <small>Test details</small>
                        </span>
                        <b>→</b>
                    </a>

                </div>
            </section>


            <!-- BILLING -->
            <section class="module-section" id="billing">

                <h3>₹ Billing and Payments</h3>

                <div class="module-grid">

                    <a class="module-card" data-search="invoice invoices"
                       href="${pageContext.request.contextPath}/invoices">
                        <span class="module-icon">🧾</span>
                        <span>
                            <strong>Invoices</strong>
                            <small>Manage invoices</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="invoice item"
                       href="${pageContext.request.contextPath}/invoice_items">
                        <span class="module-icon">📃</span>
                        <span>
                            <strong>Invoice Items</strong>
                            <small>Invoice details</small>
                        </span>
                        <b>→</b>
                    </a>

                    <a class="module-card" data-search="payment payments"
                       href="${pageContext.request.contextPath}/payments">
                        <span class="module-icon">💳</span>
                        <span>
                            <strong>Payments</strong>
                            <small>Payment records</small>
                        </span>
                        <b>→</b>
                    </a>

                </div>
            </section>

            <p class="no-results" id="noResults" hidden>
                No matching modules found.
            </p>

        </section>


        <!-- FOOTER -->
        <footer class="footer">
            Hospital Management System
            <span>•</span>
            Admin Dashboard
        </footer>

    </main>
</div>


<!-- MODULE SEARCH -->
<script>
    const searchBox = document.getElementById("moduleSearch");
    const moduleCards = document.querySelectorAll(".module-card");
    const moduleSections = document.querySelectorAll(".module-section");
    const noResults = document.getElementById("noResults");

    searchBox.addEventListener("input", function () {

        const query = this.value.toLowerCase().trim();
        let visibleCount = 0;

        moduleCards.forEach(function (card) {

            const searchableText =
                (card.dataset.search + " " + card.innerText).toLowerCase();

            const matches = searchableText.includes(query);

            card.hidden = !matches;

            if (matches) {
                visibleCount++;
            }
        });

        moduleSections.forEach(function (section) {

            const visibleCards = section.querySelectorAll(
                ".module-card:not([hidden])"
            );

            section.hidden = visibleCards.length === 0;
        });

        noResults.hidden = visibleCount !== 0;
    });
</script>

</body>
</html>