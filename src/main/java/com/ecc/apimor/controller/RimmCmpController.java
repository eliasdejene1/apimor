package com.ecc.apimor.controller;
import com.ecc.apimor.dto.RimmCmpDTO;
import com.ecc.apimor.service.RimmCmpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rimm-cmp")
@RequiredArgsConstructor
public class RimmCmpController {

    private final RimmCmpService service;

    @PostMapping
    public RimmCmpDTO create(@RequestBody RimmCmpDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{cod}")
    public RimmCmpDTO getById(@PathVariable String cod) {
        return service.getById(cod);
    }

    @GetMapping
    public List<RimmCmpDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{cod}")
    public RimmCmpDTO update(@PathVariable String cod, @RequestBody RimmCmpDTO dto) {
        return service.update(cod, dto);
    }

    @DeleteMapping("/{cod}")
    public void delete(@PathVariable String cod) {
        service.delete(cod);
    }
}
