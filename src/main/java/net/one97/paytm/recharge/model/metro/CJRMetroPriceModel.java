package net.one97.paytm.recharge.model.metro;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRMetroPriceModel implements IJRDataModel {

    @SerializedName("code")
    private int code;

    @SerializedName("expiry_time")
    private String expiryTime;

    @SerializedName(SFMiYa.KEY_BUS_SEARCH_SORT_BY_FARE)
    private double fare;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName("label")
    private String label;

    @SerializedName("no_of_trips")
    private int noOfTrips;

    @SerializedName("registrationFee")
    private int registrationFee;

    @SerializedName("reqType")
    private String reqType;

    @SerializedName("selection")
    private boolean selection;

    @SerializedName("valid_for")
    private String validFor;

    public int getCode() {
        return this.code;
    }

    public String getExpiryTime() {
        return this.expiryTime;
    }

    public double getFare() {
        return this.fare;
    }

    public String getLabel() {
        return this.label;
    }

    public int getNoOfTrips() {
        return this.noOfTrips;
    }

    public int getRegistrationFee() {
        return this.registrationFee;
    }

    public String getReqType() {
        return this.reqType;
    }

    public String getValidFor() {
        return this.validFor;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isSelection() {
        return this.selection;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
