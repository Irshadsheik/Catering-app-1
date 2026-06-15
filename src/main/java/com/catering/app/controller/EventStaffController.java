package com.catering.app.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.catering.app.entity.Event;
import com.catering.app.entity.EventStaff;
import com.catering.app.entity.Staff;
import com.catering.app.repositories.EventRepository;
import com.catering.app.repositories.EventStaffRepository;
import com.catering.app.repositories.StaffRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/assign")
@RequiredArgsConstructor
public class EventStaffController {

    private final EventStaffRepository esRepo;
    private final EventRepository eventRepo;
    private final StaffRepository staffRepo;

    @PostMapping("/rec")
    public EventStaff assignStaff(@RequestParam Long eventId,
                                 @RequestParam Long staffId,
                                 @RequestParam String role) {
    	System.out.println("Inside Controller");

        Event event = eventRepo.findById(eventId).orElseThrow();
        Staff staff = staffRepo.findById(staffId).orElseThrow();

        EventStaff es = new EventStaff();
        es.setEvent(event);
        es.setStaff(staff);
        es.setAssignedRole(role);

        return esRepo.save(es);
    }
}
