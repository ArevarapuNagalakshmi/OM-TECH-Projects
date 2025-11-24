Project Overview – ApplicationStructure (Spring Boot):-

This project is a **modular Spring Boot web application** designed with a clean, scalable structure that follows Spring Boot best practices.
The application supports a **Landing Page → Login/Signup → Dashboard → Feature Modules** flow.

It includes essential components such as authentication, security, templates, and modular controllers, making it a strong foundation for real-world applications like:

* Blog Management
* PDF Summarization
* Web Scraping
* Any additional modules you may add in the future

The project is organized into clear packages — `config`, `controller`, `entity`, `repository` — ensuring maintainability and separation of concerns.


 Project Workflow

Below is the simple workflow of how this application functions from start to end:

 **1. User Opens the Application (Landing Page)**

* The application displays the **Home/Landing Page**.
* This page provides navigation to:

  * Login
  * Signup
  * Features
  * About

 **2. User Chooses to Login or Signup**

 **Signup**

* User enters:

  * Full Name
  * Email
  * Password
* Password is encrypted using **BCrypt**.
* User details are saved in the database.

 **Login**

* User enters:

  * Email
  * Password
* Spring Security validates credentials.
* If valid → user is authenticated and session is created.

 **3. Authenticated User Redirected to Dashboard**

After successful login:

* User is taken to **Dashboard**
* Dashboard contains links to:

  * Blog Module
  * PDF Summarizer Module
  * Web Scraping Module




 **4. Accessing Modules (Secured Routes)**

Modules like `/blog`, `/pdf`, and `/scraper` are **protected** using Spring Security.

Only authenticated users can access:

```
/blog/**
/pdf/**
/scraper/**
/dashboard
```

If a user is not logged in and tries to access these pages:
 They are automatically redirected to `/login`.



 **5. Using Module Features**

Each module functions independently:

 **Blog Module**

* Create, view, update, delete blog posts.

### ✔ **PDF Summarizer Module**

* Upload a PDF
* Backend processes and generates a summary

 **Google Scraper Module**

* User enters a search term
* Application fetches & displays Google search results

Each module is handled by its own controller inside the **controller** package.

---

 **6. Logout**

* The user can log out via `/logout`
* Session is invalidated
* User is redirected back to the Landing Page

---

 Summary Workflow Diagram

```
Landing Page
     ↓
 Login / Signup
     ↓
Authentication (Spring Security)
     ↓
 Dashboard (Protected)
     ↓
 ┌────────────┬──────────────────┬───────────────────┐
 │ Blog       │ PDF Summarizer   │ Google Scraper    │
 └────────────┴──────────────────┴───────────────────┘
     ↓
 Logout → Back to Landing Page
```

