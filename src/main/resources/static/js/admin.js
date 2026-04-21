// Admin page script
let allEvents = [];

document.addEventListener('DOMContentLoaded', function() {
    requireLogin();
    const user = getCurrentUser();
    
    // Check if user is admin
    if (user && user.role !== 'ADMIN') {
        alert('Access denied. Admin only.');
        window.location.href = 'index.html';
    }

    loadAdminData();
    setupFormListeners();
    setupLogout();
});

function setupFormListeners() {
    const createEventForm = document.getElementById('createEventForm');
    if (createEventForm) {
        createEventForm.addEventListener('submit', handleCreateEvent);
    }
}

function setupLogout() {
    const logoutBtn = document.getElementById('logoutBtn');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', function(e) {
            e.preventDefault();
            logout();
        });
    }
}

async function loadAdminData() {
    try {
        const events = await apiCall('/events');
        allEvents = events;
        displayManageEvents(events);
        populateEventSelects(events);
    } catch (error) {
        console.error('Error loading admin data:', error);
    }
}

function showTab(tabName) {
    // Hide all tabs
    const tabs = document.querySelectorAll('.tab-content');
    tabs.forEach(tab => tab.classList.remove('active'));

    // Hide all buttons
    const buttons = document.querySelectorAll('.tab-button');
    buttons.forEach(btn => btn.classList.remove('active'));

    // Show selected tab
    document.getElementById(tabName).classList.add('active');

    // Highlight selected button
    event.target.classList.add('active');
}

async function handleCreateEvent(e) {
    e.preventDefault();

    const eventData = {
        title: document.getElementById('title').value,
        description: document.getElementById('description').value,
        eventDate: new Date(document.getElementById('eventDate').value).toISOString(),
        location: document.getElementById('location').value,
        capacity: parseInt(document.getElementById('capacity').value),
        category: document.getElementById('category').value,
        organizer: document.getElementById('organizer').value
    };

    try {
        await apiCall('/events', 'POST', eventData);
        showMessage('createEventMessage', 'Event created successfully!', 'success');
        document.getElementById('createEventForm').reset();
        loadAdminData();
    } catch (error) {
        showMessage('createEventMessage', error.message || 'Failed to create event', 'error');
    }
}

function displayManageEvents(events) {
    const container = document.getElementById('eventsManageContainer');
    
    if (events.length === 0) {
        container.innerHTML = '<p>No events found</p>';
        return;
    }

    container.innerHTML = events.map(event => `
        <div class="event-card">
            <div class="event-card-body">
                <div class="event-card-title">${event.title}</div>
                <div class="event-card-date">${new Date(event.eventDate).toLocaleDateString()}</div>
                <div class="event-card-location">${event.location}</div>
                <div class="event-card-capacity">
                    Registered: ${event.registeredCount}/${event.capacity}
                </div>
                <button class="btn btn-primary" onclick="editEvent(${event.eventId})">Edit</button>
                <button class="btn btn-danger" onclick="deleteEvent(${event.eventId})">Delete</button>
            </div>
        </div>
    `).join('');
}

async function editEvent(eventId) {
    const event = await apiCall(`/events/${eventId}`);
    
    // Populate form with event data
    document.getElementById('title').value = event.title;
    document.getElementById('description').value = event.description;
    document.getElementById('eventDate').value = event.eventDate.replace('Z', '');
    document.getElementById('location').value = event.location;
    document.getElementById('capacity').value = event.capacity;
    document.getElementById('category').value = event.category || '';
    document.getElementById('organizer').value = event.organizer || '';

    // Switch to create-event tab
    document.querySelector('[onclick="showTab(\'create-event\')"]').click();
}

async function deleteEvent(eventId) {
    if (confirm('Are you sure you want to delete this event?')) {
        try {
            await apiCall(`/events/${eventId}`, 'DELETE');
            alert('Event deleted successfully');
            loadAdminData();
        } catch (error) {
            alert('Failed to delete event');
        }
    }
}

function populateEventSelects(events) {
    const eventSelectReg = document.getElementById('eventSelectReg');
    const eventSelectMedia = document.getElementById('eventSelectMedia');

    const options = events.map(e => `<option value="${e.eventId}">${e.title}</option>`).join('');
    eventSelectReg.innerHTML = '<option value="">Select Event</option>' + options;
    eventSelectMedia.innerHTML = '<option value="">Select Event</option>' + options;
}

