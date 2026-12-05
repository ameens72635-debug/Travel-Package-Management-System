package com.example.Muic.Repositroy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Muic.Model.MusicEntity;

public interface MusicRepository extends JpaRepository<MusicEntity, Long> {

    
}