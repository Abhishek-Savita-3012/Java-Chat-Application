# 💬 Java Chat Application

A **real-time multi-client chat application** built using **Java Socket Programming** and **Multithreading**. This project allows multiple clients to connect to a central server and communicate instantly through the command line.

It demonstrates core Java networking concepts including **TCP/IP communication, sockets, multithreading, concurrent programming, and client-server architecture**.

---

## 📸 Project Preview

![Three Clients Chatting](screenshots/05-three-clients-chatting.png)

---

# ✨ Features

- 🚀 Real-Time Messaging
- 👥 Multiple Client Support
- 🌐 Client-Server Architecture
- 🔌 Socket Programming (TCP)
- 🧵 Multithreading
- 👤 Username-Based Chat
- ⏰ Timestamped Messages
- 📢 Join & Leave Notifications
- 📋 Professional Server Logs
- ❌ Graceful Client Disconnection
- 💻 Console-Based Interface
- ⚡ Lightweight & Fast

---

# 🛠 Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Socket Programming | Client-Server Communication |
| TCP/IP | Network Protocol |
| Multithreading | Handle Multiple Clients |
| IntelliJ IDEA | Development Environment |
| Git | Version Control |
| GitHub | Project Hosting |

---

# 📂 Project Structure

```text
Java-Chat-Application
│
├── screenshots
│   ├── 01-server-started.png
│   ├── 02-client-1-connected.png
│   ├── 03-client-2-connected.png
│   ├── 04-client-3-connected.png
│   ├── 05-three-clients-chatting.png
│   ├── 06-client-disconnected.png
│   └── 07-server-console.png
│
├── src
│   │
│   ├── client
│   │   ├── ChatClient.java
│   │   ├── ReadThread.java
│   │   └── WriteThread.java
│   │
│   ├── common
│   │   └── Constants.java
│   │
│   └── server
│       ├── ChatServer.java
│       └── ClientHandler.java
│
├── .gitignore
└── README.md
```

---

# 📷 Screenshots

## 🖥️ Server Started

![Server Started](screenshots/01-server-started.png)

---

## 👤 First Client Connected

![Client Connected](screenshots/02-client-1-connected.png)

---

## 👥 Multiple Clients Connected

![Multiple Clients](screenshots/04-client-3-connected.png)

---

## 💬 Real-Time Chat

![Three Clients Chatting](screenshots/05-three-clients-chatting.png)

---

## 🚪 Client Disconnected

![Client Disconnected](screenshots/06-client-disconnected.png)

---

## 📋 Server Console Logs

![Server Console](screenshots/07-server-console.png)

---

# 🚀 Getting Started

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/Abhishek-Savita-3012/Java-Chat-Application.git
```

---

## 2️⃣ Open the Project

Open the project using **IntelliJ IDEA Community Edition** (or any Java IDE).

---

## 3️⃣ Start the Server

Run:

```text
ChatServer.java
```

Expected Output:

```text
=================================
        JAVA CHAT SERVER
=================================

Server Started.
Port : 5000

Waiting for a new client...
```

---

## 4️⃣ Start Multiple Clients

Open separate terminals (or IntelliJ terminals) and run:

```text
ChatClient.java
```

Run as many clients as you'd like.

Example usernames:

```text
Abhishek
Rahul
Priya
```

---

## 5️⃣ Start Chatting

Example Conversation:

```text
[16:33:33] Abhishek : Hi everyone!

[16:33:50] Rahul : Hello Abhishek!

[16:34:05] Priya : Good evening everyone!

[16:34:17] Abhishek : Welcome to our Java Chat Application.

[16:34:29] Rahul : Built using Socket Programming.

[16:34:38] Priya : And Multithreading makes it work smoothly.

[16:34:51] Abhishek : Real-time messaging is working perfectly.

[16:35:01] Rahul : Broadcasting messages to all connected clients.

[16:35:09] Priya : This project will look great on GitHub!

[16:35:25] Abhishek : Thanks for testing everyone!
```

---

# 🏗 Architecture

```text
                 +-------------------+
                 |    Chat Server    |
                 |-------------------|
                 |  ServerSocket     |
                 | ClientHandler     |
                 +---------+---------+
                           |
        -----------------------------------------
        |                  |                    |
        |                  |                    |
+---------------+  +---------------+  +---------------+
|    Client 1   |  |    Client 2   |  |    Client 3   |
|---------------|  |---------------|  |---------------|
| ReadThread    |  | ReadThread    |  | ReadThread    |
| WriteThread   |  | WriteThread   |  | WriteThread   |
+---------------+  +---------------+  +---------------+
```

---

# 📚 Concepts Learned

This project demonstrates:

- Java Networking
- Socket Programming
- TCP/IP Communication
- Client-Server Architecture
- Multithreading
- Concurrent Programming
- Thread Management
- Collections Framework
- Exception Handling
- Input/Output Streams
- Object-Oriented Programming (OOP)

---

# 🚀 Future Improvements

- 🔒 User Authentication
- 💬 Private Messaging
- 👥 Online User List
- 🏠 Chat Rooms
- 📁 File Sharing
- 😊 Emoji Support
- 📝 Chat History
- 🖥 GUI using JavaFX
- 🔐 End-to-End Encryption
- 🌍 Internet-Based Communication

---

# 🎯 Learning Outcomes

By building this project, I learned how to:

- Build a TCP-based client-server application
- Manage multiple clients simultaneously using multithreading
- Broadcast messages in real time
- Handle socket connections and disconnections
- Design a scalable networking application
- Apply Java collections for client management
- Implement concurrent programming concepts
- Organize a Java project following good development practices

---

# 👨‍💻 Author

**Abhishek Savita**

- 🎓 B.Tech Computer Science Engineering
- 💻 Java Developer | Software Engineering Enthusiast

### GitHub

https://github.com/Abhishek-Savita-3012

---

# ⭐ Support

If you found this project helpful or interesting, consider giving it a ⭐ on GitHub!

It motivates me to build more Java and Software Engineering projects.
