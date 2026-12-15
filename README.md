# AI Career Assistant



An AI-powered career guidance platform designed to help job seekers improve their resumes, identify skill gaps, prepare for interviews, and find suitable job opportunities.



## Overview



AI Career Assistant uses Artificial Intelligence to provide personalized career insights and recommendations.



The project is being developed using Angular, Java Spring Boot, MySQL, and OpenAI API.



## Key Features



- **AI Resume Analyzer** – Analyze resumes and receive improvement suggestions.

- **Job Match Analyzer** – Compare resumes with job descriptions.

- **Skill Gap Analyzer** – Identify missing skills for target job roles.

- **AI Interview Preparation** – Practice interview questions and receive feedback.

- **Career Chatbot** – Get AI-powered career guidance.

- **Resume Improvement** – Receive suggestions to improve resume content.



## Technology Stack



### Frontend

- Angular

- TypeScript

- Bootstrap 5



### Backend

- Java 21

- Spring Boot 4

- Spring Data JPA

- Spring Security

- Maven



### Database

- MySQL



### AI Integration

- OpenAI API

- Prompt Engineering

- REST API Integration



## Project Structure



```text

AI-Career-Assistant/

├── backend/

│   ├── src/

│   ├── pom.xml

│   └── mvnw

├── frontend/

├── docs/

├── .gitignore

└── README.md

```



## Getting Started



### Prerequisites



- Java 21

- Node.js

- npm

- MySQL

- Angular CLI

- Git



### Backend Setup



1. Clone the repository.



```bash

git clone https://github.com/Gaurav-2511/ai-career-assistant.git

```



2. Navigate to the backend directory.



```bash

cd ai-career-assistant/backend

```



3. Configure your MySQL database and application properties.



4. Run the Spring Boot application.



Windows:



```cmd

mvnw.cmd spring-boot:run

```



## AI Integration



The planned AI workflow:



1. User uploads a resume.

2. Spring Boot receives the uploaded document.

3. Resume text is extracted.

4. Extracted text and a structured prompt are sent to the OpenAI API.

5. AI generates structured analysis.

6. Angular displays the results.



API keys and sensitive configuration must be stored securely on the backend and must never be committed to GitHub.



## Development Roadmap



- [x] Initialize Spring Boot backend

- [x] Initialize Git repository

- [x] Configure Git ignore rules

- [ ] Configure MySQL database

- [ ] Build Angular frontend

- [ ] Implement user authentication

- [ ] Integrate OpenAI API

- [ ] Implement AI Resume Analyzer

- [ ] Implement Job Match Analyzer

- [ ] Implement Skill Gap Analyzer

- [ ] Implement AI Interview Preparation

- [ ] Implement Career Chatbot

- [ ] Testing and deployment



## Author



**Gaurav Jalindar Lahamage**



GitHub: [Gaurav-2511](https://github.com/Gaurav-2511)



---



This project is being developed as a practical learning project to explore AI integration with Java Full Stack development.

