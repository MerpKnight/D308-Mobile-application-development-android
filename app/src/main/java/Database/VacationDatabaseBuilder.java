package Database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import DAO.ExcursionDAO;
import DAO.VacationDAO;
import Entities.Excursions;
import Entities.Vacations;

@Database(entities = {Vacations.class, Excursions.class}, version = 4, exportSchema = false)
public abstract class VacationDatabaseBuilder extends RoomDatabase {

    private static volatile VacationDatabaseBuilder INSTANCE;

    public abstract VacationDAO vacationDAO();

    public abstract ExcursionDAO excursionDAO();

    public static VacationDatabaseBuilder getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (VacationDatabaseBuilder.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    VacationDatabaseBuilder.class,
                                    "vacation_database"
                            )
                            .fallbackToDestructiveMigration(true)
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}