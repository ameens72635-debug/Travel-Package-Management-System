 package com.example.Muic.MusicDAO;
import java.util.*;
import org.springframework.stereotype.Component;

import com.example.Muic.Model.MusicEntity;
import com.example.Muic.Repositroy.MusicRepository;


@Component 
public class MusicDao {
    private final MusicRepository repository;
    MusicDao(MusicRepository repository){
        this.repository=repository;
    }
    public MusicEntity addMusic( MusicEntity music){ 
         return  repository.save(music);    
    }
    public List<MusicEntity> getAll() {
        return repository.findAll();
    }
    public MusicEntity getById( long id) {
        return repository.findById(id).get();
    }
    public  MusicEntity putByID( long id, MusicEntity entity) {
       MusicEntity oldData=repository.findById(id).orElseThrow();
       oldData.setCourseName(entity.getCourseName());
       oldData.setInstrumentName(entity.getInstrumentName());
       oldData.setInstructorName(entity.getInstructorName());
       oldData.setSkillLevel(entity.getSkillLevel());
       oldData.setDurationMonths(entity.getDurationMonths());
       oldData.setCourseFee(entity.getCourseFee());
       oldData.setCourseMode(entity.getCourseMode());
       return oldData;
    }
    public void deleteByID( long id ) {
       repository.deleteById(id);
    }
}