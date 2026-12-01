package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;

public interface CreateStaffUseCase {
    Staff createStaff(Staff staff);
}
