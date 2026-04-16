package com.example.kiemtra_java6.dto;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class NhanvienRespose {

    private Long id;


    private String name;

    private String email;

    private Double sallary;

    private String department;


    private String phongbanName;
}
