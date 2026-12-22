package com.bilgehan.egitim.controller;

import com.bilgehan.egitim.model.Egitim;
import com.bilgehan.egitim.model.EgitimIstegi;
import com.bilgehan.egitim.service.EgitimService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/egitimler")
public class EgitimController {

    private final EgitimService egitimService;

    public EgitimController(EgitimService egitimService) {
        this.egitimService = egitimService;
    }

    @PostMapping
    public ResponseEntity<Egitim> egitimEkle(@RequestBody EgitimIstegi istek) {
        return ResponseEntity.status(HttpStatus.CREATED).body(egitimService.egitimEkle(istek));
    }

    @GetMapping
    public List<Egitim> egitimleriListele() {
        return egitimService.egitimleriListele();
    }
}
