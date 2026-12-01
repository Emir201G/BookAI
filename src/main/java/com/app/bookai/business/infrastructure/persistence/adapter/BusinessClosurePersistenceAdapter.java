package com.app.bookai.business.infrastructure.persistence.adapter;

import com.app.bookai.business.domain.model.BusinessClosure;
import com.app.bookai.business.domain.port.out.BusinessClosureRepository;
import com.app.bookai.business.infrastructure.persistence.entity.BusinessClosureEntity;
import com.app.bookai.business.infrastructure.persistence.mapper.BusinessClosurePersistenceMapper;
import com.app.bookai.business.infrastructure.persistence.repository.JpaBusinessClosureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
@RequiredArgsConstructor
public class BusinessClosurePersistenceAdapter implements BusinessClosureRepository {

    private final JpaBusinessClosureRepository jpaBusinessClosureRepository;
    private final BusinessClosurePersistenceMapper businessClosurePersistenceMapper;

    @Override
    public BusinessClosure save(BusinessClosure businessClosure) {

        BusinessClosureEntity entity = businessClosurePersistenceMapper
                .toBusinessClosureEntity(businessClosure);

        BusinessClosureEntity savedEntity =
                jpaBusinessClosureRepository.save(entity);


        return businessClosurePersistenceMapper
                .toDomainBusinessClosure(savedEntity);
    }

    @Override
    public boolean existsByDate(LocalDate date) {
        return jpaBusinessClosureRepository.existsByDate(date);
    }
}
