package Entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

    @Entity(tableName = "vacations")
    public class Vacations {
        @PrimaryKey(autoGenerate = true)
        private int vacationID;

        private String title;
        private String hotel;
        private String startDate;
        private String endDate;

    public Vacations(String title, String hotel, String startDate, String endDate) {
        this.title = title;
        this.hotel = hotel;
        this.startDate = startDate;
        this.endDate = endDate;

    }
        // Getter and Setter for vacationID

        public int getVacationID () {
            return vacationID;
        }

        public void setVacationID ( int vacationID){
            this.vacationID = vacationID;
        }

        // Getter and Setter for title
        public String getTitle () {
            return title;
        }

        public void setTitle (String title){
            this.title = title;
        }

        // Getter and Setter for hotel
        public String getHotel() {
            return hotel;
        }

        public void setHotel(String hotel){
            this.hotel = hotel;
        }

        // Getter and Setter for startDate
        public String getStartDate () {
            return startDate;
        }

        public void setStartDate (String startDate){
            this.startDate = startDate;
        }

        // Getter and Setter for endDate
        public String getEndDate () {
            return endDate;
        }

        public void setEndDate (String endDate){
            this.endDate = endDate;
        }
    }

