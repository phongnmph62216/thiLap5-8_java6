package com.example.kiemtra_java6.dto;


import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class NhanVienRequest {


    @JsonAlias("phongbanName")
    private Long maPhongban;


    @NotBlank(message = "Name khong dc trong")
    private String name;

    @NotBlank(message = "Email khong dc trong")
    private String email;

    @NotNull(message = "Sallary khong dc trong")
    private Double sallary;


    @NotBlank(message = "Department khong dc trong")
    private String department;

}
