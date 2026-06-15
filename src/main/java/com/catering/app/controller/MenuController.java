package com.catering.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.catering.app.entity.Event;
import com.catering.app.entity.MenuItem;
import com.catering.app.repositories.EventRepository;
import com.catering.app.repositories.MenuItemRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
public class MenuController {

    private  MenuItemRepository menuRepo;
    private final EventRepository  eventRepo;
    
    @GetMapping
   public String test() {
	   return "Hello Test";
   }

    @PostMapping("/{eventId}")
    public MenuItem addMenu(@PathVariable Long eventId, @RequestBody MenuItem item) {
        Event event = eventRepo.findById(eventId).orElseThrow();
        item.setEvent(event);
        return menuRepo.save(item);
    }
    
    @GetMapping("/allEvents")
    public List<Event> allEvents() {
        List<Event> events = eventRepo.findAll();
        return events;
    }
}
