package com.codegnan.service;

import java.util.List;
import com.codegnan.dto.CricketPlayer;

public interface CricketPlayerService {

    String addPlayer(CricketPlayer player);
    CricketPlayer getPlayerById(int id);
    List<CricketPlayer> getAllPlayers();
    String updatePlayer(CricketPlayer player);
    String deletePlayer(int id);
}
