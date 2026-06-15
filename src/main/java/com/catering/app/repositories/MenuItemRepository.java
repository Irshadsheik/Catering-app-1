package com.catering.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.catering.app.entity.MenuItem;

public interface MenuItemRepository  extends JpaRepository<MenuItem, Long>{

}
