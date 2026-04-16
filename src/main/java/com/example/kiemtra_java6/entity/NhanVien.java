package com.example.kiemtra_java6.entity;


import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "nhanvien")
public class NhanVien {
//    id, name, email, sallary (lương) và department.

    @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;

    private String email;

    private Double sallary;


    private String department;

    @ManyToOne
    private PhongBan  phongBan;
}
