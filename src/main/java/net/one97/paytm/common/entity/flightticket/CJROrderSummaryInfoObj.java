package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryInfoObj implements IJRDataModel {

    @SerializedName("c_sid")
    private String c_sid;

    public String getC_sid() {
        return this.c_sid;
    }

    public void setC_sid(String str) {
        this.c_sid = str;
    }
}
