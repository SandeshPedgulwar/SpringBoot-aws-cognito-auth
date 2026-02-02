# 🔐 Authentication Service – Spring Boot + AWS Cognito

A **production-ready authentication service** built with **Spring Boot** and **AWS Cognito**, providing secure user login using **email and password** with **JWT-based authentication**.

---

## 📌 Features

- Email & password authentication using **AWS Cognito User Pool**
- Secure token-based login:
  - ID Token
  - Access Token
  - Refresh Token
- Production-grade error handling
- Configurable via `application.yml`
- Supports Cognito App Clients **with client secret**
- RESTful API design
- Ready for integration with **Next.js / React**

---

## 🧱 Tech Stack

| Layer           | Technology     |
|----------------|----------------|
| Backend        | Spring Boot    |
| Authentication | AWS Cognito    |
| Security       | JWT Tokens     |
| Build Tool     | Maven          |
| Language       | Java 17+       |
| API Testing    | Postman        |
| Cloud          | AWS            |

---

## 🏗️ Architecture Overview

```

Client (Postman / Frontend)
↓
Spring Boot Controller
↓
AuthService
↓
AWS Cognito User Pool

```

---

## 🔐 Authentication Flow

### Login Flow

1. Client sends **email & password** to `/auth/login`
2. Spring Boot service:
   - Builds `InitiateAuthRequest`
   - Calculates `SECRET_HASH` using:
     - Client ID
     - Client Secret
     - Email
3. Cognito validates credentials
4. On success → returns JWT tokens
5. Backend returns tokens to client

---

## ⚙️ AWS Cognito Setup

### 1️⃣ Create User Pool

- Sign-in identifier: **Email**
- Password policy: As per security requirements
- MFA: Optional

### 2️⃣ Create App Client

- App client **has a client secret**
- Enable Authentication Flows:
  - ✅ `ALLOW_USER_PASSWORD_AUTH`
  - ✅ `ALLOW_REFRESH_TOKEN_AUTH`

⚠️ If the app client has a secret, `SECRET_HASH` **must** be sent in login requests.

---

## 🔑 Why `SECRET_HASH` Is Required

- Cognito does **not** allow sending client secrets directly
- Uses **HMAC-SHA256** to verify client identity
- Prevents leaking secrets over the network
- Ensures production-level security

### Formula

```

HMAC_SHA256(
key = clientSecret,
message = username + clientId
)

```

---

## 📂 Project Structure

```

src/main/java
└── com.authentication.auth
├── controller
│   └── AuthController.java
├── service
│   └── AuthService.java
├── dto
│   └── LoginRequest.java
├── config
│   └── CognitoConfig.java
└── properties
└── CognitoProperties.java

````

---

## 📄 Configuration

### `application.yml`

```yaml
aws:
  region: us-east-1
  cognito:
    user-pool-id: us-east-1_xxxxx
    app-client-id: your_client_id
    app-client-secret: your_client_secret
````

❗ **Never commit real secrets to GitHub**
Use **environment variables** or **AWS Secrets Manager** in production.

---

## 📮 API Endpoints

### Login

**POST** `/auth/login`

#### Request Body

```json
{
  "email": "user@example.com",
  "password": "Password@123"
}
```

#### Success Response

```json
{
  "idToken": "...",
  "accessToken": "...",
  "refreshToken": "..."
}
```

#### Error Responses

| Status | Description                  |
| -----: | ---------------------------- |
|    401 | Incorrect email or password  |
|    403 | User not confirmed           |
|    500 | Cognito authentication error |

---

## 🧪 Testing with Postman

1. Start the Spring Boot application
2. Open Postman
3. Send `POST /auth/login`
4. Use **confirmed Cognito user** credentials
5. Receive JWT tokens on success

---

## 🚀 Running the Application

```bash
mvn clean install
mvn spring-boot:run
```

---

## 🔒 Security Best Practices

* Never expose client secrets in frontend code
* Use HTTPS in production
* Rotate client secrets periodically
* Store secrets in AWS Secrets Manager
* Validate JWT tokens for protected APIs

---

## 📈 Future Enhancements

* User registration API
* Token refresh endpoint
* Logout / revoke tokens
* Role-based authorization

```

Just tell me 👌
```
