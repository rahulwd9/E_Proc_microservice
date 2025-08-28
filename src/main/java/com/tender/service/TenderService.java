package com.tender.service;

import com.tender.entity.Tender;
import com.tender.repository.TenderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenderService {

    private final TenderRepository tenderRepository;

    public TenderService(TenderRepository tenderRepository) {
        this.tenderRepository = tenderRepository;
    }

    public List<Tender> getAllTenders() {
        return tenderRepository.findAll();
    }

    public Tender getTenderById(Long id) {
        return tenderRepository.findById(id).orElse(null);
    }

    public Tender createTender(Tender tender) {
        return tenderRepository.save(tender);
    }

    public Tender updateTender(Long id, Tender tender) {
        return tenderRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(tender.getTitle());
                    existing.setDescription(tender.getDescription());
                    existing.setStartDate(tender.getStartDate());
                    existing.setEndDate(tender.getEndDate());
                    existing.setEstimatedValue(tender.getEstimatedValue());
                    return tenderRepository.save(existing);
                }).orElse(null);
    }

    public void deleteTender(Long id) {
        tenderRepository.deleteById(id);
    }
}
