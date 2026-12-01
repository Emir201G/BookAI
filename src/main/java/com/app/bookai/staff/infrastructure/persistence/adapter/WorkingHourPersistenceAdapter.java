package com.app.bookai.staff.infrastructure.persistence.adapter;

import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.port.out.WorkingHourRepository;
import com.app.bookai.staff.infrastructure.persistence.mapper.WorkingHourPersistenceMapper;
import com.app.bookai.staff.infrastructure.persistence.repository.JpaWorkingHour;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class WorkingHourPersistenceAdapter implements WorkingHourRepository {

    private final JpaWorkingHour jpaWorkingHour;
    private final WorkingHourPersistenceMapper workingHourPersistenceMapper;

    @Override
    public List<WorkingHour> findByBarberIdAndDayOfWeek(Long barberId, DayOfWeek dayOfWeek) {
        return jpaWorkingHour
                .findByBarber_IdAndDayOfWeek(barberId, dayOfWeek)
                .stream()
                .map(workingHourPersistenceMapper::toDomain)
                .toList();
    }
}
