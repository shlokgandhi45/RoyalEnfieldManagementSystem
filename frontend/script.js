/* =============================================
   ROYAL ENFIELD — script.js
   ============================================= */

const BASE_URL = 'http://localhost:9090';

/* 🔥 IMAGE MAPPING (ADDED) */
const bikeImages = {
  "Classic 350": "assets/images/classic350.png",
  "Standard 350": "assets/images/standard350.png",
  "Hunter 350": "assets/images/hunter350.png",
  "Meteor 350": "assets/images/meteor350.png",
  "Super Meteor 650": "assets/images/supermeteor650.jpg",
  "Himalayan 450": "assets/images/himalayan450.png",
  "Guerrilla 450": "assets/images/guerrilla450.jpg",
  "Continental GT 650": "assets/images/gt650.jpg"
};

/* ────────────────────────────────────────────
   API
──────────────────────────────────────────── */
async function fetchBikes() {
  const res = await fetch(`${BASE_URL}/bikes`);
  if (!res.ok) throw new Error('Failed to fetch bikes');
  return res.json();
}

async function fetchBookings() {
  const res = await fetch(`${BASE_URL}/bookings`);
  if (!res.ok) throw new Error('Failed to fetch bookings');
  return res.json();
}

async function submitBooking(data) {
  const res = await fetch(`${BASE_URL}/book`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });
  const json = await res.json();
  if (!res.ok) throw new Error(json.error || 'Booking failed');
  return json;
}

/* ────────────────────────────────────────────
   STATE
──────────────────────────────────────────── */
let allBikes = [];
let activeFilter = 'All';
let bookingBike = null;

/* ────────────────────────────────────────────
   NAVIGATION
──────────────────────────────────────────── */
function showSection(id) {
  document.querySelectorAll('.section').forEach(s => s.classList.remove('active'));
  document.querySelectorAll('.nav-link').forEach(l => l.classList.remove('active'));
  document.getElementById(id).classList.add('active');
  const link = document.querySelector(`.nav-link[data-sec="${id}"]`);
  if (link) link.classList.add('active');

  if (id === 'sec-fleet') initFleet();
  if (id === 'sec-history') initHistory();
}

/* ────────────────────────────────────────────
   FLEET (HOME)
──────────────────────────────────────────── */
async function initFleet() {
  showSkeletons();
  try {
    const data = await fetchBikes();
    // ensure no undefined booked
    allBikes = data.map(b => ({
      ...b,
      booked: b.booked || false
    }));
    renderBikes(getFiltered());
    updateCount();
  } catch {
    showFleetError();
  }
}

function getFiltered() {
  if (activeFilter === 'All') return allBikes;
  return allBikes.filter(b => b.type === activeFilter);
}

function updateCount() {
  const count = getFiltered().length;
  const el = document.getElementById('bike-count');
  if (el) el.innerHTML = `Showing <span>${count}</span> model${count !== 1 ? 's' : ''}`;
}

function showSkeletons(n = 6) {
  const grid = document.getElementById('bike-grid');
  grid.innerHTML = Array.from({ length: n }, () => `
    <div class="bike-card skeleton-card">
      <div class="skel skel-img"></div>
      <div class="card-body">
        <div class="skel skel-tag"></div>
        <div class="skel skel-title"></div>
        <div class="skel skel-text"></div>
        <div class="skel skel-text s"></div>
        <div class="skel skel-btn"></div>
      </div>
    </div>`).join('');
}

function showFleetError() {
  document.getElementById('bike-grid').innerHTML = `
    <div style="grid-column:1/-1;text-align:center;padding:80px 24px;">
      <i class="fas fa-server" style="font-size:44px;color:var(--text-muted);display:block;margin-bottom:18px;"></i>
      <p style="color:var(--text-secondary);margin-bottom:20px;">
        Could not reach the backend server.<br>
        Make sure it is running at <code style="color:var(--gold)">http://localhost:9090</code>
      </p>
      <button class="btn btn-outline btn-sm" onclick="initFleet()">
        <i class="fas fa-redo"></i> Retry
      </button>
    </div>`;
}

function renderBikes(bikes) {
  const grid = document.getElementById('bike-grid');
  if (!bikes || bikes.length === 0) {
    grid.innerHTML = `
      <div style="grid-column:1/-1;text-align:center;padding:80px 24px;">
        <i class="fas fa-motorcycle" style="font-size:44px;color:var(--text-muted);display:block;margin-bottom:16px;"></i>
        <p style="color:var(--text-secondary);">No bikes match this filter.</p>
      </div>`;
    return;
  }
  grid.innerHTML = bikes.map((bike, i) => buildCard(bike, i)).join('');
  attachCardListeners();
}

