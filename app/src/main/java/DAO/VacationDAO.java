package DAO;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import Entities.Vacations;

@Dao
    public interface VacationDAO {

        @Insert
        void insert(Vacations vacations);

        @Update
        void update(Vacations vacations);

        @Delete
        void delete(Vacations vacations);

        @Query("SELECT * FROM vacations ORDER BY vacationID ASC")
        List<Vacations> getAllVacations();

        @Query("SELECT * FROM vacations WHERE vacationID = :vacationID")
        Vacations getVacationByID(int vacationID);
    }

