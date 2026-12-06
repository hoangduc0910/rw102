package com.backend.repository;

import com.entity.Position;

import java.util.List;

public interface IQLPositionRepository {
    Position findById(int Id);

    List<Position> findAll();
}
