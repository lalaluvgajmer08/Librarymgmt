/**
 * CollLib - UI Interactions
 * Minimal JavaScript for sidebar toggle and UI enhancements
 * Core functionality is handled by Java/JSP server-side
 */

// ─── Sidebar Toggle (Mobile) ────────────────────────────────
function toggleSidebar() {
    var sidebar = document.getElementById('sidebar');
    var overlay = document.getElementById('sidebarOverlay');

    if (sidebar) {
        sidebar.classList.toggle('open');
    }
    if (overlay) {
        overlay.classList.toggle('active');
    }
}

// ─── Alert Auto-dismiss ─────────────────────────────────────
document.addEventListener('DOMContentLoaded', function () {
    // Auto-dismiss alerts after 5 seconds
    var alerts = document.querySelectorAll('.alert');
    alerts.forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = 'opacity 0.3s ease, transform 0.3s ease';
            alert.style.opacity = '0';
            alert.style.transform = 'translateY(-10px)';
            setTimeout(function () { alert.remove(); }, 300);
        }, 5000);
    });

    // ─── Confirm Delete Actions ─────────────────────────────
    var deleteButtons = document.querySelectorAll('[data-confirm]');
    deleteButtons.forEach(function (btn) {
        btn.addEventListener('click', function (e) {
            if (!confirm(this.getAttribute('data-confirm'))) {
                e.preventDefault();
            }
        });
    });

    // ─── Active Nav Item ────────────────────────────────────
    var currentPath = window.location.pathname;
    var navItems = document.querySelectorAll('.nav-item');
    navItems.forEach(function (item) {
        if (item.getAttribute('href') === currentPath) {
            item.classList.add('active');
        }
    });

    // ─── Smooth scroll for anchors ──────────────────────────
    document.querySelectorAll('a[href^="#"]').forEach(function (anchor) {
        anchor.addEventListener('click', function (e) {
            e.preventDefault();
            var target = document.querySelector(this.getAttribute('href'));
            if (target) {
                target.scrollIntoView({ behavior: 'smooth', block: 'start' });
            }
        });
    });

    // ─── Table Row Hover Effect ─────────────────────────────
    document.querySelectorAll('table tbody tr').forEach(function (row) {
        row.style.cursor = 'default';
    });
});

// ─── Close sidebar on overlay click (mobile) ────────────────
document.addEventListener('click', function (e) {
    var sidebar = document.getElementById('sidebar');
    var hamburger = document.getElementById('hamburgerBtn');

    if (sidebar && sidebar.classList.contains('open')) {
        if (!sidebar.contains(e.target) && e.target !== hamburger) {
            toggleSidebar();
        }
    }
});
