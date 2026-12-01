package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;

import java.util.List;

public interface GetAllStaffUseCase {
    List<Staff> getAllBarbers();
}
