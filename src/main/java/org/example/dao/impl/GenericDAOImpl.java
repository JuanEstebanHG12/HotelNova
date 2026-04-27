package org.example.dao.impl;

import org.example.dao.GenericDAO;
import org.example.db.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public abstract class GenericDAOImpl<T, ID> implements GenericDAO<T, ID> {
    protected final ConnectionManager cm = ConnectionManager.getInstance();

    protected abstract String getFindByIdSQL();

    @Override
    public Optional findById(ID o) {
        try(Connection conn = cm.getConnection();
            PreparedStatement ps = conn.prepareStatement(getFindByIdSQL())){

        }catch (SQLException e){
            throw new RuntimeException("Error", e);
        }
        return Optional.empty();
    }

    @Override
    public List findAll() {
        return List.of();
    }

    @Override
    public boolean update(T entity) {
        return false;
    }

    @Override
    public boolean deleteById(ID o) {
        return false;
    }
}
