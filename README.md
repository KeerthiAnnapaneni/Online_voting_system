# Online Voting System 🗳️

A secure and efficient web application that allows eligible users to register, log in, and cast a single vote. Built using **Spring Boot**, **Hibernate (JPA)**, **Thymeleaf**, and **MySQL**, this project ensures data integrity and voter authentication throughout the process.

## Features 📋

- 🔐 **User Registration & Login**
- 🧾 **Aadhar & Voter ID Validation**
- 🗳️ **Single Vote Casting Mechanism**
- ❌ **Duplicate Vote Prevention**
- 🧩 **Session Handling**
- ⚙️ **Extensible for Admin Panel**
## Technologies Used 🛠️

| Layer       | Technology       |
|-------------|------------------|
| Backend     | Spring Boot, Hibernate (JPA) |
| Frontend    | Thymeleaf, HTML, CSS         |
| Database    | MySQL                        |
| Tools/IDE   | IntelliJ                     |
| Build Tool  | Maven                        |

## 👣 User Flow

### Home Page
➤ Entry point with links to Register or Login.

### User Registration
➤ New users sign up by entering:
- Username
- Email
- Password
- Aadhar Number
- Voter ID  
✅ Data is validated and stored in the database.

### User Login
➤ Registered users log in using:
- Email
- Password  
🔐 Credentials are verified against the database.

### Voting Page
➤ Once logged in, users can view voting options.  
✅ If the user has not voted, they are allowed to vote.  
❌ If the user has already voted, they are shown a message preventing further voting.

### Vote Submission
➤ The vote is saved.

### Logout or Redirect
➤ User is logged out or redirected after voting.
.
## What I Learned 🎓

1. ✅ I learned how to build a full-stack web application using Spring Boot as the backend framework. This included setting up the project structure, creating necessary configurations, and running the application using embedded Tomcat.

2. 🧠 I understood how to use Thymeleaf as a template engine to connect HTML pages with Java code. I used it to display dynamic content, handle form inputs, and show error or success messages from the backend.

3. 🛡️ I learned how to take user input from forms (like username, email, password, Aadhar, and voter ID), validate them properly, and save the data into a database using Spring Data JPA with MySQL.

4. 🔐 I explored how user login and authentication works. I implemented email and password verification and showed appropriate error messages if the credentials were incorrect or missing.

5. 📊 I learned how to control user actions based on their state. For example, if the user has already voted, they are blocked from voting again, ensuring that the vote is submitted only once per user.

6. 🔄 I learned how to manage user flow, including redirecting users to appropriate pages like login, voting, or confirmation. I also handled session behavior and understood the lifecycle of a user from registration to logout.



##  Project Structure 📂

```
online-voting-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── voting/
│   │   │               ├── controller/
│   │   │               │   ├── UserController.java
│   │   │               │   └── VoteController.java
│   │   │               ├── model/
│   │   │               │   ├── Candidate.java
│   │   │               │   └── User.java
│   │   │               ├── repository/
│   │   │               │   ├── CandidateRepository.java
│   │   │               │   └── UserRepository.java
│   │   │               ├── service/
│   │   │               │   ├── CandidateService.java
│   │   │               │   └── UserService.java
│   │   │               └── OnlineVotingSystemApplication.java
│   │   ├── resources/
│   │   │   ├── templates/
│   │   │   │   ├── login.html
│   │   │   │   ├── register.html
│   │   │   │   ├── result.html
│   │   │   │   └── vote.html
│   │   │   └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── voting/
│                       └── OnlineVotingSystemApplicationTests.java
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md

```
## Future Improvements 📈

- Role-based admin dashboard
- Dynamic candidate management
- Email verification
- Security enhancements (encryption, CSRF protection)





## 👨‍💻 Author

- LinkedIn: [Annapaneni Bhajarangh ](https://www.linkedin.com/in/bhajarangh-annapaneni/)
- Gmail: @bannuannapaneni3789@gmail.com
