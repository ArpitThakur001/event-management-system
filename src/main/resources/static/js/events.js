// Events page script
let currentEventId = null;
const modal = document.getElementById('eventModal');
const closeBtn = document.querySelector('.close');

document.addEventListener('DOMContentLoaded', function() {
    loadAllEvents();
    setupModalClose();
});

function setupModalClose() {
    closeBtn.onclick = function() {
        modal.style.display = 'none';
    }
    window.onclick = function(event) {
        if (event.target == modal) {
            modal.style.display = 'none';
        }
    }
}

async function loadAllEvents() {
    try {
        const events = await apiCall('/events');
        displayEvents(events);
    } catch (error) {
        document.getElementById('eventsContainer').innerHTML = '<p>Error loading events</p>';
    }
}

async function loadUpcomingEvents() {
    try {
        const events = await apiCall('/events/upcoming');
        displayEvents(events);
    } catch (error) {
        document.getElementById('eventsContainer').innerHTML = '<p>Error loading events</p>';
    }
}

async function loadPastEvents() {
    try {
        const events = await apiCall('/events/past');
        displayEvents(events);
    } catch (error) {
        document.getElementById('eventsContainer').innerHTML = '<p>Error loading events</p>';
    }
}

function displayEvents(events) {
    const container = document.getElementById('eventsContainer');
    
    if (events.length === 0) {
        container.innerHTML = '<p>No events found</p>';
        return;
    }

    container.innerHTML = events.map(event => `
        <div class="event-card" onclick="showEventDetails(${event.eventId})">
            <div class="event-card-body">
                <div class="event-card-title">${event.title}</div>
                <div class="event-card-date">${new Date(event.eventDate).toLocaleDateString()}</div>
                <div class="event-card-location">📍 ${event.location}</div>
                <div class="event-card-capacity">
                    Registered: ${event.registeredCount}/${event.capacity}
                </div>
            </div>
        </div>
    `).join('');
}

async function showEventDetails(eventId) {
    try {
        const event = await apiCall(`/events/${eventId}`);
        currentEventId = eventId;
        
        const user = getCurrentUser();
        const isRegistered = user ? 
            await apiCall(`/registrations/check?userId=${user.userId}&eventId=${eventId}`)
                .then(r => r.isRegistered)
                .catch(() => false) : false;

        const eventDetailsHtml = `
            <h2>${event.title}</h2>
            <p><strong>Date:</strong> ${new Date(event.eventDate).toLocaleString()}</p>
            <p><strong>Location:</strong> ${event.location}</p>
            <p><strong>Category:</strong> ${event.category || 'N/A'}</p>
            <p><strong>Organizer:</strong> ${event.organizer || 'N/A'}</p>
            <p><strong>Capacity:</strong> ${event.registeredCount}/${event.capacity}</p>
            <p><strong>Status:</strong> ${event.status}</p>
            <p><strong>Description:</strong></p>
            <p>${event.description}</p>
        `;

        document.getElementById('eventDetails').innerHTML = eventDetailsHtml;

        const registerBtn = document.getElementById('registerBtn');
        if (isRegistered) {
            registerBtn.textContent = 'Already Registered';
            registerBtn.disabled = true;
        } else if (event.registeredCount >= event.capacity) {
            registerBtn.textContent = 'Event Full';
            registerBtn.disabled = true;
        } else {
            registerBtn.textContent = 'Register';
            registerBtn.disabled = false;
        }

        modal.style.display = 'block';
    } catch (error) {
        alert('Error loading event details');
    }
}

async function registerForEvent() {
    if (!isLoggedIn()) {
        alert('Please log in to register for events');
        window.location.href = 'login.html';
        return;
    }

    const user = getCurrentUser();
    const registrationData = {
        userId: user.userId,
        eventId: currentEventId
    };

    try {
        await apiCall('/registrations', 'POST', registrationData);
        alert('Successfully registered for event!');
        modal.style.display = 'none';
        loadAllEvents();
    } catch (error) {
        alert(error.message || 'Registration failed');
    }
}

function filterEvents() {
    const searchTerm = document.getElementById('searchBox').value.toLowerCase();
    const cards = document.querySelectorAll('.event-card');
    
    cards.forEach(card => {
        const title = card.querySelector('.event-card-title').textContent.toLowerCase();
        const location = card.querySelector('.event-card-location').textContent.toLowerCase();
        
        if (title.includes(searchTerm) || location.includes(searchTerm)) {
            card.style.display = 'block';
        } else {
            card.style.display = 'none';
        }
    });
}
