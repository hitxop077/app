package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPincode extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("city")
    private String mCity;

    @SerializedName("pincode")
    private String mPincode;

    @SerializedName("state")
    private String mState;

    public String getCity() {
        return this.mCity;
    }

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getPincode() {
        return this.mPincode;
    }

    public String getState() {
        return this.mState;
    }
}
