package com.codegnan.dao;

import java.util.List;
import com.codegnan.dto.CricketPlayer;

public interface CricketPlayerDao {

    String save(CricketPlayer player);
    CricketPlayer findById(int id);
    List<CricketPlayer> findAll();
    String update(CricketPlayer player);
    String deleteById(int id);
}
