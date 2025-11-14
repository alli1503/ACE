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
import org.hibernate.jdbc.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WorkoutServiceImpl implements WorkoutService {

    private final ExerciseClient exerciseClient;
    private WorkoutRepository workoutRepository;
    private WorkoutSessionRepository sessionRepository;
    private ExerciseStatsRepository exerciseStatsRepository;

    @Autowired
    public WorkoutServiceImpl(ExerciseClient exerciseClient, WorkoutRepository workoutRepository,
                              WorkoutSessionRepository workoutSessionRepository, ExerciseStatsRepository exerciseStatsRepository) {
        this.exerciseClient = exerciseClient;
        this.workoutRepository = workoutRepository;
        this.sessionRepository = workoutSessionRepository;
        this.exerciseStatsRepository = exerciseStatsRepository;
    }


    // -------------------- Workout --------------------
    @Override
    public List<WorkoutDto> findAllWorkouts() {
        List<Workout> workoutList = workoutRepository.findAll();
        List<WorkoutDto> workoutDtoList = new ArrayList<>();



        for (Workout workout: workoutList) {

            //for each session in workout,
            List<SessionDto> sessionDtoList = new ArrayList<>();

            for (WorkoutSession workoutsession: workout.getSessions()) {
              sessionDtoList.add(findSessionDtoById(workoutsession.getId()));
            }

            WorkoutDto workoutDto = new WorkoutDto(workout.getId(), workout.getName(), workout.getGoal(), sessionDtoList);
            workoutDtoList.add(workoutDto);
        }
        return workoutDtoList;
    }

    @Override
    public WorkoutDto findWorkoutDtoById(Long id) {
        Workout workout = workoutRepository.findById(id).orElse(null);
        WorkoutDto workoutDto = new WorkoutDto();

        if(workout == null){
            workoutDto.setName("");
            workoutDto.setGoal("");
            workoutDto.setSessions(null);
        }else {
            workoutDto.setName(workout.getName());
            workoutDto.setGoal(workout.getGoal());

            //take sessions, convert to dtos
            List<WorkoutSession> sessionList = workout.getSessions();
            List<SessionDto> sessionDtoList = new ArrayList<>();


            for (WorkoutSession session: sessionList) {

                /*
                                //take exerciseStats and convert to Dto
                List<ExerciseStats> exerciseStatsList = session.getExercises();
                List<StatsDto> statsDtoList = new ArrayList<>(); //ok

                for (ExerciseStats exerciseStats: exerciseStatsList) {
                    StatsDto statsDto = new StatsDto(exerciseStats.getId(),exerciseStats.getWorkoutSession().getId() ,exerciseStats.getMinutes(),
                            exerciseStats.getKg(), exerciseStats.getSets(), exerciseStats.getReps());
                    statsDtoList.add(statsDto);
                }

                SessionDto sessionDto = new SessionDto(
                        session.getDay(), session.getSessionType(),
                        session.getWorkout().getId(), statsDtoList
                );
                * */
            sessionDtoList.add(findSessionDtoById(session.getId()));
            }
            workoutDto.setSessions(sessionDtoList);

        }
        return workoutDto;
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
    public WorkoutDto saveWorkoutDto(WorkoutDto workoutDto) {
        //convert sessionDto to session
        List<WorkoutSession> sessions = new ArrayList<>();
        List<SessionDto> sessionDtos = workoutDto.getSessions();

        for (SessionDto sessionDto : sessionDtos) {


            WorkoutSession workoutSession = saveSessionDto(sessionDto);

            sessions.add(workoutSession);
        }
        workoutRepository.save(new Workout(
                workoutDto.getName(),
                workoutDto.getGoal(),
                sessions

        ));
        return workoutDto;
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
        List<WorkoutSession> sessions = sessionRepository.findAll();
        for (WorkoutSession session: sessions) {
            new SessionDto(session.getDay(), session.getSessionType(), session.getWorkout().getId(), findAllStatsById(session.getId()));
        }
        return sessionRepository.findAll();
    }

    @Override
    public WorkoutSession findSessionById(Long id) {
        return sessionRepository.findById(id).orElse(null);
    }

    //handle if null
    @Override
    public SessionDto findSessionDtoById(Long id) {
        WorkoutSession workoutSession = sessionRepository.findById(id).orElse(null);
        SessionDto sessionDto = new SessionDto();
        if(workoutSession != null) {
            sessionDto.setDay(workoutSession.getDay());
            sessionDto.setSessionType(workoutSession.getSessionType());
            sessionDto.setWorkoutId(workoutSession.getWorkout().getId());
            sessionDto.setExercisestats(findAllStatsById(workoutSession.getId()));
        }
        return sessionDto;
    }

    @Override
    public WorkoutSession saveSession(WorkoutSession session) {
        return sessionRepository.save(session);
    }

    @Override
    public WorkoutSession saveSessionDto(SessionDto sessionDto){
        Workout workout = findWorkoutById(sessionDto.getWorkoutId());

        List<StatsDto> statsDtoList = sessionDto.getExercisestats();
        List<ExerciseStats> exerciseStatsList = new ArrayList<>();
        for (StatsDto statsDto: statsDtoList) {
            ExerciseStats exerciseStats = new ExerciseStats(statsDto.getExerciseId(), statsDto.getMinutes(),
                    statsDto.getKg(), statsDto.getSets(), statsDto.getReps());
            exerciseStatsList.add(exerciseStats);
        }

        WorkoutSession workoutSession = sessionRepository.save(new WorkoutSession(
                sessionDto.getDay(),
                sessionDto.getSessionType(),
                workout,
                exerciseStatsList
        ));

        return workoutSession;
    }
/*
    @Override
    public WorkoutSession saveSession(SessionDto sessionDto) {
        Workout workout = findWorkoutById(sessionDto.getWorkoutId());
        List<ExerciseStats> exerciseStats = new ArrayList<>();
        //Get exercise stats, and use that for finding id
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
*/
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
    public List<StatsDto> findAllStatsById(Long id) {
        List<ExerciseStats> exerciseStatsList = exerciseStatsRepository.findByWorkoutSession_Id(id);
        List<StatsDto> exerciseDtoList = new ArrayList<>();
        for (ExerciseStats exerciseStat: exerciseStatsList) {
            exerciseDtoList.add(new StatsDto(exerciseStat.getMinutes(), exerciseStat.getKg(), exerciseStat.getSets(), exerciseStat.getReps()));
        }
        return exerciseDtoList;
    }

    @Override
    public List<ExerciseStats> findAllExerciseStats() {
        return exerciseStatsRepository.findAll();
    }

    @Override
    public List<StatsDto> findAllExerciseStatDtos() {
        List<ExerciseStats> exerciseStatsList = exerciseStatsRepository.findAll();
        List<StatsDto> exerciseDtoList = new ArrayList<>();
        for (ExerciseStats exercisestat: exerciseStatsList) {
            StatsDto statsDto = new StatsDto(exercisestat.getMinutes(), exercisestat.getKg(), exercisestat.getSets(), exercisestat.getReps());
            exerciseDtoList.add(statsDto);
        }
        return exerciseDtoList;
    }

    @Override
    public ExerciseStats findExerciseStatsById(Long id) {
        return exerciseStatsRepository.findById(id).orElse(null);
    }

    @Override
    public StatsDto findExerciseStatsDtoById(Long id){
        ExerciseStats exerciseStats = exerciseStatsRepository.findById(id).orElse(null);
        StatsDto statsDto = new StatsDto();
        if(exerciseStats != null) {
            statsDto.setMinutes(exerciseStats.getMinutes());
            statsDto.setKg(exerciseStats.getKg());
            statsDto.setSets(exerciseStats.getSets());
            statsDto.setReps(exerciseStats.getReps());
        }
        return statsDto;
    }

    @Override
    public ExerciseStats saveExerciseStats(ExerciseStats stats) {
        return exerciseStatsRepository.save(stats);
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
        return exerciseStatsRepository.saveAll(statsList);
    }

    @Override
    public void deleteExerciseStatsById(Long id) {
        exerciseStatsRepository.deleteById(id);
    }


    @Override
    public void deleteAllExerciseStats() {
        exerciseStatsRepository.deleteAll();
    }

    //Find all exercisestats from session with ID x
}
