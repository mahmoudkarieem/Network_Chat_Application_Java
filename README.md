🚀 Java Network Chat Application
A robust, real-time multi-client chat system built with Java Sockets demonstrating professional network programming and concurrent architecture.

📡 Overview
This project implements a complete client-server chat application where multiple users can connect simultaneously and exchange messages in real-time. Built entirely with core Java, it showcases fundamental networking concepts with clean, well-structured code.

✨ Key Features
Server Application (chatserverapplication/)
✅ Multi-client support - Handles unlimited simultaneous connections

✅ Thread-per-client architecture - Each connection runs in dedicated threads

✅ Real-time message broadcasting - Messages propagate instantly to all clients

✅ Connection management - Tracks active clients with thread-safe Vector

✅ Professional logging - Detailed console output for monitoring

Client Application (chatclientsapplication/)
✅ Console-based interface - Simple yet functional command-line UI

✅ Dual-thread design - Separate threads for sending/receiving

✅ Graceful disconnection - Clean exit handling

✅ Error resilience - Robust exception handling for network issues

🏗️ Technical Architecture
text
Application Structure:
├── chatserverapplication/
│   ├── ChatServerApplication.java    # Main server (port 8000)
│   └── ChatHandler.java              # Client handler thread
│
├── chatclientsapplication/
│   └── ChatClientsApplication.java   # Client application
│
└── README.md                         # Documentation
🛠️ Tech Stack
Java SE 8+ - Core programming language

TCP/IP Sockets - Reliable network communication

Multi-threading - Concurrent client management

I/O Streams - Efficient data handling

Vector Collections - Thread-safe client storage
https://github.com/user-attachments/assets/244fca07-d900-4411-9fea-802cb4d8411a
