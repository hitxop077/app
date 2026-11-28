package net.one97.storefront.modal.stores;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class Location implements Serializable {

    @SerializedName(SDKConstants.LATITUDE)
    private Double mLat;

    @SerializedName("lon")
    private Double mLon;

    public Double getLat() {
        return this.mLat;
    }

    public Double getLon() {
        return this.mLon;
    }

    public void setLat(Double d10) {
        this.mLat = d10;
    }

    public void setLon(Double d10) {
        this.mLon = d10;
    }
}
