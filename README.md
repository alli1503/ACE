# ACE

**How to start:**

docker compose build

docker compose up -d

Login credentials:

Username: muscleman

Password: password

### Overview of the project 

We are developing a workout and fitness tracking application designed for users who want to track and improve their training routines. 
The application will allow the users to create their own personalized programs, log their exercises to track progressive overload, as well as follow pre-build workout programs adjusted according to their different goals.
The application will be built using microservices, each responsible for a specific domain. That ensures scalability, modularity, and flexibility for future expansion. This way we can have independent development and deployment of features like workout tracking, user management, and program generation, making the system easier to maintain and extend over time. 


### User stories:

_As a user, I want premade workout programs I can follow so that it is easier to know what exercises to do._
- The system must show a list of available workout programs (both prebuilt and self-built).
- Users should be able to pick one or more workout programs.
- The system must display these chosen workouts in a clear way that makes them easy to follow during training.

_As a user, I want to log my workouts so that I can track my progression at the gym._
- The system must allow the user to add workout data like exercises, weights, sets, reps and time.
- The workout logs should be stored and saved in the user’s account.
- The system must show a “history” so users can monitor progression over time.

_As a user, I want to create my own workout programs so that I can build a personalized training plan for myself._  
- The system must allow the users to create, edit and save their own workout programs.
- Custom programs must be saved in the database and appear together with premade programs.
- Programs should be editable by the user. 


### Architecture overview

ADD PICTURE OF DIAGRAM HERE

**Main components:**

**Frontend**: Provides UI for pages for browsing premade workouts, starting and logging workouts and getting an overview over completed workouts.

**User service**: For creating and handling of user accounts, authentication and personal data. (Nice to have)

**Workout service**: Handles workout programs, stats for the exercises in the workout and the sessions in the workout programs.

**Exercise service**: For handling exercise data.

**Tracking service**: Handles complete and incomplete workout sessions, “cleans” data if incomplete, and sends to progress service.

**Progress service**: Logs user workout activity and gives user history/progression data.

**Database services**: PostgreSQL is implemented for Exercise, Workout, Tracker, Progress and User.

