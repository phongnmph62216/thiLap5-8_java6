package com.example.kiemtra_java6.sevicer;

import com.example.kiemtra_java6.dto.NhanVienRequest;
import com.example.kiemtra_java6.dto.NhanvienRespose;

import java.util.List;

public interface NhanVienService {


    List<NhanvienRespose> findAll();

    NhanvienRespose findById(Long id);


    NhanvienRespose save(NhanVienRequest nhanVienRequest);

    NhanvienRespose update(NhanVienRequest nhanVienRequest, Long id);

    void deleteById(Long id);



}
