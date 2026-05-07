# Lost & Found App

An Android mobile application built with Java and SQLite as part of **Task 7.1 – SIT708 Mobile Application Development**.  
The app helps users report and find lost or found items by connecting owners with finders through a simple posting system.

---

## Table of Contents
- [About the App](#about-the-app)
- [Features](#features)
- [Screenshots](#screenshots)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Database Schema](#database-schema)
- [Future Directions](#future-directions)

---

## About the App

The Lost & Found App allows users to:
- Post a lost or found item with full details and an image
- Browse all posted items in a combined list
- Filter items by category to find relevant posts quickly
- View full details of any listing
- Remove a listing once the item has been returned to its owner

All data is stored locally on the device using **SQLite**, with no internet connection required.

---

## Features

| Feature | Description |
|---|---|
| ✅ Create Advert | Post a lost or found item with name, phone, description, date, location, category and image |
| ✅ Image Upload | Select an image from gallery — copied to internal storage for reliable access |
| ✅ Category Filter | Filter the items list by category (Electronics, Pets, Wallets, Keys, etc.) |
| ✅ Date/Time Stamp | Each post automatically records the exact date and time it was created |
| ✅ Item Detail View | Tap any listing to see full details including the uploaded image |
| ✅ Remove Item | Delete a listing from the database once the item is found |
| ✅ SQLite Database | All data persisted locally using Android SQLite via SQLiteOpenHelper |

---

## Tech Stack

- **Language:** Java
- **Platform:** Android (Minimum SDK: API 24 — Android 7.0)
- **Database:** SQLite via `SQLiteOpenHelper`
- **IDE:** Android Studio
- **UI:** XML Layouts with LinearLayout, ScrollView, ListView, Spinner

---

## Project Structure

```
app/src/main/java/com/keerthana/lostandfound/
│
├── MainActivity.java           # Home screen — navigates to Create or List
├── CreateAdvertActivity.java   # Form to post a new lost/found item
├── ShowItemsActivity.java      # Displays all posts with category filter
├── ItemDetailActivity.java     # Full detail view of a single post + Remove
├── ItemAdapter.java            # Custom adapter for ListView rows
├── LostFoundItem.java          # Model class — maps to database table
└── DatabaseHelper.java         # SQLite helper — all CRUD operations

app/src/main/res/layout/
│
├── activity_main.xml
├── activity_create_advert.xml
├── activity_show_items.xml
├── activity_item_detail.xml
└── item_row.xml                # Custom row layout for the list
```

---

## How to Run

### Prerequisites
- Android Studio (latest stable version recommended)
- Android Emulator or a physical Android device (API 24+)
- JDK 8 or above

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/KeerthanaVijekumar/SIT708_Task7.1P.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Click **File → Open**
   - Navigate to the cloned folder and select it
   - Wait for Gradle to sync

3. **Run the app**
   - Connect a physical device via USB **or** start an Android Emulator
   - Click the **Run ▶** button in Android Studio
   - Select your device and click OK

4. **Using the app**
   - Tap **CREATE A NEW ADVERT** to post a lost or found item
   - Fill in all fields, select a category, and upload an image
   - Tap **SAVE** to store the post
   - Tap **SHOW ALL LOST & FOUND ITEMS** to browse all posts
   - Use the dropdown spinner to filter by category
   - Tap any item to view full details
   - Tap **REMOVE ITEM** to delete a resolved listing

---

## Database Schema

**Table name:** `items`

| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PRIMARY KEY AUTOINCREMENT | Unique identifier |
| `post_type` | TEXT | "Lost" or "Found" |
| `name` | TEXT | Poster's name |
| `phone` | TEXT | Contact number |
| `description` | TEXT | Item description |
| `date` | TEXT | Date item was lost/found |
| `location` | TEXT | Where it was lost/found |
| `category` | TEXT | Item category for filtering |
| `image_path` | TEXT | Internal file path of uploaded image |
| `date_time_stamp` | TEXT | Auto-generated post timestamp |

---

## Future Directions

Future enhancements planned for this app include:
- Cloud database integration (Firebase) for cross-device access
- AI-powered image recognition to auto-suggest categories
- Push notifications to alert users of matching items
- Map integration to display item locations visually
- In-app messaging between poster and finder

---
