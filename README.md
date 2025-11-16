# ACE

**How to start:**

docker compose build

docker compose up -d

docker compose up -d --scale exercise=2 --scale workout=2 --scale tracker=2 --scale progress=2

Login credentials:

To log in to the application:
- Username: muscleman
- Password: password

To log in to RabbitMQ:
 - Username: guest
 - Password: guest

### Overview of the project 

_Team members: 19, 13, 27_

The project is a workout and fitness tracking application designed for users who want to track and improve their training routines. The application will allow the users to create their own personalized programs, log their exercises to track progressive overload, as well as follow pre-build workout programs adjusted according to their different goals. The system consists of microservices, each responsible for a specific domain, which communicates through REST and asynchronous messaging. 
The log in is handled by the User service, and when logged in, the user will be able to explore the application. The frontend retrieves workout programs from the Workout service, exercise data from the Exercise service, and the users progress from the progress service. 
When a user start a new session, the data is collected and handled by the Tracker service. When the session is done, the Tracker service publishes session data to RabbitMQ, and Progress service consumes the message and stores the session. 
The application is built using microservices, each responsible for a specific domain. That ensures scalability, modularity, and flexibility for future expansion. This way we can have independent development and deployment of features like workout tracking, user management, and program generation, making the system easier to maintain and extend over time. 

### User stories and requirements:

_As a user, I want premade workout programs I can follow so that it is easier to know what exercises to do._
- The system must show a list of available workout programs (both prebuilt and self-built).
- Users should be able to pick one or more workout programs.
- The system must display these chosen workouts in a clear way that makes them easy to follow during training.

_As a user, I want to log my workouts so that I can keep track of what I’ve done and measure my performance over time._
- The system must allow the user to start a workout.
- The user should be able to choose an exercise from a list, and add data like weight, sets and reps.
- The system tracks the workout duration automatically.
- The user can end a workout, which finalizes the session and stores all data.

_As a user, I want to view my progression for each exercise so that i can monitor how my performance improves over time._
- The system stores all logged exercise data under the user's account.
- The history includes date, volume, duration and estimated 1RM.
- The system visualizes changes over time to highlight progression trends. 

_As a user, I want to create my own workout programs so that I can build a personalized training plan for myself._  
- The system must allow the users to create, edit and save their own workout programs.
- Custom programs must be saved in the database and appear together with premade programs.

_As a developer, I want the microservices to be scalable and modular_  
- The services must have a clear structure and be responsible for a specific domain
- The different services must be independently developed and deployed
- The system must be easy to maintain and extend over time


### Architecture overview

<img width="891" height="596" alt="image" src="https://github.com/user-attachments/assets/1253ece7-38ef-4b46-bbe3-7125aa3e8385" />


**Main components:**

**Frontend**: 

The user interface for interacting with the system. 
It provides pages for:
 - Browsing premade workout programs
 - Logging workout sessions
 - Reviewing a history of completed exercises

**User service**: 

Responsible for:
 - Management of user accounts
 - Authentication and authorization

**Workout service**: 

Responsible for:
 - Managing workout programs
 - Organizing exercises within sessions
 - Statistics for the exercises in the workout

**Exercise service**: 

Responsible for:
- Storing exercise-related information

**Tracker service**: 

Responsible for:
 - Handling the completed workout sessions
 - Sending the data to progress service

**Progress service**: 

Responsible for:
 - Giving the user an overview of exercise history and progression

**Database services**: 

A PostgreSQL database is implemented for Exercise, Workout, Tracker, Progress and User.

**Consul**

This provides:
 - Automatic registration and health checks for each of the running services
 - Overview of where each service instance is running

**RabbitMQ**

RabbitMQ is established for asynchronous communication between the Tracking and Progress Service.
It is used to:
 - Publish the session data stored in Tracker
 - Ensure delivery even if services are temporarily unavailable through queue messages
 - Allows the Progress Service to process sessions independently

### Contributions and responsibilites

When starting the project, candidate 13 had the front end as main responsibility. Candidate 13 also worked on the workout service, as well as progress service to make the connection between the frontend and backend go smoothly, and make the data easily fetched and presented on the front end side of the project.
Candidate 27 worked on the connection between exercise and workout, as well as the services of all modules, with the main goal being that a data transfer object was sent to frontend instead of the actual object, to make sure the data remains protected. Candidate 27 had the responsibility of making consul and gateway work. Candidate 19 had the Tracker and Progress services, and the RabbitMQ connection between them as their main responsibility. Candidate 19 also worked on making the user service, as well as the controllers in workout. Even if we had our own responsibilites, we collaborated on most of the application's features and helped each other out when we ran into a problem.
