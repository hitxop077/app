package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFlightTaxBreakupDetail implements IJRDataModel {

    @SerializedName("Fuel Surcharge")
    private double mFuelCharge;

    @SerializedName("Krishi Kalyan Cess")
    private double mKrishiKalyanCess;

    @SerializedName("Passenger Service Fare")
    private double mPassengerServiceFare;

    @SerializedName("SVCT")
    private double mSvct;

    @SerializedName("Swachh Bharat Cess")
    private double mSwachBharatCess;

    @SerializedName("User Development Fee")
    private double mUserDevFee;

    public double getmFuelCharge() {
        return this.mFuelCharge;
    }

    public double getmKrishiKalyanCess() {
        return this.mKrishiKalyanCess;
    }

    public double getmPassengerServiceFare() {
        return this.mPassengerServiceFare;
    }

    public double getmSvct() {
        return this.mSvct;
    }

    public double getmSwachBharatCess() {
        return this.mSwachBharatCess;
    }

    public double getmUserDevFee() {
        return this.mUserDevFee;
    }

    public void setmFuelCharge(double d10) {
        this.mFuelCharge = d10;
    }

    public void setmKrishiKalyanCess(double d10) {
        this.mKrishiKalyanCess = d10;
    }

    public void setmPassengerServiceFare(double d10) {
        this.mPassengerServiceFare = d10;
    }

    public void setmSvct(double d10) {
        this.mSvct = d10;
    }

    public void setmSwachBharatCess(double d10) {
        this.mSwachBharatCess = d10;
    }

    public void setmUserDevFee(double d10) {
        this.mUserDevFee = d10;
    }
}
