package com.app.bookai.staff.domain.port.in;

import com.app.bookai.staff.domain.model.Staff;

public interface UpdatePhoneNumberUseCase {
    Staff updatePhoneNumber(String name, String newPhone);
}
