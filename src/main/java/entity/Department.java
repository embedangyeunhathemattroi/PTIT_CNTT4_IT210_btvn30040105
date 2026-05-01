package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity // đánh dấu đây là 1 bảng trong database
@Table(name = "departments") // tên bảng trong DB
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;

    // 1 Department có nhiều Employee, liên kết với field "department" bên Employee,chưa dùng thì chưa load (tối ưu performance)
    @OneToMany(
            mappedBy = "department",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL
    )
    private List<Employee> employees;


    public class Employee {
    }
}