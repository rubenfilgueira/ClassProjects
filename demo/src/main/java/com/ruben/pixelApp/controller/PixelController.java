package com.ruben.pixelApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ruben.pixelApp.model.Pixel;
import com.ruben.pixelApp.service.PixelService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pixels")
@CrossOrigin(origins = "*")
public class PixelController {

    private final PixelService pixelService;

    public PixelController(PixelService pixelService) {
        this.pixelService = pixelService;
    }

    @GetMapping
    public ResponseEntity<List<Pixel>> getAllPixels() {
        return ResponseEntity.ok(pixelService.getAllPixels());
    }

    @PostMapping
    public ResponseEntity<Void> paintPixel(@RequestBody Pixel pixel) {
        pixelService.savePixel(pixel);
        return ResponseEntity.ok().build();
    }
}