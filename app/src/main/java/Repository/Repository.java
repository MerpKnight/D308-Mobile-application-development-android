package Repository;

import android.app.Application;

import java.util.List;

import DAO.ExcursionDAO;
import DAO.VacationDAO;
import Database.VacationDatabaseBuilder;
import Entities.Excursions;
import Entities.Vacations;

    public class Repository {

        private final VacationDAO mVacationDAO;
        private final ExcursionDAO mExcursionDAO;

        private List<Vacations> mAllVacations;

        public Repository(Application application) {
            VacationDatabaseBuilder db = VacationDatabaseBuilder.getDatabase(application);

            mVacationDAO = db.vacationDAO();
            mExcursionDAO = db.excursionDAO();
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

        //Excursion Methods
        public List<Excursions> getAllExcursions() {
            return mExcursionDAO.getAllExcursions();
        }
        public List<Excursions> getAssociatedExcursions(int vacationID) {
            return mExcursionDAO.getAssociatedExcursions(vacationID);}

        public void insert(Excursions excursion) {
            mExcursionDAO.insert(excursion);}


        public void update(Excursions excursion) {
            mExcursionDAO.update(excursion);
        }

        public void delete(Excursions excursion) {
            mExcursionDAO.delete(excursion);
        }
    }

