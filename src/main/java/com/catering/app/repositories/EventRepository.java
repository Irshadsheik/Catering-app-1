package com.catering.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.catering.app.entity.Event;


public interface EventRepository extends JpaRepository<Event, Long> {

}
