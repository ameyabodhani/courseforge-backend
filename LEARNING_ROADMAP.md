# CourseForge — Learning Roadmap
### Full Stack Learning Path: Spring Boot Backend + React Frontend

> **Goal:** Build CourseForge, a real-world Course Management Platform, while mastering Java, Spring Boot, React, and cloud/infra technologies — one task at a time.

## Repo Structure
| Repo | Folder | Purpose |
|------|--------|---------|
| `courseforge-backend` | `d:\springrest\courseforge-backend` | This repo — Spring Boot REST API |
| `courseforge-frontend` | *(your existing frontend folder)* | React UI |

---

## How to Use This File
- Each phase builds on the previous one
- Tasks marked `[x]` are done, `[ ]` are pending
- After each task, commit your code with a meaningful message
- Ask questions, break things, fix them — that's the loop

---

## Phase 1 — Java & Spring Boot Basics
> **Project scope:** Clean up and solidify the existing `courseforge-backend` CRUD app

### 1.1 Java Fundamentals Refresh
- [ ] Understand OOP: classes, objects, inheritance, interfaces, abstraction
- [ ] Learn Java Collections: List, Map, Set — when to use which
- [ ] Understand generics (why `JpaRepository<Courses, Long>` looks the way it does)
- [ ] Lambda expressions and streams (used heavily in Spring)
- [ ] Exception handling: checked vs unchecked, try-catch-finally
- [ ] Understand `Optional<T>` — Spring uses it everywhere

### 1.2 Spring Boot Core Concepts
- [ ] What is Spring IoC container and Dependency Injection (DI)?
- [ ] Difference between `@Component`, `@Service`, `@Repository`, `@Controller`
- [ ] What `@SpringBootApplication` actually does (3 annotations in 1)
- [ ] How `application.properties` / `application.yml` works
- [ ] Spring Boot auto-configuration — why you don't write boilerplate XML
- [ ] Bean lifecycle and `@Autowired` vs constructor injection

### 1.3 REST API Design
- [ ] Understand HTTP methods: GET, POST, PUT, PATCH, DELETE
- [ ] HTTP status codes: 200, 201, 400, 404, 409, 500
- [ ] Fix current endpoints to return proper `ResponseEntity` with correct status codes
- [ ] Add input validation using `@Valid`, `@NotBlank`, `@NotNull` (Bean Validation)
- [ ] Add global exception handler using `@ControllerAdvice`
- [ ] Add a standard error response body (not just status codes)

### 1.4 Spring Data JPA Deep Dive
- [ ] Understand JPA entities, `@Entity`, `@Table`, `@Column`
- [ ] Primary keys: `@Id`, `@GeneratedValue` strategies
- [ ] Write custom queries using `@Query` (JPQL and native SQL)
- [ ] Add pagination and sorting using `Pageable`
- [ ] Add a second entity (e.g., `Student`) and create a `@ManyToMany` relationship with `Courses`
- [ ] Understand lazy vs eager loading

### 1.5 Task — Improve Existing App
- [ ] Rename `Courses` entity to `Course` (singular — best practice)
- [ ] Add fields: `duration` (int, in hours), `price` (Double), `createdAt` (LocalDateTime), `category` (String)
- [ ] Add `Student` entity with `name`, `email`, `enrolledAt`
- [ ] Create enrollment relationship: a student can enroll in many courses
- [ ] Add `/courses/{id}/students` endpoint — list students in a course
- [ ] Add `/students/{id}/courses` endpoint — list courses a student is in
- [ ] Write unit tests for the service layer using JUnit 5 + Mockito

---

## Phase 2 — React Basics & Frontend Integration
> **Project scope:** Build a React frontend that talks to your Spring Boot API

### 2.1 React Fundamentals
- [ ] Set up React project using Vite: `npm create vite@latest frontend -- --template react`
- [ ] Understand JSX syntax
- [ ] Functional components and props
- [ ] `useState` and `useEffect` hooks
- [ ] Event handling in React
- [ ] Conditional rendering and lists (`.map()`)

### 2.2 Calling Your API from React
- [ ] Use `fetch` or `axios` to call `GET /courses`
- [ ] Display course list in a table/card component
- [ ] Add a form to create a new course (`POST /courses`)
- [ ] Add edit and delete buttons
- [ ] Handle loading and error states

