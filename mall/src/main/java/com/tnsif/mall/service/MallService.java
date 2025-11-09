package com.tnsif.mall.service;

import com.tnsif.mall.entity.Mall;
import com.tnsif.mall.repository.MallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MallService {

    @Autowired
    private MallRepository mallRepository;

    public Mall addMall(Mall mall) {
        return mallRepository.save(mall);
    }

    public List<Mall> getAllMalls() {
        return mallRepository.findAll();
    }

    public Optional<Mall> getMallById(Long id) {
        return mallRepository.findById(id);
    }

    public Mall updateMall(Long id, Mall mallDetails) {
        Mall mall = mallRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Mall not found with id: " + id));

        mall.setName(mallDetails.getName());
        mall.setOwnerName(mallDetails.getOwnerName());
        mall.setLocation(mallDetails.getLocation());
        mall.setNumberOfShops(mallDetails.getNumberOfShops());
        mall.setContactNumber(mallDetails.getContactNumber());
        mall.setEstablishedDate(mallDetails.getEstablishedDate());
        mall.setActive(mallDetails.isActive());

        return mallRepository.save(mall);
    }

    public void deleteMall(Long id) {
        mallRepository.deleteById(id);
    }
}