function buildCard(bike, idx) {
  const booked = bike.booked;
  const price = formatPrice(bike.price);
  const delay = (idx * 0.07).toFixed(2);
  const type = bike.type || 'Classic';
  const imageSrc = bikeImages[bike.name] || bike.imageUrl || 'assets/images/default.jpg';

  return `
  <div class="bike-card" style="animation-delay:${delay}s" data-id="${bike.id}">
    <div class="card-img-wrap">
      <img class="card-img" src="${imageSrc}"
           alt="${bike.name}"
           onerror="this.src='https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=600&h=400&fit=crop'" />
      <div class="card-img-overlay"></div>
      <span class="card-tag">
        ${type === "Sports" ? "Cafe Racer" : type}
      </span>
      ${booked ? `<span class="card-booked-badge"><i class="fas fa-lock"></i> Sold Out</span>` : ''}
    </div>
    <div class="card-body">
      <div class="card-header-row">
        <h3 class="card-name">${bike.name}</h3>
        <span class="card-cc">${bike.cc}cc</span>
      </div>
      <p class="card-desc">${bike.description}</p>
      <div class="card-divider"></div>
      <div class="card-footer-row">
        <span class="card-price">${price}</span>
        ${booked
      ? `<button class="btn btn-sm btn-ghost" disabled>
               <i class="fas fa-lock"></i>&nbsp;Booked
             </button>`
      : `<button class="btn btn-sm btn-gold book-btn" data-id="${bike.id}">
               Book Now &nbsp;<i class="fas fa-arrow-right"></i>
             </button>`
    }
      </div>
    </div>
  </div>`;
}

function attachCardListeners() {
  document.querySelectorAll('.book-btn').forEach(btn => {
    btn.addEventListener('click', e => {
      e.stopPropagation();
      const id = btn.dataset.id;
      const bike = allBikes.find(b => b.id === id);
      if (bike) openBookingModal(bike);
    });
  });
}

/* ────────────────────────────────────────────
   FILTERS
──────────────────────────────────────────── */
function setupFilters() {
  document.querySelectorAll('.filter-pill').forEach(pill => {
    pill.addEventListener('click', () => {
      document.querySelectorAll('.filter-pill').forEach(p => p.classList.remove('active'));
      pill.classList.add('active');
      activeFilter = pill.dataset.filter;
      renderBikes(getFiltered());
      updateCount();
    });
  });
}

/* ────────────────────────────────────────────
   BOOKING MODAL
──────────────────────────────────────────── */
function openBookingModal(bike) {
  bookingBike = bike;

  // Populate bike panel
  const imageSrc = bikeImages[bike.name] || bike.imageUrl || 'assets/images/default.jpg';
  document.getElementById('modal-img').src = imageSrc;
  document.getElementById('modal-img').alt = bike.name;
  document.getElementById('modal-tag').textContent = bike.type || 'Motorcycle';
  document.getElementById('modal-name').textContent = bike.name;
  document.getElementById('modal-desc').textContent = bike.description;
  document.getElementById('modal-cc').textContent = `${bike.cc}cc`;
  document.getElementById('modal-price').textContent = formatPrice(bike.price);

  // Reset form
  document.getElementById('booking-form').reset();
  clearAllErrors();
  hideBanner();

  // Reset button
  const btn = document.getElementById('submit-btn');
  btn.disabled = false;
  btn.innerHTML = `Confirm Booking &nbsp;<i class="fas fa-arrow-right"></i>`;

  document.getElementById('modal-overlay').classList.add('open');
  document.body.style.overflow = 'hidden';
}

function closeModal() {
  document.getElementById('modal-overlay').classList.remove('open');
  document.body.style.overflow = '';
  bookingBike = null;
}

function setupModal() {
  // Close on overlay click
  document.getElementById('modal-overlay').addEventListener('click', e => {
    if (e.target === e.currentTarget) closeModal();
  });
  document.getElementById('modal-close').addEventListener('click', closeModal);

  // Escape key
  document.addEventListener('keydown', e => {
    if (e.key === 'Escape') closeModal();
  });

  // Form submit
  document.getElementById('booking-form').addEventListener('submit', async e => {
    e.preventDefault();
    if (!bookingBike) return;
    if (!validateForm()) return;

    const btn = document.getElementById('submit-btn');
    btn.disabled = true;
    btn.innerHTML = `<span class="spinner"></span>&nbsp;&nbsp;Processing...`;

    const data = {
      bikeId: bookingBike.id,
      customerName: document.getElementById('f-name').value.trim(),
      customerEmail: document.getElementById('f-email').value.trim(),
      customerPhone: document.getElementById('f-phone').value.trim(),
    };

    try {
      const booking = await submitBooking(data);
      showSuccessBanner(booking);
      launchConfetti();
      // Mark bike as booked in local state so card updates immediately
      const b = allBikes.find(x => x.id === bookingBike.id);
      if (b) b.booked = true;
      btn.innerHTML = `<i class="fas fa-check"></i>&nbsp;&nbsp;Booked!`;
    } catch (err) {
      showErrorBanner(err.message);
      btn.disabled = false;
      btn.innerHTML = `Confirm Booking &nbsp;<i class="fas fa-arrow-right"></i>`;
    }
  });

  // Live field validation
  ['f-name', 'f-email', 'f-phone'].forEach(id => {
    document.getElementById(id)?.addEventListener('input', () => {
      clearFieldError(id);
    });
  });
}

