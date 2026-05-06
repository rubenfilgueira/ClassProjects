package com.ruben.pixelApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pixel {
    private int x;
    private int y;
    private String color;
    private String user;
}
