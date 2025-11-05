
--------------------------------------------------

# SecureApp – Spring Boot + Spring Security + Tailwind

A minimal demonstration of:
* Spring Boot 3  
* Spring Security (form-login, BCrypt passwords)  
* Spring Data JPA + H2 in-memory database  
* Tailwind CSS (via CDN) for a clean, responsive UI  

---

## Pages at a glance

| Page | Purpose | Screenshot                         |
|------|---------|------------------------------------|
| **Register** | Create new account (stored in H2) | ![Register](images/register.png)   |
| **Login** | Custom form-login page | ![Login](images/login.png)         |
| **Dashboard** | Protected area after login | ![Dashboard](images/dashboard.png) |

---

## Quick start (local)

1. Clone the repo  
   ```bash
   git clone https://github.com/imrajeevnayan/spring-boot-auth-ui.git
   cd spring-boot-auth-ui
   ```

2. Run
   ```bash
   ./gradlew bootRun        # macOS / Linux
   gradlew.bat bootRun      # Windows
   ```

3. Open browser
    - Public home → http://localhost:8080/
    - Create account → http://localhost:8080/register
    - Login → http://localhost:8080/login
    - Protected dashboard → http://localhost:8080/private

4. H2 console (dev only)  
   http://localhost:8080/h2-console  
   JDBC URL: `jdbc:h2:mem:testdb`  
   User: `sa`  Password: *(leave empty)*

---

## Tech stack

| Layer | Technology |
|-------|------------|
| Backend | Java 17, Spring Boot 3, Spring Security, Spring Data JPA |
| Database | H2 (in-memory) |
| Frontend | Thymeleaf + Tailwind CSS (CDN) |
| Build | Gradle |

---

## Project tree (key files)

```
src
└── main
    ├── java/com/example/secureapp
    │   ├── SecureAppApplication.java
    │   ├── config
    │   │   └── SecurityConfig.java
    │   ├── controller
    │   │   ├── AuthController.java   (register + login)
    │   │   └── PagesController.java  (home & dashboard)
    │   ├── model
    │   │   └── AppUser.java          (JPA entity)
    │   └── repository
    │       └── AppUserRepository.java
    └── resources
        ├── application.properties
        └── templates
            ├── index.html            (public landing)
            ├── register.html         (Tailwind styled)
            ├── login.html
            └── private.html          (dashboard)
```

---

## Common tweaks

* **Persistent database** – replace H2 by adding `spring-boot-starter-postgresql` and update `application.properties`.
* **Custom success URL** – edit `defaultSuccessUrl` in `SecurityConfig`.
* **Tailwind build** – swap CDN for npm/`tailwindcss` CLI if you need custom classes.

---

## License

MIT – feel free to use for any purpose.
```

--------------------------------------------------
How to add the images

1. Inside your repo create the folder  
   ```
images/
   ```

2. Capture the three screens:
   - register.png (1270×720 is enough)  
   - login.png  
   - dashboard.png  

3. Git-add, commit, push.

4. GitHub will render them inline automatically; no external host needed.  
   (If you prefer imgur, just replace the URLs.)

That’s it—clean, visual, beginner-friendly documentation.