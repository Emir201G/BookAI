package com.app.bookai.business.domain.port.out;

import com.app.bookai.business.domain.model.BusinessClosure;

import java.time.LocalDate;

public interface BusinessClosureRepository {

    BusinessClosure save(BusinessClosure businessClosure);
    boolean existsByDate(LocalDate date);
}
