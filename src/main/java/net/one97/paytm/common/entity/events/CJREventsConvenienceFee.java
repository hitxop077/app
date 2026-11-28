package net.one97.paytm.common.entity.events;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.movies.booking.CJRTaxInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJREventsConvenienceFee extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("paytmCommission")
    private double paytmCommission;

    @SerializedName("prices")
    private CJREventsPricesModel prices;

    @SerializedName("tax")
    private ArrayList<CJRTaxInfo> taxList;

    @SerializedName("ticketInfo")
    private String ticketInfo;

    @SerializedName("totalCommision")
    private double totalCommision;

    @SerializedName("totalTax")
    private ArrayList<CJRTaxInfo> totalTaxList;

    public static long getSerialVersionUID() {
        return 1L;
    }

    public double getPaytmCommission() {
        return this.paytmCommission;
    }

    public CJREventsPricesModel getPrices() {
        return this.prices;
    }

    public ArrayList<CJRTaxInfo> getTaxList() {
        return this.taxList;
    }

    public String getTicketInfo() {
        return this.ticketInfo;
    }

    public double getTotalCommision() {
        return this.totalCommision;
    }

    public ArrayList<CJRTaxInfo> getTotalTaxList() {
        return this.totalTaxList;
    }

    public void setPrices(CJREventsPricesModel cJREventsPricesModel) {
        this.prices = cJREventsPricesModel;
    }

    public void setTicketInfo(String str) {
        this.ticketInfo = str;
    }
}
