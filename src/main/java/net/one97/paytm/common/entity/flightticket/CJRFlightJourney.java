package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRFlightJourney implements IJRDataModel {

    @SerializedName("return")
    private CJRFlightReturnItem cjrFlightReturnItem;

    @SerializedName("flights")
    private List<CJRFlightItem> flights = new ArrayList();

    @SerializedName(SFMiYa.INTENT_EXTRA_FLIGHT_REFUNDABLE)
    private Boolean refundable;

    @SerializedName("seller")
    private String seller;

    @SerializedName("type")
    private String type;

    public CJRFlightReturnItem getCjrFlightReturnItem() {
        return this.cjrFlightReturnItem;
    }

    public List<CJRFlightItem> getFlights() {
        return this.flights;
    }

    public Boolean getRefundable() {
        return this.refundable;
    }

    public String getSeller() {
        return this.seller;
    }

    public String getType() {
        return this.type;
    }

    public void setCjrFlightReturnItem(CJRFlightReturnItem cJRFlightReturnItem) {
        this.cjrFlightReturnItem = cJRFlightReturnItem;
    }

    public void setFlights(List<CJRFlightItem> list) {
        this.flights = list;
    }

    public void setRefundable(Boolean bool) {
        this.refundable = bool;
    }

    public void setSeller(String str) {
        this.seller = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
