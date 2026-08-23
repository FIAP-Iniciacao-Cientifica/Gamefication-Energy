package com.fiap.demo.service;

import org.springframework.stereotype.Service;

import com.fiap.demo.model.GameState;
import com.fiap.demo.model.Questoes;
import com.fiap.demo.repository.QuestoesRepository;

@Service
public class GameService {

    private final QuestoesRepository QuestoesRepository;
    private GameState state = new GameState();
    private Questoes currentQuestoesEntity; 

    private int totalGreenWins = 0;
    private int totalRedWins = 0;

    public GameService(QuestoesRepository QuestoesRepository) {
        this.QuestoesRepository = QuestoesRepository;
        syncGlobalScores();
    }

    private void syncGlobalScores() {
        state.globalGreenWins = this.totalGreenWins;
        state.globalRedWins = this.totalRedWins;
    }

    public GameState getState() { return state; }

    public synchronized GameState start() {
        if (state.phase.equals("STANDBY") || state.phase.equals("FINISHED")) {
            state = new GameState(); 
            syncGlobalScores();
            state.phase = "GENERATING";
        }
        return state;
    }

    public synchronized GameState reset() {
        state = new GameState();
        syncGlobalScores();
        return state;
    }

    public synchronized GameState registerClick(String team) {
        if (state.phase.equals("GENERATING")) {
            if (team.equals("green") && state.greenCycleScore < 10) state.greenCycleScore++;
            if (team.equals("red") && state.redCycleScore < 10) state.redCycleScore++;

            if (state.greenCycleScore == 10 && state.redCycleScore == 10) {
                state.phase = "EVENT";
                loadNewQuestoes();
            }
        }
        return state;
    }

    public synchronized GameState answerQuestoes(String team, String choice) {
        if (!state.phase.equals("EVENT") || currentQuestoesEntity == null) return state;

        long currentTime = System.currentTimeMillis();

        // Registra a resposta se a equipe ainda não respondeu
        if (team.equals("green") && state.greenChoice == null) {
            state.greenChoice = choice;
            state.greenTime = currentTime;
        } else if (team.equals("red") && state.redChoice == null) {
            state.redChoice = choice;
            state.redTime = currentTime;
        }

        // Se ambas as equipes já responderam, resolvemos o embate
        if (state.greenChoice != null && state.redChoice != null) {
            evaluateEvent();
        }

        return state;
    }

    private void evaluateEvent() {
        boolean greenCorrect = state.greenChoice.equalsIgnoreCase(currentQuestoesEntity.correctOption);
        boolean redCorrect = state.redChoice.equalsIgnoreCase(currentQuestoesEntity.correctOption);

        if (greenCorrect && redCorrect) {
            // Ambos acertaram: ganha quem respondeu primeiro (menor timestamp)
            if (state.greenTime <= state.redTime) {
                state.greenScore += 20;
            } else {
                state.redScore += 20;
            }
        } else if (greenCorrect) {
            state.greenScore += 20;
        } else if (redCorrect) {
            state.redScore += 20;
        }
        // Se ambos erraram, a pontuação não muda.

        checkWinCondition();
    }

    private void loadNewQuestoes() {
        currentQuestoesEntity = QuestoesRepository.findRandomQuestion();
        state.currentQuestionText = currentQuestoesEntity.text;
        state.currentOptionA = currentQuestoesEntity.optiona;
        state.currentOptionB = currentQuestoesEntity.optionb;
    }

    private void checkWinCondition() {
        resetCycles();
        if (state.greenScore >= 100) {
            state.phase = "FINISHED";
            state.winner = "GREEN";
            totalGreenWins++;
        } else if (state.redScore >= 100) {
            state.phase = "FINISHED";
            state.winner = "RED";
            totalRedWins++;
        } else {
            state.phase = "GENERATING";
        }
        syncGlobalScores();
    }

    private void resetCycles() {
        state.greenCycleScore = 0;
        state.redCycleScore = 0;
        state.greenChoice = null;
        state.redChoice = null;
        state.greenTime = 0;
        state.redTime = 0;
        state.currentQuestionText = "";
        state.currentOptionA = "";
        state.currentOptionB = "";
        currentQuestoesEntity = null;
    }
}