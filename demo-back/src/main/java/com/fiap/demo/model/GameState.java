package com.fiap.demo.model;

import lombok.Data;

@Data
public class GameState {
    public String phase = "STANDBY";
    
    public int greenScore = 0;
    public int redScore = 0;
    public int greenCycleScore = 0;
    public int redCycleScore = 0;
    
    public int globalGreenWins = 0;
    public int globalRedWins = 0;
    
    public String currentQuestionText = "";
    public String currentOptionA = "";
    public String currentOptionB = "";
    
    // Novas variáveis para armazenar a escolha e o tempo de cada equipe
    public String greenChoice = null;
    public String redChoice = null;
    public long greenTime = 0;
    public long redTime = 0;
    
    public String winner = "";
}