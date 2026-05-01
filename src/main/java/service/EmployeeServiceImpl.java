package service;

import dto.EmployeeDTO;
import entity.Department;
import entity.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import repository.DepartmentRepository;
import repository.EmployeeRepository;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    private final String UPLOAD_DIR = "uploads/";

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public void save(EmployeeDTO dto, MultipartFile file) throws IOException {

        // tìm department
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        // tạo employee
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setStatus(dto.getStatus());
        employee.setDepartment(department);

        // xử lý file
        if (!file.isEmpty()) {
            String fileName = FileUploadUtil.saveFile(file, UPLOAD_DIR);
            employee.setAvatar(fileName);
        }

        employeeRepository.save(employee);
    }
}
