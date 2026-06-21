# Cycle Pricing Engine

## Overview
This is a full-stack pricing engine built using Spring Boot that calculates the total price of a bicycle based on selected components and their latest prices.

The application supports dynamic component selection, quantity-based pricing, and provides a clean UI for real-time calculation.

---

## Features
- Dynamic component loading from database
- Quantity-based pricing support
- Latest price selection using effective date
- Grouped price breakdown for better readability
- REST API for price calculation
- Clean and interactive frontend UI
- Automatic database initialization using `data.sql`

---

## Tech Stack
- Java (Spring Boot)
- Spring Data JPA
- H2 In-Memory Database
- HTML, CSS, JavaScript

---

## How to Run

1. Run the Spring Boot application  
2. Open the application in browser: http://localhost:8080/test.html

👉 No manual database setup required (data loads automatically)

---

## How It Works

1. User selects components (Frame, Tyre, etc.)
2. User specifies quantity for each component
3. Frontend sends selected part IDs to backend
4. Backend:
   - Fetches latest price using `effectiveFrom`
   - Calculates total price
   - Returns breakdown
5. UI displays total price and grouped breakdown

---

## Sample Output


Total Price: Rs. 2600

Breakdown:
Frame A (1) → Rs. 2000
Tyre X (2) → Rs. 600

---

## Improvements Made
- Implemented dynamic frontend integration (no hardcoded data)
- Added quantity support without modifying backend API
- Automated database initialization using `data.sql`
- Improved UI/UX for better user experience
- Optimized price breakdown with grouping logic

---

## Project Structure


controller/ → REST APIs
service/ → Business logic
repository/ → Database access
model/ → Entities
static/ → Frontend (HTML, JS)


---

## Future Enhancements
- Add more component categories (Brakes, Seat, etc.)
- Add price history visualization
- Add user authentication
- Integrate with MySQL/PostgreSQL

---

## Author
Tarun Kumar Pradhan
