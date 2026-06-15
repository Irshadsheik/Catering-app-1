package com.catering.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.catering.app.entity.EventStaff;


public interface EventStaffRepository extends JpaRepository<EventStaff, Long>  {

}
