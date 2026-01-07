package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.CricketPlayerDao;
import com.codegnan.dao.CricketPlayerDaoImpl;
import com.codegnan.dto.CricketPlayer;

public class CricketPlayerServiceImpl implements CricketPlayerService {

    CricketPlayerDao dao = new CricketPlayerDaoImpl();

    public String addPlayer(CricketPlayer p) { return dao.save(p); }
    public CricketPlayer getPlayerById(int id) { return dao.findById(id); }
    public List<CricketPlayer> getAllPlayers() { return dao.findAll(); }
    public String updatePlayer(CricketPlayer p) { return dao.update(p); }
    public String deletePlayer(int id) { return dao.deleteById(id); }
}
