package org.bus_ticket_pro.service;

import org.bus_ticket_pro.entity.Bus;
import org.bus_ticket_pro.repository.BusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BusService {

    private final BusRepository busRepository;

    public List<Bus> findAll() {
        return busRepository.findAll();
    }

    public Bus findById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe có ID: " + id));
    }

    @Transactional
    public Bus save(Bus bus) {
        if (bus.getId() == null && busRepository.existsByPlateNumber(bus.getPlateNumber())) {
            throw new RuntimeException("Biển số xe đã tồn tại!");
        }
        return busRepository.save(bus);
    }

    @Transactional
    public void deleteById(Long id) {
        busRepository.deleteById(id);
    }
}