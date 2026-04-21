// Register page script
document.addEventListener('DOMContentLoaded', function() {
    const registrationForm = document.getElementById('registrationForm');
    if (registrationForm) {
        registrationForm.addEventListener('submit', handleRegistration);
    }
});

async function handleRegistration(e) {
    e.preventDefault();

    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    const phone = document.getElementById('phone').value || null;
    const address = document.getElementById('address').value || null;

    const userData = {
        name,
        email,
        password,
        phone,
        address,
        role: 'USER'
    };

    try {
        const response = await apiCall('/users/register', 'POST', userData);
        showMessage('message', 'Registration successful! Redirecting to login...', 'success');
        setTimeout(() => {
            window.location.href = 'login.html';
        }, 2000);
    } catch (error) {
        showMessage('message', error.message || 'Registration failed', 'error');
    }
}
