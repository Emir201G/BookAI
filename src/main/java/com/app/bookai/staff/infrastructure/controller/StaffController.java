package com.app.bookai.staff.infrastructure.controller;

import com.app.bookai.staff.application.dto.CreateStaffRequestDTO;
import com.app.bookai.staff.application.mapper.StaffMapper;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.domain.port.in.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(("api/v1/staff"))
public class StaffController {

    private final GetAllStaffUseCase getAllStaffUseCase;
    private final CreateStaffUseCase createStaffUseCase;
    private final AddDayOffUseCase addDayOffUseCase;
    private final AddWorkingHourOverrideUseCase addWorkingHourOverrideUseCase;
    private final AddWorkingHourUseCase addWorkingHourUseCase;
    private final DeleteStaffUseCase deleteStaffUseCase;
    private final StaffMapper staffMapper;


    @PostMapping("/create")
    public ResponseEntity<Staff> createStaff(
            @RequestBody CreateStaffRequestDTO createStaffRequestDTO
    ) {
        Staff staff = staffMapper.toDomain(createStaffRequestDTO);
        return ResponseEntity.ok(createStaffUseCase.createStaff(staff));
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Staff>> getAllBarbers() {
        return ResponseEntity.ok(getAllStaffUseCase.getAllBarbers());

    }

    @PostMapping("/add-wh/{name}")
    public ResponseEntity<Staff> addWorkingHour(
            @PathVariable String name,
            @RequestBody WorkingHour workingHour) {
        return ResponseEntity.ok(
                addWorkingHourUseCase.addWorkingHour(
                        name,
                        workingHour
                )
        );
    }

    @PostMapping("/add-dayoff/{name}")
    public ResponseEntity<Staff> addDayOff(
            @PathVariable String name,
            @RequestBody DayOff dayOff) {
        return ResponseEntity.ok(
                addDayOffUseCase.addDayOff(
                        name,
                        dayOff
                )
        );
    }

    @PostMapping("/add-who/{name}")
    public ResponseEntity<Staff> addWorkingHourOverride(
            @PathVariable String name,
            @RequestBody WorkingHourOverride workingHourOverride) {
        return ResponseEntity.ok(
                addWorkingHourOverrideUseCase.addWorkingHourOverride(
                        name,
                        workingHourOverride
                )
        );
    }


    @DeleteMapping("/delete/{phoneNumber}")
    public ResponseEntity<?> deleteStaff(
            @PathVariable String phoneNumber
    ) {
        deleteStaffUseCase.delete(phoneNumber);
        return ResponseEntity.ok("eliminado");
    }


}