### 2.3 React Router & State Management
- [ ] Install and configure `react-router-dom`
- [ ] Create routes: `/`, `/courses`, `/courses/:id`, `/students`
- [ ] Pass data between components via props and context
- [ ] (Optional) Introduction to Zustand or Redux Toolkit for global state

### 2.4 Styling
- [ ] Add Tailwind CSS or Material UI
- [ ] Make the UI responsive (mobile-friendly)
- [ ] Create a clean dashboard layout with sidebar navigation

### 2.5 CORS & API Integration
- [ ] Add `@CrossOrigin` or global CORS config in Spring Boot
- [ ] Connect React app to backend running on `localhost:8080`
- [ ] Use environment variables in React for API base URL

---

## Phase 3 — Security & Authentication
> **Project scope:** Add login/signup and protect API routes

### 3.1 Spring Security Basics
- [ ] Understand filters, authentication, and authorization
- [ ] Add `spring-boot-starter-security` dependency
- [ ] Configure `SecurityFilterChain` (new Spring Security 6 style)
- [ ] Permit public endpoints, protect private ones

### 3.2 JWT Authentication
- [ ] Add `jjwt` library
- [ ] Create `AuthController` with `/auth/register` and `/auth/login`
- [ ] Generate JWT token on login
- [ ] Add JWT filter to validate token on every request
- [ ] Add `User` entity with roles: `ROLE_ADMIN`, `ROLE_STUDENT`
- [ ] Only admins can create/delete courses; students can only enroll

### 3.3 React Auth Integration
- [ ] Create login and register pages in React
- [ ] Store JWT in `localStorage` or `httpOnly` cookie
- [ ] Send `Authorization: Bearer <token>` header with every API call
- [ ] Add protected routes in React Router
- [ ] Handle token expiry and redirect to login

---

## Phase 4 — Caching with Redis
> **Project scope:** Speed up repeated reads with Redis

### 4.1 Redis Basics
- [ ] What is Redis? Key-value in-memory store
- [ ] Install Redis locally (or use Docker: `docker run -d -p 6379:6379 redis`)
- [ ] Understand Redis data structures: String, List, Hash, Set

### 4.2 Spring Boot + Redis
- [ ] Add `spring-boot-starter-data-redis` dependency
- [ ] Configure Redis in `application.properties`
- [ ] Use `@Cacheable` on `getAllCourses()` and `getCourseById()`
- [ ] Use `@CacheEvict` on create/update/delete
- [ ] Use `@CachePut` on update
- [ ] Monitor cache hits in logs

### 4.3 Session Management (Bonus)
- [ ] Use Redis to store user sessions via Spring Session
- [ ] Understand the difference between stateless JWT and stateful session

---

## Phase 5 — Messaging with Kafka
> **Project scope:** Add event-driven behavior to the app

### 5.1 Kafka Basics
- [ ] What is Kafka? Topics, partitions, producers, consumers
- [ ] Run Kafka locally with Docker Compose
- [ ] Understand why Kafka over a direct service call (decoupling, async, resilience)

### 5.2 Spring Boot + Kafka
- [ ] Add `spring-kafka` dependency
- [ ] Configure Kafka producer and consumer in `application.properties`
- [ ] Publish an event to topic `course-enrolled` when a student enrolls
- [ ] Create a `NotificationService` consumer that listens to `course-enrolled`
- [ ] Log or simulate sending a welcome email on enrollment
- [ ] Add a `course-created` topic — notify admins when a new course is added

### 5.3 Dead Letter Topics & Error Handling
- [ ] What happens when a consumer fails?
- [ ] Configure dead letter topic (DLT) for failed messages
- [ ] Add retry logic with `@RetryableTopic`

---

## Phase 6 — Docker & Containerization
> **Project scope:** Package and run everything in containers

### 6.1 Docker Basics
- [ ] What is Docker? Images vs containers
- [ ] Write a `Dockerfile` for the Spring Boot app
- [ ] Build and run the container: `docker build` and `docker run`
- [ ] Write a `Dockerfile` for the React app (using nginx)

### 6.2 Docker Compose
- [ ] Write a `docker-compose.yml` with: Spring Boot, React, MySQL, Redis, Kafka, Zookeeper
- [ ] Use environment variables for secrets (no hardcoded passwords)
- [ ] Run the full stack with `docker-compose up`
- [ ] Understand networking between containers

