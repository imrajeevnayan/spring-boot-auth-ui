# SecureApp – Spring Boot Authentication with Modern UI

A production-ready authentication system demonstrating Spring Boot 3 with Spring Security, featuring a clean Tailwind CSS interface and comprehensive security best practices.

---

## 🚀 Features

- **Secure Authentication**: Form-based login with BCrypt password hashing
- **User Management**: Complete registration and login flow
- **Modern UI**: Responsive design with Tailwind CSS
- **Database Integration**: Spring Data JPA with H2 (easily switchable to PostgreSQL/MySQL)
- **Session Management**: Secure session handling with proper timeout
- **CSRF Protection**: Built-in Cross-Site Request Forgery protection
- **Role-based Access**: Extensible role-based authorization system

---

## 📸 Application Screenshots

Here's a quick visual tour of the application's key pages.

| Page | Purpose | Screenshot |
|------|---------|------------|
| **Register** | Create a new user account with email and password. | ![Register Page Screenshot](images/register.png) |
| **Login** | Secure form to authenticate existing users. | ![Login Page Screenshot](images/login.png) |
| **Dashboard** | A protected area only accessible after successful login. | ![Dashboard Page Screenshot](images/dashboard.png) |

---

## 📋 Prerequisites

- **Java 17** or higher
- **Gradle 7.5+** or Maven 3.8+
- **Git** for cloning the repository

---

## 🛠️ Quick Start

### 1. Clone the Repository

```bash
git clone https://github.com/imrajeevnayan/spring-boot-auth-ui.git
cd spring-boot-auth-ui
```

### 2. Configure Application

Edit `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# H2 Database (Development)
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# H2 Console (Development only)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Security Configuration
spring.security.user.name=admin
spring.security.user.password=admin
spring.security.user.roles=ADMIN

# Session Configuration
server.servlet.session.timeout=30m
```

### 3. Run the Application

**Using Gradle:**
```bash
# Unix/macOS
./gradlew bootRun

# Windows
gradlew.bat bootRun
```

**Using Maven:**
```bash
mvn spring-boot:run
```

### 4. Access the Application

- **Public Home**: http://localhost:8080/
- **Register**: http://localhost:8080/register
- **Login**: http://localhost:8080/login
- **Dashboard**: http://localhost:8080/private (requires authentication)
- **H2 Console**: http://localhost:8080/h2-console

---

## 🏗️ Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Browser UI    │    │  Spring Boot    │    │   H2 Database   │
│  (Tailwind)     │◄──►│   Application   │◄──►│   (In-memory)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                              │
                              ▼
                       ┌─────────────────┐
                       │ Spring Security │
                       │   (Filter Chain)│
                       └─────────────────┘
