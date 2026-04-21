// Login page script
document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }
});

async function handleLogin(e) {
    e.preventDefault();

    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;

    const credentials = {
        email,
        password
    };

    try {
        const response = await apiCall('/users/login', 'POST', credentials);
        setCurrentUser(response.user);
        showMessage('message', 'Login successful! Redirecting...', 'success');
        setTimeout(() => {
            // Check if user is admin
            if (response.user.role === 'ADMIN') {
                window.location.href = 'admin.html';
            } else {
                window.location.href = 'events.html';
            }
        }, 2000);
    } catch (error) {
        showMessage('message', error.message || 'Login failed', 'error');
    }
}