---

## Phase 7 — Cloud Deployment

### 7.1 Deploy on AWS
- [ ] Create an AWS account and understand the free tier
- [ ] Deploy MySQL on **RDS**
- [ ] Deploy Spring Boot on **Elastic Beanstalk** or **EC2**
- [ ] Deploy React on **S3 + CloudFront**
- [ ] Deploy Redis on **ElastiCache**
- [ ] Deploy Kafka on **Amazon MSK**
- [ ] Set up environment variables using **AWS Secrets Manager**
- [ ] Understand IAM roles and permissions

### 7.2 Deploy on Azure
- [ ] Create an Azure account
- [ ] Deploy Spring Boot on **Azure App Service**
- [ ] Deploy React on **Azure Static Web Apps**
- [ ] Use **Azure Database for MySQL**
- [ ] Use **Azure Cache for Redis**
- [ ] Use **Azure Event Hubs** (Kafka-compatible)
- [ ] Set up CI/CD with **Azure DevOps Pipelines**

### 7.3 Infrastructure as Code (Bonus)
- [ ] Introduction to **Terraform**
- [ ] Write a Terraform config to provision AWS resources
- [ ] Understand the idea of infra being reproducible and version-controlled

---

## Phase 8 — Monitoring & Observability
> **Project scope:** Know what's happening in production

### 8.1 Logging
- [ ] Understand log levels: TRACE, DEBUG, INFO, WARN, ERROR
- [ ] Configure Logback in Spring Boot
- [ ] Add structured JSON logging for production
- [ ] (Optional) Ship logs to **ELK Stack** (Elasticsearch + Logstash + Kibana)

### 8.2 Metrics & Tracing
- [ ] Add `spring-boot-starter-actuator` — expose `/actuator/health`, `/actuator/metrics`
- [ ] Add **Micrometer + Prometheus** for metrics scraping
- [ ] Visualize metrics in **Grafana**
- [ ] Add distributed tracing with **OpenTelemetry + Zipkin**

---

## Phase 9 — CI/CD & Best Practices
> **Project scope:** Automate testing and deployment

### 9.1 GitHub Actions
- [ ] Create a GitHub repo and push all code
- [ ] Write a workflow to build and test on every push
- [ ] Add a workflow to build Docker images and push to Docker Hub
- [ ] Add a deploy step to AWS/Azure on merge to `main`

### 9.2 Code Quality
- [ ] Add **SonarQube** or **SonarCloud** for static analysis
- [ ] Write integration tests using **Testcontainers** (spins up real MySQL in Docker for tests)
- [ ] Measure code coverage — aim for >70%

---

## Phase 10 — Advanced Topics (Stretch Goals)

| Topic | What to Learn |
|-------|--------------|
| **Microservices** | Split app into Course Service, Student Service, Auth Service |
| **API Gateway** | Route all traffic through Spring Cloud Gateway |
| **Service Discovery** | Use Eureka or Consul for service registry |
| **gRPC** | Replace REST between internal services with gRPC |
| **GraphQL** | Add a GraphQL endpoint alongside REST |
| **WebSockets** | Real-time enrollment notifications in React |
| **Elasticsearch** | Full-text search across course titles and descriptions |
| **Rate Limiting** | Throttle API with Bucket4j or Redis |
| **Feature Flags** | Use Unleash or LaunchDarkly |

---

## Final App — What You'll Have Built

```
Course Management Platform
├── React Frontend (Vite + Tailwind)
│   ├── Auth (login/register)
│   ├── Course catalog with search & filter
│   ├── Student dashboard
│   └── Admin panel
├── Spring Boot Backend
│   ├── REST API (JWT secured)
│   ├── Redis caching
│   ├── Kafka events (enrollment, notifications)
│   └── MySQL database (JPA)
├── Infrastructure
│   ├── Docker Compose (local)
│   ├── AWS / Azure deployment
│   ├── CI/CD via GitHub Actions
│   └── Grafana + Prometheus monitoring
```

---

## Commit Convention
Use this format for all commits:
```
feat: add enrollment API endpoint
fix: correct HTTP status on course not found
chore: add Redis caching to course service
docs: update roadmap — Phase 1.3 complete
```

---

*Start with Phase 1.1 — once Java fundamentals feel solid, the rest of Spring Boot will click into place.*
