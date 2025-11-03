package org.ace.workout.service;

import jakarta.annotation.PostConstruct;
import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;
import org.ace.workout.repository.ExerciseStatsRepository;
import org.ace.workout.repository.WorkoutRepository;
import org.ace.workout.repository.WorkoutSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutServiceImpl implements WorkoutService {


    private final ExerciseClient exerciseClient;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private WorkoutSessionRepository sessionRepository;

    @Autowired
    private ExerciseStatsRepository statsRepository;

    @Autowired
    public WorkoutServiceImpl(ExerciseClient exerciseClient) {
        this.exerciseClient = exerciseClient;
    }

    //private final Workout workout = new Workout();
    //private final WorkoutSession workoutSession = new WorkoutSession();

    // -------------------- Workout --------------------
    @Override
    public List<Workout> findAllWorkouts() {
        return workoutRepository.findAll();
    }

    @Override
    public Workout findWorkoutById(Long id) {
        return workoutRepository.findById(id).orElse(null);
    }

    @Override
    public Workout saveWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    @Override
    public List<Workout> saveAllWorkouts(List<Workout> workouts) {
        return workoutRepository.saveAll(workouts);
    }

    @Override
    public void deleteWorkoutById(Long id) {
        workoutRepository.deleteById(id);
    }

    @Override
    public void deleteAllWorkouts() {
        workoutRepository.deleteAll();
    }

    // -------------------- WorkoutSession --------------------
    @Override
    public List<WorkoutSession> findAllSessions() { return null; }

    @Override
    public WorkoutSession findSessionById(Long id) { return null; }

    @Override
    public WorkoutSession saveSession(WorkoutSession session) { return null; }

    @Override
    public List<WorkoutSession> saveAllSessions(List<WorkoutSession> sessions) { return null; }

    @Override
    public void deleteSessionById(Long id) {}

    @Override
    public void deleteAllSessions() {}

    // -------------------- ExerciseStats --------------------
    @Override
    public List<ExerciseStats> findAllExerciseStats() { return null; }

    @Override
    public ExerciseStats findExerciseStatsById(Long id) { return null; }

    @Override
    public ExerciseStats saveExerciseStats(ExerciseStats stats) { return null; }

    @Override
    public List<ExerciseStats> saveAllExerciseStats(List<ExerciseStats> statsList) { return null; }

    @Override
    public void deleteExerciseStatsById(Long id) {}

    @Override
    public void deleteAllExerciseStats() {}

    /*
    @PostConstruct
    public void init() {

        try {
            List<ExerciseDto> exercises = exerciseClient.getExercises();

            workout.setId(1L);
            workout.setName("Push/Pull/Legs");
            workout.setGoal("Hypertrophy");

            WorkoutSession pushDay = new WorkoutSession("Push");
            WorkoutSession pullDay = new WorkoutSession("Pull");
            WorkoutSession legDay = new WorkoutSession("Legs");

            for (ExerciseDto exerciseDto : exercises) {
                String name = exerciseDto.getName().toLowerCase();

                ExerciseStats stats = new ExerciseStats(0, 0, 4, 10);

                if (name.contains("pull-up") || (name.contains("curl"))) {
                    pullDay.addExercise(exerciseDto.getName(), stats);
                } else if (name.contains("squat")) {
                    legDay.addExercise(exerciseDto.getName(), stats);
                }
            }

            workout.addDay(pushDay);
            workout.addDay(pullDay);
            workout.addDay(legDay);


            /*workout.setId(1L);
            workout.setName("Push/Pull/Legs");
            workout.setGoal("Hypertrophy");
            for (ExerciseDto exerciseDto : exercises) {
                ExerciseStats stats = new ExerciseStats(0, 0L, 0, 0);
                System.out.println(exerciseDto.getName() + " |   | " + stats);

                workout.addExercise(exerciseDto.getName(), stats);
            }*//*
            System.out.println("Exercises loaded successfully!");
        } catch (Exception e) {
            System.err.println("Error loading exercises: " + e.getMessage());
        }
    }

    @Override
    public List<Workout> getWorkout(){
        return new ArrayList<>(workouts.values());
    }

    @Override
    public Workout addWorkout(Workout workout){
        if (workout.getId() == null) {
            workout.setId((long) (workouts.size() + 1));
        }
        workouts.put(workout.getId(), workout);
        return workout;

    }

*/
}
