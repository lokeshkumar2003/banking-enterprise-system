package com.bank.mapper;

import com.bank.model.dto.request.CreateEmployeeRequest;
import com.bank.model.dto.request.UpdateEmployeeRequest;
import com.bank.model.dto.response.EmployeeResponse;
import com.bank.model.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EmployeeMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employeeCode", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "empStatus", ignore = true)
    @Mapping(target = "version", ignore = true)
    Employee toEntity(CreateEmployeeRequest request);

    @Mapping(target = "fullName", expression = "java(employee.getFirstName() + \" \" + employee.getLastName())")
    @Mapping(target = "branchId",   expression = "java(employee.getBranch() != null ? employee.getBranch().getId()   : null)")
    @Mapping(target = "branchName", expression = "java(employee.getBranch() != null ? employee.getBranch().getName() : null)")
    EmployeeResponse toResponse(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employeeCode", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "hireDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateEntity(UpdateEmployeeRequest request, @MappingTarget Employee employee);
}