```

### Key Components

| Component | Purpose | Implementation |
|-----------|---------|----------------|
| **SecurityConfig** | Configures authentication & authorization | Spring Security Configuration |
| **AuthController** | Handles registration & login | REST Controller |
| **AppUser** | User entity with password encoding | JPA Entity |
| **AppUserRepository** | Database operations | Spring Data JPA |
| **PagesController** | Serves protected/public pages | MVC Controller |

---

## 📁 Project Structure

```
secureapp/
├── src/
│   ├── main/
│   │   ├── java/com/example/secureapp/
│   │   │   ├── SecureAppApplication.java      # Main application class
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java        # Security configuration
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java        # Registration endpoint
│   │   │   │   └── PagesController.java       # Page routing
│   │   │   ├── model/
│   │   │   │   └── AppUser.java               # User entity
│   │   │   ├── repository/
│   │   │   │   └── AppUserRepository.java     # Data access layer
│   │   │   └── service/
│   │   │       └── AppUserService.java        # Business logic
│   │   └── resources/
│   │       ├── application.properties         # Configuration
│   │       ├── static/
│   │       │   └── css/                       # Custom styles
│   │       └── templates/
│   │           ├── fragments/                 # Reusable components
│   │           ├── index.html                 # Public landing
│   │           ├── register.html              # Registration form
│   │           ├── login.html                 # Login form
│   │           └── private.html               # Protected dashboard
│   └── test/
│       └── java/com/example/secureapp/
│           ├── SecurityConfigTest.java        # Security tests
│           └── AuthControllerTest.java        # Controller tests
├── build.gradle                               # Gradle build script
├── README.md                                  # This file
└── images/                                    # Screenshots
```

---

## 🔐 Security Configuration

The application implements industry-standard security practices:

### Password Security
```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder(12); // Strength of 12
}
```

### CSRF Protection
- Enabled by default for all state-changing requests
- Custom CSRF token handling for AJAX requests

### Session Management
- Secure session cookies with `HttpOnly` and `SameSite` flags
- Configurable session timeout (default: 30 minutes)

### Authorization Rules
```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/", "/register", "/css/**", "/js/**").permitAll()
    .requestMatchers("/private/**").authenticated()
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .anyRequest().authenticated()
)
```

---

## 🚀 Deployment Guide

### Option 1: Docker Deployment

1.  **Create Dockerfile**:
    ```dockerfile
    FROM openjdk:17-jdk-slim
    COPY build/libs/*.jar app.jar
    EXPOSE 8080
    ENTRYPOINT ["java", "-jar", "/app.jar"]
    ```

2.  **Build and Run**:
    ```bash
    # Build the application
    ./gradlew build

    # Build Docker image
    docker build -t secureapp .

    # Run container
    docker run -p 8080:8080 secureapp
    ```

### Option 2: Production Database Setup

**PostgreSQL Configuration**:
```properties
# Disable H2
spring.h2.console.enabled=false

# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/secureapp
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA for Production
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

Add dependency:
```gradle
implementation 'org.postgresql:postgresql'
```

### Option 3: Cloud Deployment (Heroku)

1.  **Create Procfile**:
    ```
    web: java -jar build/libs/secureapp-0.0.1-SNAPSHOT.jar
    ```

2.  **Deploy**:
    ```bash
    # Install Heroku CLI
    heroku create your-app-name
    heroku config:set JAVA_OPTS="-Xmx512m -Xms256m"
    git push heroku main
    ```

---

## 🧪 Testing

### Run Tests
```bash
# Using Gradle
./gradlew test

# Using Maven
mvn test
```

### Test Coverage
- Unit tests for controllers
- Security configuration tests
- Repository layer tests
- Integration tests for authentication flow

### Manual Testing Checklist
- [ ] Registration with valid data
- [ ] Registration with duplicate email
- [ ] Login with correct credentials
- [ ] Login with incorrect credentials
- [ ] Access protected page without authentication
- [ ] Access protected page after login
- [ ] Session timeout behavior
- [ ] CSRF protection

---

## 🔧 Customization Guide

### Adding New User Roles

1.  **Update AppUser entity**:
    ```java
    @Enumerated(EnumType.STRING)
    private Role role; // Add Role enum: USER, ADMIN, MANAGER
    ```

2.  **Update SecurityConfig**:
    ```java
    .requestMatchers("/manager/**").hasRole("MANAGER")
    ```

### Custom Login Page

Modify `src/main/resources/templates/login.html`:
```html
<form th:action="@{/login}" method="post">
    <input type="hidden" th:name="${_csrf.parameterName}" th:value="${_csrf.token}"/>
    <!-- Your custom form fields -->
</form>
```

### Email Verification

Add dependency:
```gradle
implementation 'org.springframework.boot:spring-boot-starter-mail'
```

Configure in `application.properties`:
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

---

## 🐛 Troubleshooting

### Common Issues

| Issue | Solution |
|-------|----------|
| **404 on registration** | Check `@RequestMapping` paths in AuthController |
| **Login redirect loop** | Verify `defaultSuccessUrl` configuration |
| **Database connection errors** | Check database URL and credentials |
| **CSS not loading** | Ensure static resources are permitted in SecurityConfig |
| **CSRF token missing** | Include CSRF token in forms or disable for APIs |

### Debug Mode

Enable debug logging:
```properties
logging.level.org.springframework.security=DEBUG
logging.level.org.springframework.web=DEBUG
```

---

## 📚 API Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/` | Public home page | No |
| GET | `/register` | Registration form | No |
| POST | `/register` | Create new user | No |
| GET | `/login` | Login form | No |
| POST | `/login` | Authenticate user | No |
| GET | `/private` | User dashboard | Yes |
| POST | `/logout` | Logout user | Yes |

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- Spring Team for the excellent framework
- Tailwind CSS for the utility-first CSS framework
- Community contributors and testers

---

## 📞 Support

For questions and support:
- Create an issue on GitHub
- Email: imrajeevnayan@gmail.com
- Documentation: [Wiki](https://github.com/imrajeevnayan/spring-boot-auth-ui/wiki)

---

**Built with ❤️ using Spring Boot 3**