# Viva Notes: Student Management System

## 1. Big picture
Browser -> **AuthFilter** (checks session) -> either a **Servlet** (/login, /logout) or Spring's **DispatcherServlet**
-> **Controller** -> **DAO** (JDBC) -> **MySQL**; the controller returns a view name -> **JSP** renders HTML.

Layers: Model (Student, Admin) | DAO (database) | Controller (request handling) | View (JSP).

## 2. Where each technology is used
| Technology | Where | What it does |
|---|---|---|
| JDBC | `StudentDaoImpl`, `AdminDaoImpl` | Connection, PreparedStatement, ResultSet for all CRUD |
| Java Servlet | `LoginServlet`, `LogoutServlet` | Login check, session creation/destruction |
| Filter | `AuthFilter` | Blocks unauthorized access to /admin/* and /student/* |
| HttpSession | `LoginServlet`, `LogoutServlet`, `AuthFilter`, `StudentController` | Stores userId, username, role; logout invalidates |
| JSP | `WEB-INF/views/*.jsp` | login, register, dashboards, list, form, profile (JSTL + EL) |
| Spring Core | `applicationContext.xml` | Defines beans (dataSource, studentDao, adminDao) and injects them (DI) |
| Spring MVC | `dispatcher-servlet.xml`, `controller/*` | DispatcherServlet, @Controller, @GetMapping/@PostMapping, ViewResolver |
| MySQL | `sql/schema.sql` | `admin` and `student` tables |

## 3. Request flows
**Login:** login.jsp (POST /login) -> LoginServlet -> hash entered password (SHA-256) -> get DAO bean from Spring
-> compare with stored hash -> on success create session (userId, username, role) -> redirect to dashboard.

**Protected page (e.g. /admin/students):** AuthFilter -> no session? redirect to login. Wrong role? 403.
Otherwise DispatcherServlet -> AdminController.list() -> studentDao.findAll() -> model -> "studentList" -> studentList.jsp.

**Student profile:** StudentController reads `userId` from the **session** (not from URL/form). So a student can
only ever see or update their own record. The update accepts only `mobile` and `address`.

**Logout:** LogoutServlet -> `session.invalidate()` -> redirect to login.

## 4. File-by-file (one line each)
- `Student.java`, `Admin.java`: JavaBeans (fields + getters/setters).
- `PasswordUtil`: SHA-256 hashing. `ValidationUtil`: server-side input checks.
- `StudentDao/AdminDao`: interfaces. `*DaoImpl`: JDBC code; DataSource is injected by Spring (setter injection).
- `LoginServlet/LogoutServlet`: `@WebServlet` servlets. `AuthFilter`: `@WebFilter`.
- `HomeController`: "/" -> redirect to login. `RegistrationController`: /register.
  `AdminController`: /admin/* CRUD. `StudentController`: /student/* profile.
- `web.xml`: registers Spring's `ContextLoaderListener` and `DispatcherServlet`, session timeout.
- `applicationContext.xml`: Spring Core beans. `dispatcher-servlet.xml`: Spring MVC setup.
- `header.jspf/footer.jspf`: shared page layout included with `<%@ include %>`.

## 5. Likely questions and short answers
**Q: What is JDBC? Steps?** Java API to talk to databases: load driver, get Connection, create PreparedStatement,
execute (executeQuery/executeUpdate), read ResultSet, close resources (we use try-with-resources).

**Q: Why PreparedStatement?** Prevents SQL injection (values are bound to `?`, not concatenated) and is precompiled.

**Q: Servlet lifecycle?** init() once -> service()/doGet()/doPost() per request -> destroy() on shutdown.

**Q: doGet vs doPost in LoginServlet?** GET shows the form; POST processes credentials (password not in URL).

**Q: What is a session? How does it work?** Server keeps data per user in `HttpSession`; browser holds only a
session ID in the `JSESSIONID` cookie. We store userId, username, role.

**Q: Session vs Cookies?** Session data lives on the server (safer); cookie data lives in the browser. We use HttpSession.

**Q: How do you restrict unauthorized access?** `AuthFilter` checks the session role before /admin/* and /student/*.

**Q: What is a Filter?** Code that runs before/after a servlet for matching URLs; here used for authentication.

**Q: What does `session.invalidate()` do?** Destroys the session and all its attributes (logout).

**Q: What is Spring IoC and DI?** Inversion of Control: the container creates and manages objects instead of us
using `new`. Dependency Injection: container passes dependencies in. Here Spring creates `dataSource`, injects it
into `studentDao` and `adminDao` (setter injection via `<property ref="dataSource"/>`), and `@Autowired` injects the
DAO into controllers.

**Q: Setter vs constructor injection?** Setter: via `setX()` and `<property>`. Constructor: via constructor args.
We used setter injection.

**Q: What is a bean?** An object created and managed by the Spring container.

**Q: Why an interface (StudentDao) plus an implementation?** Loose coupling: controllers depend on the interface,
so the implementation can be changed without touching them.

**Q: What is Spring MVC? Flow?** MVC framework. Request -> DispatcherServlet (front controller) -> HandlerMapping
finds the controller method -> controller returns view name -> ViewResolver maps "login" to `/WEB-INF/views/login.jsp`.

**Q: Why are JSPs in WEB-INF?** Files there cannot be opened directly by URL; they are reachable only through a
controller or servlet.

**Q: Why both Servlets and Spring MVC?** The syllabus requires both. Servlets handle login/logout (session work);
Spring MVC handles CRUD pages. `/login` and `/logout` match servlets; everything else goes to DispatcherServlet (mapped "/").

**Q: How does a servlet get Spring beans?** `WebApplicationContextUtils.getRequiredWebApplicationContext(servletContext).getBean(...)`,
because servlets are created by Tomcat, not Spring.

**Q: What do @Controller, @RequestMapping, @GetMapping, @PostMapping, @ModelAttribute, @PathVariable, @RequestParam do?**
@Controller: marks a web controller bean. @RequestMapping("/admin"): base URL. @GetMapping/@PostMapping: maps GET/POST.
@ModelAttribute: binds form fields to a Student object by matching names. @PathVariable: value from URL `/view/{id}`.
@RequestParam: a single form/query parameter.

**Q: What is the Model object?** Map of data passed from controller to JSP (`model.addAttribute("students", list)`).

**Q: What are JSTL and EL?** EL `${...}` reads data in JSP; JSTL tags (`c:forEach`, `c:if`, `c:out`) replace Java scriptlets.
`c:out` escapes HTML (prevents XSS).

**Q: How are passwords stored?** As a SHA-256 hash (64 hex chars). At login the entered password is hashed and the
hashes are compared. (Production systems add a salt and use BCrypt; kept simple here.)

**Q: How does a student only update mobile/address?** Controller accepts only those two `@RequestParam`s and the DAO query
is `UPDATE student SET mobile=?, address=? WHERE student_id=?`, with ID from the session.

**Q: How is Student ID auto-generated?** MySQL `AUTO_INCREMENT` primary key.

**Q: Why is delete a POST?** A GET link can be triggered by crawlers/prefetch/refresh; state changes should use POST.

**Q: Where is validation?** `ValidationUtil` (server side, always enforced) plus HTML `required`/`type`/`min`/`max` (browser side, convenience only).

**Q: Why redirect after POST ("redirect:/...")?** Post-Redirect-Get: prevents duplicate submission on page refresh.

**Q: What is `web.xml` for?** Deployment descriptor: registers the Spring listener and DispatcherServlet, session timeout.
**Q: What is ContextLoaderListener?** Starts the Spring root container at application startup and loads `applicationContext.xml`.

**Q: Known limitations (be honest)?** SHA-256 without salt; DriverManagerDataSource has no connection pooling; no password-change feature.