/* ── Validation ── */
function validateForm() {
  let ok = true;
  const name = document.getElementById('f-name').value.trim();
  const email = document.getElementById('f-email').value.trim();
  const phone = document.getElementById('f-phone').value.trim();

  if (name.length < 2) {
    setFieldError('f-name', 'Full name must be at least 2 characters'); ok = false;
  }
  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
    setFieldError('f-email', 'Enter a valid email address'); ok = false;
  }
  if (!/^[6-9]\d{9}$/.test(phone)) {
    setFieldError('f-phone', 'Enter a valid 10-digit Indian mobile number'); ok = false;
  }
  return ok;
}

function setFieldError(id, msg) {
  document.getElementById(id)?.classList.add('is-error');
  const err = document.getElementById(`${id}-err`);
  if (err) { err.textContent = msg; err.classList.add('show'); }
}

function clearFieldError(id) {
  document.getElementById(id)?.classList.remove('is-error');
  const err = document.getElementById(`${id}-err`);
  if (err) err.classList.remove('show');
}

function clearAllErrors() {
  ['f-name', 'f-email', 'f-phone'].forEach(clearFieldError);
}

/* ── Banners ── */
function showSuccessBanner(booking) {
  const banner = document.getElementById('modal-banner');
  banner.className = 'modal-banner success show';
  banner.innerHTML = `
    <div>
      <strong><i class="fas fa-check-circle" style="margin-right:6px;"></i>Booking Confirmed!</strong>
    </div>
    <div class="banner-bid">${booking.bookingId}</div>
    <div style="font-size:0.78rem;color:var(--text-secondary);">
      ${booking.bikeName} — ${formatPrice(booking.totalPrice)}
    </div>
    <span class="banner-link" onclick="showSection('sec-history'); closeModal();">
      View Booking History &rarr;
    </span>`;
}

function showErrorBanner(msg) {
  const banner = document.getElementById('modal-banner');
  banner.className = 'modal-banner error show';
  banner.innerHTML = `
    <div><i class="fas fa-exclamation-circle" style="margin-right:6px;"></i>${msg}</div>`;
}

function hideBanner() {
  const banner = document.getElementById('modal-banner');
  banner.className = 'modal-banner';
  banner.innerHTML = '';
}

/* ────────────────────────────────────────────
   HISTORY
──────────────────────────────────────────── */
let allBookings = [];

async function initHistory() {
  document.getElementById('stat-total').textContent = '—';
  document.getElementById('stat-revenue').textContent = '—';
  showHistoryLoading();

  try {
    allBookings = await fetchBookings();
    renderStats(allBookings);
    renderTable(allBookings);
  } catch {
    document.getElementById('bookings-tbody').innerHTML = `
      <tr><td colspan="8" style="text-align:center;padding:40px;color:var(--text-muted);">
        <i class="fas fa-exclamation-triangle" style="margin-right:8px;"></i>
        Could not load bookings. Ensure the backend is running.
      </td></tr>`;
  }
}

function showHistoryLoading() {
  document.getElementById('bookings-tbody').innerHTML = `
    <tr><td colspan="8" style="text-align:center;padding:48px;color:var(--text-muted);">
      <i class="fas fa-circle-notch fa-spin" style="font-size:22px;display:block;margin-bottom:12px;"></i>
      Loading bookings...
    </td></tr>`;
}

function renderStats(bookings) {
  const total = bookings.length;
  const revenue = bookings.reduce((s, b) => s + (b.totalPrice || 0), 0);
  document.getElementById('stat-total').textContent = total;
  document.getElementById('stat-revenue').textContent = '₹' + revenue.toLocaleString('en-IN');
}

