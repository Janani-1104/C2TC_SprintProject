package com.tnsif.mall.controller;

import com.tnsif.mall.entity.Mall;
import com.tnsif.mall.service.MallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mall")
public class MallController {

    @Autowired
    private MallService mallService;

    @PostMapping
    public ResponseEntity<Mall> createMall(@RequestBody Mall mall) {
        return ResponseEntity.ok(mallService.addMall(mall));
    }

    @GetMapping
    public ResponseEntity<List<Mall>> getAllMalls() {
        return ResponseEntity.ok(mallService.getAllMalls());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mall> getMallById(@PathVariable Long id) {
        return mallService.getMallById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mall> updateMall(@PathVariable Long id, @RequestBody Mall mall) {
        return ResponseEntity.ok(mallService.updateMall(id, mall));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMall(@PathVariable Long id) {
        mallService.deleteMall(id);
        return ResponseEntity.noContent().build();
    }
}
