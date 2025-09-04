package com.byte_trio.fine_service.service;

import com.byte_trio.fine_service.model.Fine;
import com.byte_trio.fine_service.repo.FineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FineService {
    @Autowired
    FineRepo fineRepo;

    public String saveFine(Fine fine) {
        fineRepo.save(fine);
        return "Fine Details saved Successfully.";
    }

    public Boolean checkFine(String fineId) {
        if (!fineRepo.existsById(fineId)) {
            return null;
        } else {
            return fineRepo.findById(fineId).get().isPaidStatus();
        }
    }


    public String deletefine() {
        fineRepo.deletefine();
        return "Fine statement deleted.";
    }
}
