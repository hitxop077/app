package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryCashback implements IJRDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName("cashback_text")
    private String cashback_text;

    public String getAmount() {
        return this.amount;
    }

    public String getCashback_text() {
        return this.cashback_text;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setCashback_text(String str) {
        this.cashback_text = str;
    }
}
