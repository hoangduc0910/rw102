package com.backend.repository.impl;

import com.backend.repository.IQLPositionRepository;
import com.entity.Department;
import com.entity.Position;
import com.entity.PositionName;
import com.utils.JDBCUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QLPositionRepositoryImpl implements IQLPositionRepository {

    @Override
    public Position findById(int Id) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "SELECT * FROM position WHERE position_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, Id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()){
                int positionId = resultSet.getInt("position_id");
                String positionName = resultSet.getString("position_name");
                PositionName posName = PositionName.valueOf(positionName);
                Position position = new Position(positionId, posName);
                return position;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            JDBCUtils.closeConnection();
        }
        return null;
    }

    @Override
    public List<Position> findAll() {
        List<Position> positions = new ArrayList<>();
        //Tạo kết nối đến database
        try {
            String url = "jdbc:mysql://localhost:3306/btvn_8";
            String username = "root";
            String password = "root";
            Connection connection = DriverManager.getConnection(url, username, password);
            String sql = "SELECT * FROM position";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()){
                int id = resultSet.getInt("position_id");
                String name = resultSet.getString("position_name");
                positions.add(new Position(id, PositionName.valueOf(name)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            JDBCUtils.closeConnection();
        }
        return positions;
    }
}
