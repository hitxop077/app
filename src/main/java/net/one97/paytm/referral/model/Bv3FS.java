package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Bv3FS extends IJRPaytmDataModel {

    @SerializedName("attributes")
    VVpVRy attributeData;

    @SerializedName("displayName")
    String displayName;

    @SerializedName(SDKConstants.ICON_URL)
    String iconUrl;
    boolean isAnimated = false;

    @SerializedName("maxCount")
    int maxCount;

    @SerializedName("redeemed")
    int redeemed;

    public VVpVRy getAttributeData() {
        return this.attributeData;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public int getRedeemed() {
        return this.redeemed;
    }

    public boolean isAnimated() {
        return this.isAnimated;
    }

    public void setAttributeData(VVpVRy vVpVRy) {
        this.attributeData = vVpVRy;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setInAnimated(boolean z10) {
        this.isAnimated = z10;
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setRedeemed(int i10) {
        this.redeemed = i10;
    }
}
