
package com.example.Muic.service;

import org.springframework.stereotype.Service;

import java.util.*;
import com.example.Muic.Model.MusicEntity;
import com.example.Muic.MusicDAO.MusicDao;

@Service 
public class MusicService {
   private final MusicDao dao;
    MusicService(MusicDao dao){
        this.dao=dao;
    } 
    public MusicEntity addMusic( MusicEntity music){ 
         return  dao.addMusic(music);    
    }
    public List<MusicEntity> getAll() {
        return dao.getAll();
    }
    public MusicEntity getById( long id) {
        return dao.getById(id);
    }
    public  MusicEntity putByID( long id, MusicEntity entity) {
       return dao.putByID(id,entity);
    }
    public void deleteByID( long id ) {
        dao.deleteByID(id);
    }
    
    
}


