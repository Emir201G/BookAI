package com.app.bookai.staff.domain.port.out;

import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.model.WorkingHourOverride;

import java.util.List;
import java.util.Optional;

public interface StaffRepository {
    Staff save(Staff staff);
    void remove(Staff staff);
    List<Staff> getAll();
    Staff update(Staff staff);
    void updateWorkingHours(String phoneNumber, List<WorkingHour> workingHours);
    Optional<Staff> findByPhoneNumber(String phoneNumber);
    boolean existsByPhoneNumber(String phoneNumber);
    Optional<Staff> findByName(String name);
    boolean existsByName(String name);
    Staff addWorkingHour(String name, WorkingHour workingHour);
    Staff addDayOff(String name, DayOff dayOff);
    Staff addWorkingHourOverride(String name, WorkingHourOverride workingHourOverride);
    List<WorkingHour> getWorkingHours(String name);
    List<DayOff> getDayOffs(String name);
    List<WorkingHourOverride> getWorkingHourOverride(String name);

}
