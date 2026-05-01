package service;

import dto.EmployeeDTO;
import entity.Employee;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    void save(EmployeeDTO dto, MultipartFile file) throws IOException;
}