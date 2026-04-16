package com.example.kiemtra_java6.controller;


import com.example.kiemtra_java6.dto.NhanVienRequest;
import com.example.kiemtra_java6.dto.NhanvienRespose;
import com.example.kiemtra_java6.sevicer.NhanVienService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/nhanvien")
public class NhanVienController {

    private final NhanVienService nhanVienService;

    @GetMapping
    public ResponseEntity<List<NhanvienRespose>> findAll() {
        return ResponseEntity.ok(nhanVienService.findAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<NhanvienRespose> findById(@PathVariable Long id) {
        return ResponseEntity.ok(nhanVienService.findById(id));
    }


    @PostMapping
    public ResponseEntity<NhanvienRespose> add(@Valid @RequestBody NhanVienRequest nhanVienRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(nhanVienService.save(nhanVienRequest));
    }


    @PutMapping("/{id}")
    public ResponseEntity<NhanvienRespose> update(@Valid @RequestBody NhanVienRequest nhanVienRequest, @PathVariable Long id) {
        return ResponseEntity.ok(nhanVienService.update(nhanVienRequest, id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        nhanVienService.deleteById(id);
        return ResponseEntity.noContent().build();
    }





}
