package com.app.bookai.ai.infrastructure.tool.mapper;

import com.app.bookai.ai.infrastructure.tool.dto.business.BusinessClosureToolRequest;
import com.app.bookai.ai.infrastructure.tool.dto.business.BusinessClosureToolResponse;
import com.app.bookai.business.domain.model.BusinessClosure;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BusinessClosureToolMapper {

    BusinessClosure toBusinessClosure(BusinessClosureToolRequest request);

    BusinessClosureToolResponse toBusinessClosureToolResponse(BusinessClosure businessClosure);


}
