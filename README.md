# BookHub

A Java Servlet & JSP book marketplace web application enabling users to register, sign in, list books for sale, browse titles, and submit or manage book reviews.

> **Runnability Status (❌ Not Runnable Directly in Browser / Cloud Demo):**
> After inspecting the repository source code, `BookHub` cannot be run cleanly out of the box without refactoring and local Tomcat/MySQL setup for the following reasons:
> 1. **External MySQL Dependency (`book_hub`):** Servlets connect directly to `jdbc:mysql://localhost:3307/book_hub` (via `password.java` and `GetReview.java`), and no SQL schema/seed script is included in the repository.
> 2. **Incomplete Servlet/JSP Wiring:** `BookServlet.listBook()` is commented out, `all_books.jsp` renders static placeholder cards, `sell_books.jsp` inputs use `id` attributes without `name` attributes for form submission, `UserServlet` and `ProfileServlet` hardcode `http://localhost:8080/BookHub/...` redirects, and `GetReview.updateReview()` omits binding parameter `6` (`Review_id`).
> 3. **Legacy Build Configuration:** `pom.xml` targets Java 1.8 (`<maven.compliar.target>` typo) with Servlet 3.1 / JSP 2.3 and requires Apache Tomcat 8/9 + Maven.

## Context

Originally built for the Temasek Polytechnic **DVOPS (DevOps Essentials)** module to practice Java web application development alongside CI/CD and quality tooling (Maven, Jenkins, SonarQube, Selenium, TestNG, and JaCoCo).

## Technologies Used

| Layer | Technologies |
| --- | --- |
| **Backend & Web** | Java 8, `javax.servlet` 3.1, JSP 2.3, JSTL 1.2, Apache Tomcat |
| **Database** | MySQL (`mysql-connector-java` 8.0.32 via JDBC `PreparedStatement`) |
| **Frontend** | JSP, HTML5, CSS3, Bootstrap, Font Awesome, Swiper.js |
| **Build, QA & CI/CD** | Apache Maven (`war` packaging), JUnit 5, TestNG, Selenium WebDriver, JaCoCo, Jenkins, SonarQube |

## How It Works

### 1. Servlets & JDBC Data Access (`src/main/java/`)
- **`LoginServlet` & `RegisterServlet`:** Authenticate against and insert into the `users_details` MySQL table, storing `User_id` in the HTTP `HttpSession`.
- **`UserServlet` & `ProfileServlet`:** Mapped in `WEB-INF/web.xml` to `/UserServlet/*` and `/ProfileServlet/*` for listing, editing, updating, and deleting user records (`user_management.jsp`, `my_profile.jsp`, `userEdit.jsp`, `profileEdit.jsp`).
- **`BookServlet` & `Book` / `BookList`:** Handles posting new books into the `books` table and models catalog/cart capacity.
- **`ReviewServlet` & `GetReview` / `Reviews`:** Inserts, lists, updates, and deletes book reviews in the `reviews` table (`reviews.jsp`, `reviews_main.jsp`, `create_review.jsp`, `reviewEdit.jsp`).

### 2. Models & Unit Tests (`src/test/java/`)
- Includes `Book`, `BookList`, `User`, `Reviews`, `ReviewList`, and `WishList` Java classes covered by JUnit/TestNG/Selenium test suites (`BookTest`, `ReviewTest`, `CReviewTest`, `LoginTest`, `WishListTest`) configured with JaCoCo code coverage in `pom.xml`.

## Project Structure

```text
BookHub/
├── pom.xml                       # Maven WAR build, Servlet/MySQL/Selenium/JaCoCo config
├── testng.xml                    # TestNG test suite definition
├── src/
│   ├── main/
│   │   ├── java/                 # Servlets (Book, Login, Register, User, Profile, Review) & models
│   │   └── webapp/
│   │       ├── WEB-INF/web.xml   # Servlet & welcome-file mappings
│   │       ├── *.jsp             # Storefront, login, catalog, checkout, reviews & admin JSPs
│   │       └── css/              # Bootstrap & BookHub stylesheets
│   └── test/java/                # JUnit / TestNG / Selenium test cases
└── README.md
```

## Running Locally (Eclipse + Tomcat + MySQL)

1. Clone the repository:
   ```bash
   git clone https://github.com/domisplaying/BookHub.git
   ```
2. Import as an existing Maven Project in Eclipse IDE (or build with Maven).
3. Start a local MySQL server on port `3307` (or update `src/main/java/password.java` and `GetReview.java`) with a `book_hub` schema containing `users_details`, `books`, and `reviews` tables.
4. Deploy the project to **Apache Tomcat 9** (port `8090`/`8080`) and open `http://localhost:8090/BookHub/`.
