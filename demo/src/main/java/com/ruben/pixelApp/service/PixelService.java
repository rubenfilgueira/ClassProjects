package com.ruben.pixelApp.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.ruben.pixelApp.model.Pixel;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class PixelService {

    private final RedisTemplate<String, String> redisTemplate;

    public PixelService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void savePixel(Pixel pixel) {
        String key = "pixel:" + pixel.getX() + ":" + pixel.getY();
        redisTemplate.opsForValue().set(key, pixel.getColor());
    }

    public List<Pixel> getAllPixels() {
        Set<String> keys = redisTemplate.keys("pixel:*");
        List<Pixel> pixels = new ArrayList<>();

        if (keys == null) return pixels;

        for (String key : keys) {
            String[] parts = key.split(":");
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            String color = redisTemplate.opsForValue().get(key);
            pixels.add(new Pixel(x, y, color, null));
        }

        return pixels;
    }
}