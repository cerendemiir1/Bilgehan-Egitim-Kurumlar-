package com.bilgehan.egitim.service;

import com.bilgehan.egitim.model.Egitim;
import com.bilgehan.egitim.model.EgitimIstegi;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EgitimService {

    private final List<Egitim> egitimler = new ArrayList<>();
    private long sonrakiId = 1;

    public synchronized Egitim egitimEkle(EgitimIstegi istek) {
        if (istek == null) {
            throw new IllegalArgumentException("error: Egitim bilgileri zorunludur.");
        }
        if (!"Kurs".equals(istek.egitimTipi()) && !"Seminer".equals(istek.egitimTipi())) {
            throw new IllegalArgumentException("error: Egitim tipi sadece Kurs veya Seminer olabilir.");
        }
        if (istek.egitimAdi() == null || istek.egitimAdi().isBlank()) {
            throw new IllegalArgumentException("error: Egitim adi zorunludur.");
        }
        if (istek.egitmenAdi() == null || istek.egitmenAdi().isBlank()) {
            throw new IllegalArgumentException("error: Egitmen adi zorunludur.");
        }

        Egitim egitim = new Egitim(sonrakiId++, istek.egitimAdi().trim(),
                istek.egitimTipi(), istek.egitmenAdi().trim());
        egitimler.add(egitim);
        return egitim;
    }

    public synchronized List<Egitim> egitimleriListele() {
        return List.copyOf(egitimler);
    }
}
