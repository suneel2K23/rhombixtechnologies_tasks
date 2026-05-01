# 🎓 CollegeAlert App

A professional Android application for college students and administrators to manage campus alerts and events with real-time notifications.

---

## 📱 Screenshots

| Splash | Login | Register | Dashboard | Events |
|--------|-------|----------|-----------|--------|
| Loading Screen | Email + Password | Sign Up Form | Home Panel | Campus Events |

---

## ✨ Features

- 🔐 **User Authentication** — Register & Login with local storage
- 📢 **Quick Alerts** — Send instant alerts to all students
- 🎉 **Campus Events** — Add events with date and automatic notifications
- 🔔 **Push Notifications** — Real-time Android notifications for every alert/event
- 🎨 **Professional UI** — Clean Blue & White theme with smooth navigation
- 💾 **Persistent Login** — Stay logged in across app restarts

---

## 🏗️ App Structure

```
Splash Screen → Login → Register → Dashboard → Events
```

---

## 🛠️ Tech Stack

- **Language:** Java
- **Platform:** Android (Min SDK 24 / Android 7.0+)
- **IDE:** Android Studio
- **Storage:** SharedPreferences
- **Notifications:** Android NotificationManager + NotificationCompat

---

## 🚀 How to Run

1. Clone this repository:
```bash
git clone https://github.com/YOUR_USERNAME/CollegeAlertApp.git
```
2. Open in **Android Studio**
3. Let Gradle sync complete
4. Run on emulator or physical device (USB Debugging ON)
5. Register a new account → Login → Start adding alerts!

---

## 📂 Project Structure

```
CollegeAlertApp/
├── app/
│   └── src/main/
│       ├── java/com/example/collegealertapp/
│       │   ├── SplashActivity.java
│       │   ├── LoginActivity.java
│       │   ├── RegisterActivity.java
│       │   ├── DashboardActivity.java
│       │   └── EventsActivity.java
│       ├── res/
│       │   ├── layout/
│       │   │   ├── activity_splash.xml
│       │   │   ├── activity_login.xml
│       │   │   ├── activity_register.xml
│       │   │   ├── activity_dashboard.xml
│       │   │   └── activity_events.xml
│       │   └── drawable/
│       │       └── edit_text_bg.xml
│       └── AndroidManifest.xml
└── README.md
```

---

## 👨‍💻 Developer

**Suneel Advani**  
Android Developer | Computer Science Student

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
