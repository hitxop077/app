package net.one97.paytm.common.entity.movies.foodbeverage;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRTotalPriceTaxSplit implements IJRDataModel {

    @SerializedName("CGST")
    private Float CGST;

    @SerializedName("SGST")
    private Float SGST;

    @SerializedName("TGST")
    private Float TGST;

    @SerializedName("net_premium")
    private Float netPremium;

    @SerializedName("total_premium")
    private Float totalPremium;

    public Float getCGST() {
        return this.CGST;
    }

    public Float getNetPremium() {
        return this.netPremium;
    }

    public Float getSGST() {
        return this.SGST;
    }

    public Float getTGST() {
        return this.TGST;
    }

    public Float getTotalPremium() {
        return this.totalPremium;
    }

    public void setCGST(Float f10) {
        this.CGST = f10;
    }

    public void setNetPremium(Float f10) {
        this.netPremium = f10;
    }

    public void setSGST(Float f10) {
        this.SGST = f10;
    }

    public void setTGST(Float f10) {
        this.TGST = f10;
    }

    public void setTotalPremium(Float f10) {
        this.totalPremium = f10;
    }
}
