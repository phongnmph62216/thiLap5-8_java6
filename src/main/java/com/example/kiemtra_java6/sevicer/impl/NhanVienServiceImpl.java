package com.example.kiemtra_java6.sevicer.impl;


import com.example.kiemtra_java6.dto.NhanVienRequest;
import com.example.kiemtra_java6.dto.NhanvienRespose;
import com.example.kiemtra_java6.entity.NhanVien;
import com.example.kiemtra_java6.entity.PhongBan;
import com.example.kiemtra_java6.exception.CustomResourceotFoundException;
import com.example.kiemtra_java6.repository.NhanVienRepository;
import com.example.kiemtra_java6.repository.PhongBanRepository;
import com.example.kiemtra_java6.sevicer.NhanVienService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class NhanVienServiceImpl implements NhanVienService {

private final NhanVienRepository nhanVienRepository;
private final PhongBanRepository phongBanRepository;
private final ModelMapper modelMapper;

    @Override
    public List<NhanvienRespose> findAll() {
        return nhanVienRepository
                        .findAll()
                        .stream()
                        .map(this::mapToRespone)
                        .toList();
    }

    @Override
    public NhanvienRespose findById(Long id) {
       return nhanVienRepository
                       .findById(id)
                       .map(this::mapToRespone)
                       .orElseThrow(() -> new CustomResourceotFoundException("NhanVien not found with id: " + id));
    }

    @Override
    public NhanvienRespose save(NhanVienRequest nhanVienRequest) {
        if (nhanVienRequest.getMaPhongban() == null) {
            throw new IllegalArgumentException("maPhongban is required");
        }

        NhanVien nhanVien = new NhanVien();
        nhanVien.setId(null);  // Đảm bảo là insert mới
        nhanVien.setName(nhanVienRequest.getName());
        nhanVien.setEmail(nhanVienRequest.getEmail());
        nhanVien.setSallary(nhanVienRequest.getSallary());
        nhanVien.setDepartment(nhanVienRequest.getDepartment());

        PhongBan phongBan = findPhongBanById(nhanVienRequest.getMaPhongban());

        nhanVien.setPhongBan(phongBan);
        nhanVien = nhanVienRepository.save(nhanVien);

        return mapToRespone(nhanVien);
    }

    @Override
    public NhanvienRespose update(NhanVienRequest nhanVienRequest, Long id) {
        return nhanVienRepository.findById(id)
                .map(existing -> {
                    if  (nhanVienRequest.getName() != null) existing.setName(nhanVienRequest.getName());
                    if (nhanVienRequest.getEmail() != null) existing.setEmail(nhanVienRequest.getEmail());
                    if  (nhanVienRequest.getDepartment() != null) existing.setDepartment(nhanVienRequest.getDepartment());
                    if(nhanVienRequest.getSallary() != null) existing.setSallary(nhanVienRequest.getSallary());


                    if (nhanVienRequest.getMaPhongban() != null) {
                        PhongBan phongBan = findPhongBanById(nhanVienRequest.getMaPhongban());
                        existing.setPhongBan(phongBan);
                    }
                    nhanVienRepository.save(existing);
                    return mapToRespone(existing);

                })
                .orElseThrow(() -> new CustomResourceotFoundException("NhanVien not found with id: " + id));
    }

    @Override
    public void deleteById(Long id) {
        NhanvienRespose deleted = findById(id);

                if (deleted != null) {
                    nhanVienRepository.deleteById(id);
                }
    }



    private NhanvienRespose mapToRespone(NhanVien nhanVien){

        NhanvienRespose res = modelMapper.map(nhanVien, NhanvienRespose.class);

        if (nhanVien.getPhongBan() != null) {
            res.setPhongbanName(nhanVien.getPhongBan().getName());
        }

        return res;

    }

    private PhongBan findPhongBanById(Long phongBanId) {
        return phongBanRepository.findById(phongBanId)
                .orElseThrow(() -> new CustomResourceotFoundException("PhongBan not found with id: " + phongBanId));
    }



}
