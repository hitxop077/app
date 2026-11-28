package net.one97.paytm.vipcashback.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR extends IJRPaytmDataModel {

    @SerializedName("action")
    String action;

    @SerializedName("cashback")
    String cashback;

    @SerializedName("expiry")
    String expiry;

    @SerializedName("gold")
    String gold;

    @SerializedName("points")
    String points;

    @SerializedName("voucher")
    String voucher;

    public String getAction() {
        return this.action;
    }

    public String getCashback() {
        return this.cashback;
    }

    public String getExpiry() {
        return this.expiry;
    }

    public String getGold() {
        return this.gold;
    }

    public String getPoints() {
        return this.points;
    }

    public String getVoucher() {
        return this.voucher;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setCashback(String str) {
        this.cashback = str;
    }

    public void setExpiry(String str) {
        this.expiry = str;
    }

    public void setGold(String str) {
        this.gold = str;
    }

    public void setPoints(String str) {
        this.points = str;
    }

    public void setVoucher(String str) {
        this.voucher = str;
    }
}
