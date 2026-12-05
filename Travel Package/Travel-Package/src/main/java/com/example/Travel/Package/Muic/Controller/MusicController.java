
package com.example.Muic.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.example.Muic.Model.MusicEntity;
import com.example.Muic.service.MusicService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@CrossOrigin(origins = "*")
public class MusicController {
    private final MusicService service;
    MusicController(MusicService service){
        this.service=service;
    }
    @PostMapping ("/api/add")
    public String addMusic(@RequestBody MusicEntity music){
        try{
         service.addMusic(music);
         return "Music Added";
        }catch(Exception e){
            return "Error";
        }
    }
    @GetMapping("/api/musiccourses")
    public List<MusicEntity> getMethodName() {
        return service.getAll();
    }
    @GetMapping("/api/musiccourses/{id}")
    public MusicEntity getMethodName(@PathVariable int id) {
        return service.getById(id);
    }
    @PutMapping("/api/update/{id}")
    public String putMethodName(@PathVariable int id, @RequestBody MusicEntity entity) {
       try{
        service.putByID(id,entity);
        return "Updated Music";
       }catch(Exception e){
        return "Error";
       }
    }
    @DeleteMapping ("/api/delete/{id}")
    public String deletMethodName(@PathVariable int id ) {
       try{
        service.deleteByID(id);
        return " Music deleted";
       }catch(Exception e){
        return "Error";
       }
    }
    
    
}
