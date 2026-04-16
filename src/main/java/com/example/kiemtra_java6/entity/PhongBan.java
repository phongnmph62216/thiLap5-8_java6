package com.example.kiemtra_java6.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "phongban")
public class PhongBan {

    @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

 @OneToMany(mappedBy = "phongBan", cascade = CascadeType.ALL, orphanRemoval = true)
     private List<NhanVien> products = new ArrayList<NhanVien>();


}
