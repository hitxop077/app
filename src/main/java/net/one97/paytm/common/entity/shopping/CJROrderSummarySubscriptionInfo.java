package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummarySubscriptionInfo implements IJRDataModel {

    @SerializedName("amount")
    private long mAmount;

    @SerializedName(SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private String mExpiryDate;

    @SerializedName(SFMiYa.AUTOMATIC_INTERVAL)
    private int mInterval;

    public String getExpiryDate() {
        return this.mExpiryDate;
    }

    public int getInterval() {
        return this.mInterval;
    }

    public long getSubscriptionAmount() {
        return this.mAmount;
    }
}
