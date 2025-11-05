package org.ace.workout.service;

import jakarta.annotation.PostConstruct;
import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.dto.SessionDto;
import org.ace.workout.dto.StatsDto;
import org.ace.workout.dto.WorkoutDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;
import org.ace.workout.repository.ExerciseStatsRepository;
import org.ace.workout.repository.WorkoutRepository;
import org.ace.workout.repository.WorkoutSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
    private ExerciseStatsRepository exerciseStatsRepository;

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

    /*
    *         return workouts.stream().map(w -> new Workout(
                w.getId(),
                w.getName(),
                w.getGoal(),
                w.getSessions().stream()
                        .map(s -> new WorkoutSession(
                                s.getId(),
                                s.getDay(),
                                s.getSessionType(),
                                s.getExercises().stream()
                                        .map(e -> new ExerciseStats(
                                                e.getId(),
                                                e.getExerciseId(),
                                                e.getMinutes(),
                                                e.getKg(),
                                                e.getSets(),
                                                e.getReps()))
                                        .toList()
                        ))
                        .toList()
        )).toList();*/
    @Override
    public Workout findWorkoutById(Long id) {
        return workoutRepository.findById(id).orElse(null);
    }

    @Override
    public Workout saveWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    @Override
    public Workout saveWorkout(WorkoutDto workoutDto) {
        List<WorkoutSession> sessions = new ArrayList<>();
        List<Long> sessionIds = workoutDto.getSessionIds();
        for (Long sessionId : sessionIds) {
            WorkoutSession session = findSessionById(sessionId);
            sessions.add(session);
        }
        return workoutRepository.save(new Workout(
                workoutDto.getName(),
                workoutDto.getGoal(),
                sessions
        ));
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
    public List<WorkoutSession> findAllSessions() {
        return sessionRepository.findAll();
    }

    @Override
    public WorkoutSession findSessionById(Long id) {
        return sessionRepository.findById(id).orElse(null);
    }

    @Override
    public WorkoutSession saveSession(WorkoutSession session) {
        return sessionRepository.save(session);
    }

    @Override
    public WorkoutSession saveSession(SessionDto sessionDto) {
        Workout workout = findWorkoutById(sessionDto.getWorkoutId());
        List<ExerciseStats> exerciseStats = new ArrayList<>();
        List<Long> exerciseIds = sessionDto.getExerciseIds();
        for (Long exerciseId : exerciseIds) {
            ExerciseStats stats = findExerciseStatsById(exerciseId);
            exerciseStats.add(stats);
        }
        return sessionRepository.save(new WorkoutSession(
                sessionDto.getDay(),
                sessionDto.getSessionType(),
                workout,
                exerciseStats
        ));
    }

    @Override
    public List<WorkoutSession> saveAllSessions(List<WorkoutSession> sessions) {
        return sessionRepository.saveAll(sessions); }

    @Override
    public void deleteSessionById(Long id) {
        workoutRepository.deleteById(id);
    }

    @Override
    public void deleteAllSessions() {
        workoutRepository.deleteAll();
    }

    // -------------------- ExerciseStats --------------------
    @Override
    public List<ExerciseStats> findAllExerciseStats() {
        return statsRepository.findAll();
    }

    @Override
    public ExerciseStats findExerciseStatsById(Long id) {
        return statsRepository.findById(id).orElse(null);
    }

    @Override
    public ExerciseStats saveExerciseStats(ExerciseStats stats) {
        return statsRepository.save(stats);
    }
    @Override
    public ExerciseStats saveExerciseStats(StatsDto statsDto) {
        ExerciseDto exercise = exerciseClient.getExercise(statsDto.getExerciseId());
        WorkoutSession session = findSessionById(statsDto.getSessionId());
        return exerciseStatsRepository.save(new ExerciseStats(
                exercise.getId(),
                statsDto.getMinutes(),
                statsDto.getMinutes(),
                statsDto.getReps(),
                statsDto.getSets(),
                session
        ));
    }


    @Override
    public List<ExerciseStats> saveAllExerciseStats(List<ExerciseStats> statsList) {
        return statsRepository.saveAll(statsList);
    }

    @Override
    public void deleteExerciseStatsById(Long id) {
        statsRepository.deleteById(id);
    }

    @Override
    public void deleteAllExerciseStats() {
        statsRepository.deleteAll();
    }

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
