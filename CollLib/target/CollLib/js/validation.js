/**
 * CollLib - Client-side Form Validation
 * Enhances form validation with real-time feedback
 * JavaScript is used ONLY for UX enhancement (as per coursework requirement)
 */

document.addEventListener('DOMContentLoaded', function () {

    // ─── Registration Form Validation ────────────────────────
    var registerForm = document.getElementById('registerForm');
    if (registerForm) {
        // Real-time name validation (no numbers)
        var fullNameInput = document.getElementById('fullName');
        if (fullNameInput) {
            fullNameInput.addEventListener('input', function () {
                var value = this.value;
                if (/[0-9]/.test(value)) {
                    this.classList.add('error');
                    showFieldError(this, 'Name cannot contain numbers.');
                } else {
                    this.classList.remove('error');
                    clearFieldError(this);
                }
            });
        }

        // Real-time phone validation
        var phoneInput = document.getElementById('phone');
        if (phoneInput) {
            phoneInput.addEventListener('input', function () {
                var value = this.value.replace(/\D/g, '');
                this.value = value;
                if (value.length > 0 && (value.length < 10 || value.length > 15)) {
                    this.classList.add('error');
                    showFieldError(this, 'Phone must be 10-15 digits.');
                } else {
                    this.classList.remove('error');
                    clearFieldError(this);
                }
            });
        }

        // Password match validation
        var confirmPasswordInput = document.getElementById('confirmPassword');
        if (confirmPasswordInput) {
            confirmPasswordInput.addEventListener('input', function () {
                var password = document.getElementById('password').value;
                if (this.value !== password) {
                    this.classList.add('error');
                    showFieldError(this, 'Passwords do not match.');
                } else {
                    this.classList.remove('error');
                    clearFieldError(this);
                }
            });
        }

        // Password strength indicator
        var passwordInput = document.getElementById('password');
        if (passwordInput) {
            passwordInput.addEventListener('input', function () {
                var value = this.value;
                var strength = 0;
                if (value.length >= 8) strength++;
                if (/[a-z]/.test(value)) strength++;
                if (/[A-Z]/.test(value)) strength++;
                if (/[0-9]/.test(value)) strength++;
                if (/[@$!%*?&#]/.test(value)) strength++;

                var colors = ['', 'var(--danger)', 'var(--warning)', 'var(--warning)', 'var(--success)', 'var(--success)'];
                var labels = ['', 'Very Weak', 'Weak', 'Fair', 'Strong', 'Very Strong'];

                var indicator = this.parentElement.querySelector('.password-strength');
                if (!indicator) {
                    indicator = document.createElement('div');
                    indicator.className = 'password-strength';
                    indicator.style.cssText = 'margin-top:4px;font-size:0.75rem;font-weight:600;';
                    this.parentElement.appendChild(indicator);
                }
                indicator.textContent = labels[strength];
                indicator.style.color = colors[strength];
            });
        }

        // Form submission validation
        registerForm.addEventListener('submit', function (e) {
            var password = document.getElementById('password').value;
            var confirm = document.getElementById('confirmPassword').value;

            if (password !== confirm) {
                e.preventDefault();
                alert('Passwords do not match!');
                return false;
            }

            // Check password strength
            var pattern = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&#])[A-Za-z\d@$!%*?&#]{8,}$/;
            if (!pattern.test(password)) {
                e.preventDefault();
                alert('Password must be at least 8 characters with 1 uppercase, 1 lowercase, 1 digit, and 1 special character.');
                return false;
            }

            // Check name for numbers
            var name = document.getElementById('fullName').value;
            if (/[0-9]/.test(name)) {
                e.preventDefault();
                alert('Name cannot contain numbers.');
                return false;
            }
        });
    }

    // ─── ISBN Validation (Add Book Form) ─────────────────────
    var isbnInput = document.getElementById('isbn');
    if (isbnInput) {
        isbnInput.addEventListener('input', function () {
            var clean = this.value.replace(/[\s-]/g, '');
            if (clean.length > 0 && clean.length !== 10 && clean.length !== 13) {
                this.classList.add('error');
                showFieldError(this, 'ISBN must be 10 or 13 digits.');
            } else {
                this.classList.remove('error');
                clearFieldError(this);
            }
        });
    }

    // ─── Helper Functions ────────────────────────────────────

    function showFieldError(input, message) {
        var errorEl = input.parentElement.querySelector('.field-error');
        if (!errorEl) {
            errorEl = document.createElement('div');
            errorEl.className = 'field-error';
            errorEl.style.cssText = 'color:var(--danger);font-size:0.78rem;margin-top:4px;';
            input.parentElement.appendChild(errorEl);
        }
        errorEl.textContent = message;
    }

    function clearFieldError(input) {
        var errorEl = input.parentElement.querySelector('.field-error');
        if (errorEl) errorEl.remove();
    }
});
