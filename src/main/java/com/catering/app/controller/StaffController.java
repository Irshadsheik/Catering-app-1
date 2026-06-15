package com.catering.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.catering.app.entity.Staff;
import com.catering.app.repositories.StaffRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffRepository staffRepo;

    @PostMapping
    public Staff addStaff(@RequestBody Staff staff) {
        return staffRepo.save(staff);
    }

    @GetMapping
    public List<Staff> getAllStaff() {
        return staffRepo.findAll();
    }
}