function renderTable(bookings) {
  const tbody = document.getElementById('bookings-tbody');
  if (!bookings || bookings.length === 0) {
    tbody.innerHTML = `
      <tr><td colspan="8">
        <div class="empty-state">
          <i class="fas fa-motorcycle"></i>
          <h3>No Bookings Yet</h3>
          <p style="margin-bottom:20px;">Head over to our fleet and book your first Royal Enfield.</p>
          <button class="btn btn-gold btn-sm" onclick="showSection('sec-fleet')">
            Explore Fleet <i class="fas fa-arrow-right"></i>
          </button>
        </div>
      </td></tr>`;
    return;
  }

  tbody.innerHTML = bookings.map((b, i) => `
    <tr class="row-an" style="animation-delay:${(i * 0.05).toFixed(2)}s">
      <td><span class="t-id">${b.bookingId}</span></td>
      <td><span class="t-bike"><i class="fas fa-motorcycle" style="color:var(--gold)"></i>${b.bikeName}</span></td>
      <td>${b.customerName}</td>
      <td><a href="mailto:${b.customerEmail}" style="color:var(--text-secondary)">${b.customerEmail}</a></td>
      <td>${b.customerPhone}</td>
      <td>${b.bookingDate}</td>
      <td><span class="t-price">₹${Number(b.totalPrice).toLocaleString('en-IN')}</span></td>
      <td><span class="t-status"><i class="fas fa-circle" style="font-size:5px"></i>${b.status}</span></td>
    </tr>`).join('');
}

function setupHistorySearch() {
  document.getElementById('search-field').addEventListener('input', function () {
    const q = this.value.trim().toLowerCase();
    const filtered = allBookings.filter(b =>
      b.customerName?.toLowerCase().includes(q) ||
      b.bikeName?.toLowerCase().includes(q) ||
      b.bookingId?.toLowerCase().includes(q) ||
      b.customerEmail?.toLowerCase().includes(q)
    );
    renderStats(filtered);
    renderTable(filtered);
  });
}

/* ────────────────────────────────────────────
   CONFETTI
──────────────────────────────────────────── */
function launchConfetti() {
  const canvas = document.getElementById('confetti-canvas');
  if (!canvas) return;
  canvas.style.display = 'block';
  const ctx = canvas.getContext('2d');
  canvas.width = window.innerWidth;
  canvas.height = window.innerHeight;

  const COLORS = ['#C9A227', '#E0B84C', '#EAEAEA', '#A0A0A0', '#FFD700', '#FFF'];
  const pieces = Array.from({ length: 120 }, () => ({
    x: Math.random() * canvas.width,
    y: Math.random() * -canvas.height * 0.5,
    w: Math.random() * 10 + 5,
    h: Math.random() * 5 + 3,
    color: COLORS[Math.floor(Math.random() * COLORS.length)],
    rot: Math.random() * 360,
    speed: Math.random() * 3.5 + 1.5,
    drift: (Math.random() - 0.5) * 1.8,
    rotSpeed: (Math.random() - 0.5) * 4,
  }));

  let frame = 0;
  const loop = () => {
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    pieces.forEach(p => {
      ctx.save();
      ctx.translate(p.x, p.y);
      ctx.rotate(p.rot * Math.PI / 180);
      ctx.globalAlpha = Math.max(0, 1 - frame / 180);
      ctx.fillStyle = p.color;
      ctx.fillRect(-p.w / 2, -p.h / 2, p.w, p.h);
      ctx.restore();
      p.y += p.speed; p.x += p.drift; p.rot += p.rotSpeed;
    });
    frame++;
    if (frame < 210) requestAnimationFrame(loop);
    else canvas.style.display = 'none';
  };
  loop();
}

/* ────────────────────────────────────────────
   UTILS
──────────────────────────────────────────── */
function formatPrice(price) {
  return '₹' + Number(price).toLocaleString('en-IN');
}

/* ────────────────────────────────────────────
   HAMBURGER
──────────────────────────────────────────── */
function setupHamburger() {
  const ham = document.getElementById('hamburger');
  const nav = document.getElementById('nav-links');
  ham?.addEventListener('click', () => {
    nav.classList.toggle('open');
  });
}

/* ────────────────────────────────────────────
   HERO CTA
──────────────────────────────────────────── */
function setupHero() {
  document.getElementById('hero-explore')?.addEventListener('click', () => {
    showSection('sec-fleet');
  });
  document.getElementById('hero-history')?.addEventListener('click', () => {
    showSection('sec-history');
  });
}

/* ────────────────────────────────────────────
   INIT
──────────────────────────────────────────── */
document.addEventListener('DOMContentLoaded', () => {
  setupHamburger();
  setupFilters();
  setupModal();
  setupHistorySearch();
  setupHero();

  // Nav links
  document.querySelectorAll('.nav-link').forEach(link => {
    link.addEventListener('click', () => {
      const sec = link.dataset.sec;
      if (sec) showSection(sec);
      document.getElementById('nav-links')?.classList.remove('open');
    });
  });

  // Show hero initially
  showSection('sec-hero');
});