package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryJourneyDetails implements IJRDataModel {

    @SerializedName("flight_id")
    private String flight_id;

    @SerializedName("flights")
    private ArrayList<CJROrderSummaryFlights> flights;

    @SerializedName(SFMiYa.INTENT_EXTRA_FLIGHT_REFUNDABLE)
    private String refundable;

    @SerializedName("seller")
    private String seller;

    @SerializedName("type")
    private String type;

    public String getFlight_id() {
        return this.flight_id;
    }

    public ArrayList<CJROrderSummaryFlights> getFlights() {
        return this.flights;
    }

    public String getRefundable() {
        return this.refundable;
    }

    public String getSeller() {
        return this.seller;
    }

    public String getType() {
        return this.type;
    }

    public void setFlight_id(String str) {
        this.flight_id = str;
    }

    public void setFlights(ArrayList<CJROrderSummaryFlights> arrayList) {
        this.flights = arrayList;
    }

    public void setRefundable(String str) {
        this.refundable = str;
    }

    public void setSeller(String str) {
        this.seller = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "ClassPojo [refundable = " + this.refundable + ", flights = " + this.flights + ", flight_id = " + this.flight_id + ", type = " + this.type + ", seller = " + this.seller + "]";
    }
}
