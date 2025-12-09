package com.ecc.apimor.service.impl;

import com.ecc.apimor.dto.RimmCmpDTO;
import com.ecc.apimor.mapper.RimmCmpMapper;
import com.ecc.apimor.model.RimmCmp;
import com.ecc.apimor.repository.RimmCmpRepository;
import com.ecc.apimor.service.RimmCmpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RimmCmpServiceImpl implements RimmCmpService {

    private final RimmCmpRepository repository;
    private final RimmCmpMapper mapper;

    @Override
    public RimmCmpDTO create(RimmCmpDTO dto) {
        RimmCmp entity = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(entity));
    }

    @Override
    public RimmCmpDTO update(String cod, RimmCmpDTO dto) {
        RimmCmp existing = repository.findById(cod)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        // Update fields
        existing.setNam(dto.getNam());
        existing.setNamAr(dto.getNamAr());
        existing.setAdr(dto.getAdr());
        existing.setAdrAr(dto.getAdrAr());
        existing.setAd2(dto.getAd2());
        existing.setAd2Ar(dto.getAd2Ar());
        existing.setCity(dto.getCity());
        existing.setAd3(dto.getAd3());
        existing.setAd3Ar(dto.getAd3Ar());
        existing.setAd4Ar(dto.getAd4Ar());

        return mapper.toDTO(repository.save(existing));
    }

    @Override
    public RimmCmpDTO getById(String cod) {
        return repository.findById(cod)
                .map(mapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Company not found"));
    }

    @Override
    public List<RimmCmpDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String cod) {
        repository.deleteById(cod);
    }
}
