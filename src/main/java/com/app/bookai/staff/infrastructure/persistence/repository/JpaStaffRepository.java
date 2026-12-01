package com.app.bookai.staff.infrastructure.persistence.repository;

import com.app.bookai.staff.infrastructure.persistence.entity.StaffEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.DayOffEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourOverrideEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JpaStaffRepository extends JpaRepository<StaffEntity, Long> {
    Optional<StaffEntity> findByPhoneNumber(String barberNumber);
    boolean existsByPhoneNumber(String barberNumber);
    Optional<StaffEntity> findByName(String name);
    boolean existsByName(String name);
    @Query("""
    SELECT wh
    FROM StaffEntity b
    JOIN b.workingHours wh
    WHERE b.name = :name
""")
    List<WorkingHourEntity> findWorkingHoursByBarberName(@Param("name") String name);

    @Query("""
    SELECT d
    FROM StaffEntity b
    JOIN b.dayOffs d
    WHERE b.name = :name
""")
    List<DayOffEntity> findDayOffsByBarberName(@Param("name") String name);

    @Query("""
    SELECT w
    FROM StaffEntity b
    JOIN b.workingHourOverrides w
    WHERE b.name = :name
""")
    List<WorkingHourOverrideEntity> findWorkingHourOverridesByBarberName(
            @Param("name") String name
    );
}
