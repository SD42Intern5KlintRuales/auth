package com.example.demo.dto;

import com.example.demo.entity.EisenhowerQuadrant;
import jakarta.validation.constraints.NotNull;

public record ChangeEisenhowerRequest(
        @NotNull EisenhowerQuadrant quadrant
) {
}