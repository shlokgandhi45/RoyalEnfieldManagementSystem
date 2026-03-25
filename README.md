# 🏍️ Royal Enfield Bike Management System

> A full-stack web application featuring a **Java REST API backend** and a **modern dark-themed frontend** for exploring and booking Royal Enfield motorcycles.

---

## 📁 Project Structure

```
royal-enfield-bike-management/
├── backend/
│   ├── src/com/re/bikemanagement/
│   │   ├── Main.java
│   │   ├── server/
│   │   │   ├── BikeServer.java
│   │   ├── model/
│   │   │   ├── Bike.java
│   │   │   ├── SportsBike.java
│   │   │   ├── ClassicBike.java
│   │   │   └── Booking.java
│   │   ├── service/
│   │   │   ├── BikeService.java
│   │   │   └── BookingService.java
│   │   ├── handler/
│   │   │   ├── BikeHandler.java
│   │   │   ├── BookingHandler.java
│   │   │   └── CORSHandler.java
│   │   ├── filehandler/
│   │   │   └── FileManager.java
│   │   ├── exception/
│   │   │   ├── BikeNotFoundException.java
│   │   │   └── BikeAlreadyBookedException.java
│   │   └── thread/
│   │       └── BookingProcessor.java
│   ├── data/
│   │   ├── bikes.json
│   │   └── bookings.json
│   ├── compile.bat     ← Windows compile
│   ├── compile.sh      ← Linux/Mac compile
│   ├── run.bat         ← Windows run
│   └── run.sh          ← Linux/Mac run
├── frontend/
│   ├── index.html      ← Home (Bike Listing)
│   ├── booking.html    ← Booking Form
│   ├── history.html    ← Booking History
│   ├── css/
│   │   └── style.css
│   └── js/
│       ├── api.js
│       ├── home.js
│       ├── booking.js
│       └── history.js
└── README.md
```

---

## 🔧 Prerequisites

- **Java 11 or later** — Check with `java -version`
- **A modern browser** — Chrome or Firefox (recommended)
- **VS Code** (optional but recommended)

---

## 🚀 How to Run

### Step 1 — Start the Backend

Open a terminal and navigate to the `backend/` folder:

```bash
cd backend
```

**On Windows:**
```bat
compile.bat
run.bat
```

**On Mac/Linux:**
```bash
chmod +x compile.sh run.sh
./compile.sh
./run.sh
```

✅ You should see:
```
=================================================
  Royal Enfield Bike Management Server Started
  Running at: http://localhost:8080
  Endpoints:
    GET  http://localhost:8080/bikes
    POST http://localhost:8080/book
    GET  http://localhost:8080/bookings
=================================================
```

---

### Step 2 — Open the Frontend

No server required for the frontend! Simply open:

```
frontend/index.html
```

in your browser (double-click the file, or drag it into Chrome/Firefox).

> **⚠️ CORS Note:** If you face CORS issues when opening `index.html` directly:
> - **Option 1:** Use the **VS Code Live Server** extension → right-click `index.html` → "Open with Live Server"
> - **Option 2:** Open Chrome with: `chrome --disable-web-security --user-data-dir="%TEMP%\chrome_dev"` (Windows)
> - **Option 3 (Mac/Linux):** `open -na Google\ Chrome --args --disable-web-security --user-data-dir="/tmp/chrome_dev"`

---

## 🌐 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `http://localhost:8080/bikes` | Get all bikes with availability |
| `POST` | `http://localhost:8080/book` | Book a bike |
| `GET` | `http://localhost:8080/bookings` | Get all booking history |

---

### POST `/book` — Request Body

```json
{
  "bikeId": "B001",
  "customerName": "Rahul Sharma",
  "customerEmail": "rahul@example.com",
  "customerPhone": "9876543210"
}
```

### POST `/book` — Success Response

```json
{
  "bookingId": "BK1711234567890",
  "bikeId": "B001",
  "bikeName": "Bullet 350",
  "customerName": "Rahul Sharma",
  "customerEmail": "rahul@example.com",
  "customerPhone": "9876543210",
  "bookingDate": "2025-03-26 10:30:00",
  "totalPrice": 173000.00,
  "status": "CONFIRMED"
}
```

### POST `/book` — Error Responses

```json
// Bike not found
{ "error": "Bike not found with ID: B999" }

// Bike already booked
{ "error": "Bike is already booked: Bullet 350" }
```

---

## 🏍️ Available Bikes

| ID | Model | Type | CC | Price |
|----|-------|------|----|-------|
| B001 | Bullet 350 | Classic | 349cc | ₹1,73,000 |
| B002 | Meteor 350 | Classic | 349cc | ₹2,10,000 |
| B003 | Classic 350 | Classic | 349cc | ₹1,90,000 |
| B004 | Himalayan 450 | Sports | 452cc | ₹2,85,000 |
| B005 | Shotgun 650 | Sports | 648cc | ₹3,40,000 |
| B006 | Continental GT 650 | Sports | 648cc | ₹3,20,000 |
| B007 | Hunter 350 | Classic | 349cc | ₹1,50,000 |
| B008 | Super Meteor 650 | Classic | 648cc | ₹3,60,000 |

---

## 🧠 Java Concepts Used

| Concept | Implementation |
|---------|---------------|
| **OOP** | `Bike`, `Booking`, `BikeService`, `BookingService`, `FileManager` |
| **Inheritance** | `SportsBike` and `ClassicBike` extend abstract `Bike` |
| **Abstraction** | `Bike.getBikeCategory()` is abstract, overridden per subclass |
| **Dynamic Dispatch** | `bike.getBikeCategory()` resolved at runtime via polymorphism |
| **Packages** | Full package tree: `com.re.bikemanagement.*` |
| **Custom Exceptions** | `BikeNotFoundException`, `BikeAlreadyBookedException` |
| **Multithreading** | `BookingProcessor` runs as a daemon thread for async file writes |
| **File Handling** | `FileManager` reads/writes `bikes.json` and `bookings.json` |

---

## 🎨 Frontend Features

- 🌑 **Dark theme** with Royal Enfield red & gold accents
- ⚡ **Skeleton loaders** while bikes are fetching
- 🔍 **Filter** by Classic / Sports / All
- 📱 **Fully responsive** — desktop, tablet, mobile
- ✅ **Form validation** with real-time inline error messages
- 🎉 **Confetti animation** on successful booking
- 📊 **Booking history** with live search and stagger animations
- 🔄 **Booking state persisted** — booked bikes show as "Unavailable" after server restart

---

## 🛠️ Troubleshooting

| Issue | Solution |
|-------|----------|
| `java: command not found` | Install Java 11+ from [adoptium.net](https://adoptium.net) |
| `Address already in use: 8080` | Kill the process using port 8080 or change port in `BikeServer.java` |
| Bikes not loading in frontend | Ensure backend is running at `http://localhost:8080` |
| CORS errors | Use VS Code Live Server to open the frontend |
| Bookings not persisting | Check that `backend/data/` folder exists and is writable |

---

*Royal Enfield Bike Management System — Made Like A Gun 🏍️*
