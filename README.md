# ACE

How to start:

docker compose build

docker compose up -d

Login credentials:

Username: muscleman

Password: password

Overview of the project 

We are developing a workout and fitness tracking application designed for users who want to track and improve their training routines. 
The application will allow the users to create their own personalized programs, log their exercises to track progressive overload, as well as follow pre-build workout programs adjusted according to their different goals.
The application will be built using microservices, each responsible for a specific domain. That ensures scalability, modularity, and flexibility for future expansion. This way we can have independent development and deployment of features like workout tracking, user management, and program generation, making the system easier to maintain and extend over time. 


Priority user stories:

As a user, I want premade workout programs I can follow so that it is easier to know what exercises to do.

As a user, I want to log my workouts so that I can track my progression at the gym.

As a user, I want to create my own workout programs so that I can build a personalized training plan for myself.

As a user, I want to see my previous workouts to keep track(?)

Requirements

From “I want premade workout programs I can follow”:
- The system must show a list of available workout programs (both prebuilt and self-built).
- Users should be able to pick one or more workout programs.
- The system must display these chosen workouts in a clear way that makes them easy to follow during training.

From “I want to log my workouts”:
- The system must allow the user to add workout data like exercises, weights, sets, reps and time.
- The workout logs should be stored and saved in the user’s account.
- The system must show a “history” so users can monitor progression over time.

From “I want to create my own workout programs”:
- The system must allow the users to create, edit and save their own workout programs.
- Custom programs must be saved in the database and appear together with premade programs.
- Programs should be editable by the user. 

Architecture overview

Main components:

User service: for creating and handling of user accounts, authentication and personal data. (Nice to have)
Workout service: handles workout programs (pre-built and user created). (Must have)
Exercise service: stores exercise data. (Must have)
Tracking services: logs user workout activity and gives user history/progression data.
Session resolver: Handles complete and incomplete workout sessions, “cleans” data if incomplete, and sends to tracking service
Database services: databases for each service. (Must have)
Frontend: provides UI for pages for workout browsing, workout creation, logging sessions and viewing history. (Nice to have)





