package Repository;

import android.app.Application;

import java.util.List;

import DAO.VacationDAO;
import Database.VacationDatabaseBuilder;
import Entities.Vacations;

    public class Repository {

        private final VacationDAO mVacationDAO;

        private List<Vacations> mAllVacations;

        public Repository(Application application) {
            VacationDatabaseBuilder db = VacationDatabaseBuilder.getDatabase(application);

            mVacationDAO = db.vacationDAO();
        }

        // Vacation methods
        public List<Vacations> getAllVacations() {
            return mVacationDAO.getAllVacations();
        }

        public void insert(Vacations vacations) {
            mVacationDAO.insert(vacations);
        }

        public void update(Vacations vacations) {
            mVacationDAO.update(vacations);
        }

        public void delete(Vacations vacations) {
            mVacationDAO.delete(vacations);
        }

    }

