package com.app.bookai.business.infrastructure.persistence.mapper;

import com.app.bookai.business.domain.model.BusinessClosure;
import com.app.bookai.business.infrastructure.persistence.entity.BusinessClosureEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BusinessClosurePersistenceMapper {

    BusinessClosure toDomainBusinessClosure(BusinessClosureEntity businessClosureEntity);

    BusinessClosureEntity toBusinessClosureEntity(BusinessClosure businessClosure);
}
