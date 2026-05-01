package dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDTO {

    private String name;
    private Integer age;
    private String status;

    private Long departmentId;
}