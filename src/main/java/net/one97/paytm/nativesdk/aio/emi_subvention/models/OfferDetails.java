package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class OfferDetails implements Serializable {

    @SerializedName(SDKConstants.OFFER_ID)
    private String offerId;

    public String getOfferId() {
        return this.offerId;
    }

    public void setOfferId(String str) {
        this.offerId = str;
    }
}
