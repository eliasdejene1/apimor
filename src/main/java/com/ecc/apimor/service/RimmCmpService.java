package com.ecc.apimor.service;


import com.ecc.apimor.dto.RimmCmpDTO;

import java.util.List;

public interface RimmCmpService {
//    RimmCmp create(RimmCmp cmp);
//    RimmCmp update(String cod, RimmCmp cmp);
//    void delete(String cod);
//    RimmCmp getById(String cod);
//    List<RimmCmp> getAll();

    RimmCmpDTO create(RimmCmpDTO dto);

    RimmCmpDTO update(String cod, RimmCmpDTO dto);

    RimmCmpDTO getById(String cod);

    List<RimmCmpDTO> getAll();

    void delete(String cod);
}
