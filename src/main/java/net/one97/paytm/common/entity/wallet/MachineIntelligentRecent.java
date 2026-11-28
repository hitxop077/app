package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MachineIntelligentRecent implements IJRDataModel {

    @SerializedName("weekday")
    private weekday weekday = new weekday();

    @SerializedName("location")
    private Location location = new Location();

    @SerializedName("timeOfDay")
    private Timeofday timeOfDay = new Timeofday();

    /* JADX INFO: compiled from: Obfuscated */
    public static class Location implements IJRDataModel {

        @SerializedName("Latitudeweight")
        private double Latitudeweight = 0.0d;

        @SerializedName("latitudeCount")
        private int latitudeCount = 0;

        @SerializedName("Longitudeweight")
        private double Longitudeweight = 0.0d;

        @SerializedName("LongitudeCount")
        private int LongitudeCount = 0;

        public int getLatitudeCount() {
            return this.latitudeCount;
        }

        public double getLatitudeweight() {
            return this.Latitudeweight;
        }

        public int getLongitudeCount() {
            return this.LongitudeCount;
        }

        public double getLongitudeweight() {
            return this.Longitudeweight;
        }

        public void setLatitudeCount(int i10) {
            this.latitudeCount = i10;
        }

        public void setLatitudeweight(double d10) {
            this.Latitudeweight = d10;
        }

        public void setLongitudeCount(int i10) {
            this.LongitudeCount = i10;
        }

        public void setLongitudeweight(double d10) {
            this.Longitudeweight = d10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Timeofday implements IJRDataModel {

        @SerializedName("timeOfDayCount")
        private int timeOfDayCount = 0;

        @SerializedName("timeOfDayweight")
        private double timeOfDayweight;

        public int getTimeOfDayCount() {
            return this.timeOfDayCount;
        }

        public double getTimeOfDayweight() {
            return this.timeOfDayweight;
        }

        public void setTimeOfDayCount(int i10) {
            this.timeOfDayCount = i10;
        }

        public void setTimeOfDayweight(double d10) {
            this.timeOfDayweight = d10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class weekday implements IJRDataModel {

        @SerializedName("sun")
        private int sun = 0;

        @SerializedName("mon")
        private int mon = 0;

        @SerializedName("tues")
        private int tues = 0;

        @SerializedName("wed")
        private int wed = 0;

        @SerializedName("thus")
        private int thus = 0;

        @SerializedName("fri")
        private int fri = 0;

        @SerializedName("sat")
        private int sat = 0;

        public int getFri() {
            return this.fri;
        }

        public int getMon() {
            return this.mon;
        }

        public int getSat() {
            return this.sat;
        }

        public int getSun() {
            return this.sun;
        }

        public int getThus() {
            return this.thus;
        }

        public int getTues() {
            return this.tues;
        }

        public int getWed() {
            return this.wed;
        }

        public void setFri(int i10) {
            this.fri = i10;
        }

        public void setMon(int i10) {
            this.mon = i10;
        }

        public void setSat(int i10) {
            this.sat = i10;
        }

        public void setSun(int i10) {
            this.sun = i10;
        }

        public void setThus(int i10) {
            this.thus = i10;
        }

        public void setTues(int i10) {
            this.tues = i10;
        }

        public void setWed(int i10) {
            this.wed = i10;
        }

        public void updateweekdaycount(weekday weekdayVar, int i10) {
            if (i10 == 1) {
                weekdayVar.setSun(weekdayVar.getSun() + 1);
                return;
            }
            if (i10 == 2) {
                weekdayVar.setMon(weekdayVar.getMon() + 1);
                return;
            }
            if (i10 == 3) {
                weekdayVar.setTues(weekdayVar.getTues() + 1);
                return;
            }
            if (i10 == 4) {
                weekdayVar.setWed(weekdayVar.getWed() + 1);
                return;
            }
            if (i10 == 5) {
                weekdayVar.setThus(weekdayVar.getThus() + 1);
            } else if (i10 == 6) {
                weekdayVar.setFri(weekdayVar.getFri() + 1);
            } else if (i10 == 7) {
                weekdayVar.setSat(weekdayVar.getSat() + 1);
            }
        }
    }

    public Location getLocation() {
        return this.location;
    }

    public Timeofday getTimeOfDay() {
        return this.timeOfDay;
    }

    public weekday getWeekday() {
        return this.weekday;
    }
}