async function loadEventRegistrations() {
    const eventId = document.getElementById('eventSelectReg').value;
    if (!eventId) {
        alert('Please select an event');
        return;
    }

    try {
        const registrations = await apiCall(`/registrations/event/${eventId}`);
        const container = document.getElementById('registrationsContainer');

        if (registrations.length === 0) {
            container.innerHTML = '<p>No registrations found</p>';
            return;
        }

        container.innerHTML = `
            <table style="width: 100%; border-collapse: collapse;">
                <thead>
                    <tr style="background-color: #f0f0f0;">
                        <th style="border: 1px solid #ddd; padding: 8px;">User Name</th>
                        <th style="border: 1px solid #ddd; padding: 8px;">Email</th>
                        <th style="border: 1px solid #ddd; padding: 8px;">Status</th>
                        <th style="border: 1px solid #ddd; padding: 8px;">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    ${registrations.map(reg => `
                        <tr>
                            <td style="border: 1px solid #ddd; padding: 8px;">${reg.user.name}</td>
                            <td style="border: 1px solid #ddd; padding: 8px;">${reg.user.email}</td>
                            <td style="border: 1px solid #ddd; padding: 8px;">${reg.status}</td>
                            <td style="border: 1px solid #ddd; padding: 8px;">
                                <button class="btn btn-primary" onclick="markAttendance(${reg.registrationId})">Mark Attended</button>
                            </td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        `;
    } catch (error) {
        alert('Error loading registrations');
    }
}

async function markAttendance(registrationId) {
    try {
        await apiCall(`/registrations/${registrationId}/status`, 'PATCH', { status: 'ATTENDED' });
        alert('Attendance marked successfully');
        const eventId = document.getElementById('eventSelectReg').value;
        loadEventRegistrations();
    } catch (error) {
        alert('Failed to mark attendance');
    }
}

async function uploadMedia() {
    const eventId = document.getElementById('eventSelectMedia').value;
    const file = document.getElementById('mediaFile').files[0];
    const fileType = document.getElementById('fileType').value;
    const mediaName = document.getElementById('mediaName').value;

    if (!eventId || !file) {
        alert('Please select an event and file');
        return;
    }

    const formData = new FormData();
    formData.append('file', file);
    formData.append('eventId', eventId);
    formData.append('fileType', fileType);
    formData.append('mediaName', mediaName);

    try {
        const response = await fetch(`${API_URL}/media/upload?eventId=${eventId}&fileType=${fileType}&mediaName=${mediaName || ''}`, {
            method: 'POST',
            body: formData
        });

        if (!response.ok) throw new Error('Upload failed');

        alert('Media uploaded successfully');
        document.getElementById('mediaFile').value = '';
        document.getElementById('mediaName').value = '';
        loadEventMedia();
    } catch (error) {
        alert('Upload failed: ' + error.message);
    }
}

async function loadEventMedia() {
    const eventId = document.getElementById('eventSelectMedia').value;
    if (!eventId) {
        alert('Please select an event');
        return;
    }

    try {
        const media = await apiCall(`/media/event/${eventId}`);
        const container = document.getElementById('mediaContainer');

        if (media.length === 0) {
            container.innerHTML = '<p>No media found</p>';
            return;
        }

        container.innerHTML = `
            <table style="width: 100%; border-collapse: collapse;">
                <thead>
                    <tr style="background-color: #f0f0f0;">
                        <th style="border: 1px solid #ddd; padding: 8px;">Media Name</th>
                        <th style="border: 1px solid #ddd; padding: 8px;">Type</th>
                        <th style="border: 1px solid #ddd; padding: 8px;">Upload Date</th>
                        <th style="border: 1px solid #ddd; padding: 8px;">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    ${media.map(m => `
                        <tr>
                            <td style="border: 1px solid #ddd; padding: 8px;">${m.mediaName || 'N/A'}</td>
                            <td style="border: 1px solid #ddd; padding: 8px;">${m.fileType}</td>
                            <td style="border: 1px solid #ddd; padding: 8px;">${new Date(m.uploadDate).toLocaleDateString()}</td>
                            <td style="border: 1px solid #ddd; padding: 8px;">
                                <button class="btn btn-danger" onclick="deleteMedia(${m.mediaId})">Delete</button>
                            </td>
                        </tr>
                    `).join('')}
                </tbody>
            </table>
        `;
    } catch (error) {
        alert('Error loading media');
    }
}

async function deleteMedia(mediaId) {
    if (confirm('Are you sure you want to delete this media?')) {
        try {
            await apiCall(`/media/${mediaId}`, 'DELETE');
            alert('Media deleted successfully');
            loadEventMedia();
        } catch (error) {
            alert('Failed to delete media');
        }
    }
}
