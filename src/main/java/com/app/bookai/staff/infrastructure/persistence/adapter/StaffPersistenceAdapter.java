package com.app.bookai.staff.infrastructure.persistence.adapter;

import com.app.bookai.staff.domain.exception.NotFoundByNameException;
import com.app.bookai.staff.domain.model.DayOff;
import com.app.bookai.staff.domain.model.Staff;
import com.app.bookai.staff.domain.model.WorkingHourOverride;
import com.app.bookai.staff.infrastructure.persistence.entity.DayOffEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourOverrideEntity;
import com.app.bookai.shared.exception.NotFoundByPhoneNumber;
import com.app.bookai.staff.domain.model.WorkingHour;
import com.app.bookai.staff.domain.port.out.StaffRepository;
import com.app.bookai.staff.infrastructure.persistence.entity.StaffEntity;
import com.app.bookai.staff.infrastructure.persistence.entity.WorkingHourEntity;
import com.app.bookai.staff.infrastructure.persistence.mapper.StaffPersistenceMapper;
import com.app.bookai.staff.infrastructure.persistence.repository.JpaStaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StaffPersistenceAdapter implements StaffRepository {
    private final JpaStaffRepository jpaStaffRepository;
    private final StaffPersistenceMapper staffPersistenceMapper;

    @Override
    @Transactional
    public Staff save(Staff staff) {

        StaffEntity entity = staffPersistenceMapper.toBarberEntity(staff);
        if (entity.getDayOffs() != null) {
            entity.getDayOffs().forEach(dayOff -> dayOff.setBarber(entity));
        }
        if (entity.getWorkingHours() != null) {
            entity.getWorkingHours().forEach(workingHour -> workingHour.setBarber(entity));
        }
        if (entity.getWorkingHourOverrides() != null) {
            entity.getWorkingHourOverrides().forEach(workingHourOverride -> workingHourOverride.setBarber(entity));
        }
        StaffEntity saved = jpaStaffRepository.save(entity);

        return staffPersistenceMapper.toDomain(saved);
    }

    @Override
    public void remove(Staff staff) {
        StaffEntity staffEntity = staffPersistenceMapper.toBarberEntity(staff);
        jpaStaffRepository.delete(staffEntity);
    }


    @Override
    public List<Staff> getAll() {
        List<StaffEntity> entities = jpaStaffRepository.findAll();
        return staffPersistenceMapper.toDomain(entities);
    }


    @Transactional
    @Override
    public Staff update(Staff staff) {
        StaffEntity staffEntity = jpaStaffRepository.findByPhoneNumber(staff.getPhoneNumber()).orElseThrow(() -> new NotFoundByPhoneNumber(staff.getPhoneNumber()));
        staffEntity.setName(staff.getName());
        staffEntity.setPhoneNumber(staff.getPhoneNumber());
        jpaStaffRepository.save(staffEntity);
        return staffPersistenceMapper.toDomain(staffEntity);
    }

    @Transactional
    @Override
    public void updateWorkingHours(String phoneNumber, List<WorkingHour> workingHours) {

        StaffEntity entity = jpaStaffRepository.findByPhoneNumber(phoneNumber).orElseThrow(() -> new NotFoundByPhoneNumber(phoneNumber));

        entity.getWorkingHours().clear();

        if (workingHours != null && !workingHours.isEmpty()) {

            List<WorkingHourEntity> workingHourEntities = staffPersistenceMapper.toWorkingHourEntity(workingHours);

            workingHourEntities.forEach(workingHourEntity -> {

                workingHourEntity.setId(null);
                workingHourEntity.setBarber(entity);

                entity.getWorkingHours().add(workingHourEntity);
            });
        }
        jpaStaffRepository.save(entity);
    }

    @Override
    public Optional<Staff> findByPhoneNumber(String phoneNumber) {
        return jpaStaffRepository
                .findByPhoneNumber(phoneNumber)
                .map(staffPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByPhoneNumber(String phoneNumber) {
        return jpaStaffRepository
                .existsByPhoneNumber(phoneNumber);
    }

    @Override
    public Optional<Staff> findByName(String name) {

        return jpaStaffRepository
                .findByName(name)
                .map(staffPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaStaffRepository.existsByName(name);
    }

    @Transactional
    @Override
    public Staff addWorkingHour(String name, WorkingHour workingHour) {

        StaffEntity staffEntity = jpaStaffRepository
                .findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        WorkingHourEntity workingHourEntity =
                staffPersistenceMapper.toWorkingHourEntity(workingHour);

        workingHourEntity.setId(null);
        workingHourEntity.setBarber(staffEntity);

        staffEntity.getWorkingHours().add(workingHourEntity);

        return staffPersistenceMapper.toDomain(staffEntity);
    }

    @Transactional
    @Override
    public Staff addDayOff(String name, DayOff dayOff) {

        StaffEntity staffEntity = jpaStaffRepository
                .findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        DayOffEntity dayOffEntity =
                staffPersistenceMapper.toDayOffEntity(dayOff);
        dayOffEntity.setId(null);
        dayOffEntity.setBarber(staffEntity);

        staffEntity.getDayOffs().add(dayOffEntity);

        return staffPersistenceMapper.toDomain(staffEntity);
    }

    @Transactional
    @Override
    public Staff addWorkingHourOverride(String name, WorkingHourOverride workingHourOverride) {

        StaffEntity staffEntity = jpaStaffRepository
                .findByName(name)
                .orElseThrow(() -> new NotFoundByNameException(name));

        WorkingHourOverrideEntity workingHourOverrideEntity =
                staffPersistenceMapper.toWorkingHourOverrideEntity(workingHourOverride);

        workingHourOverrideEntity.setId(null);
        workingHourOverrideEntity.setBarber(staffEntity);

        staffEntity.getWorkingHourOverrides().add(workingHourOverrideEntity);
        return staffPersistenceMapper.toDomain(staffEntity);
    }

    @Override
    public List<WorkingHour> getWorkingHours(String name) {

        StaffEntity entity = jpaStaffRepository.
                findByName(name)
                .orElseThrow(
                        () -> new NotFoundByNameException(name));

        List<WorkingHourEntity> workingHourEntities = jpaStaffRepository
                .findWorkingHoursByBarberName(entity.getName());

        return staffPersistenceMapper.
                toWorkingHour(workingHourEntities);
    }

    @Override
    public List<DayOff> getDayOffs(String name) {

        StaffEntity entity = jpaStaffRepository
                .findByName(name)
                .orElseThrow(
                        () -> new NotFoundByNameException(name)
                );
        List<DayOffEntity> dayOffEntities = jpaStaffRepository
                .findDayOffsByBarberName(entity.getName());

        return staffPersistenceMapper
                .toDayOff(dayOffEntities);
    }

    @Override
    public List<WorkingHourOverride> getWorkingHourOverride(String name) {

        StaffEntity entity = jpaStaffRepository
                .findByName(name)
                .orElseThrow(
                        () -> new NotFoundByNameException(name)
                );

        List<WorkingHourOverrideEntity> overrides = jpaStaffRepository
                .findWorkingHourOverridesByBarberName(name);

        return staffPersistenceMapper
                .toWorkingHourOverride(overrides);
    }

}
