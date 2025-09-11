# 3PL Simulator 🚚📦

A mini **3PL (Third-Party Logistics) Simulator** built with **Spring Boot + HTML/JS frontend**.
It simulates logistics workflows such as order creation, management, allocation, and shipping, all displayed in a simple dashboard UI.

---

## 🚀 Live Demo

👉 [3PL Simulator on Railway](http://3pl-sim-production.up.railway.app)

---

## 🛠️ Features

* 📋 Create & manage orders
* ⚡ Allocate, batch process, and ship orders
* 📁 View order documents (mocked)
* ⚙️ Update order options dynamically
* 🌐 Dashboard UI (served via Spring Boot static resources)

---

## 🗂 Tech Stack

* **Backend**: Spring Boot (REST APIs)
* **Frontend**: HTML, CSS, JavaScript (served from `/static`)
* **Containerization**: Docker
* **Deployment**: Railway

---

## 🐳 Run Locally with Docker

### 1. Clone the repo

```bash
git clone https://github.com/YOUR-USERNAME/3pl-simulator.git
cd 3pl-simulator
```

### 2. Build the Docker image

```bash
docker build -t 3pl-sim:local .
```

### 3. Run the container

```bash
docker run --rm -p 8080:8080 3pl-sim:local
```

Now open: [http://localhost:8080](http://localhost:8080) 🎉

---

## 🌍 Run from Docker Hub

If you don’t want to build, just pull the image (replace `YOUR-DOCKER-ID` with your Docker Hub username):

```bash
docker pull YOUR-DOCKER-ID/3pl-sim:latest
docker run --rm -p 8080:8080 YOUR-DOCKER-ID/3pl-sim:latest
```


## 💼 Resume Highlights

This project demonstrates:

* Building and deploying a **Spring Boot application**
* Designing a **modern dashboard UI**
* Packaging with **Docker**
* Deploying on **Railway (PaaS)**
* Showcasing
