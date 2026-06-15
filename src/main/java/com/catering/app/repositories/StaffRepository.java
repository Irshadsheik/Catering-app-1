package com.catering.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.catering.app.entity.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {

}
