package com.example.dptb.Repository;

import com.example.dptb.Entity.EventsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventsRepository extends JpaRepository<EventsEntity, Long> {
    
}