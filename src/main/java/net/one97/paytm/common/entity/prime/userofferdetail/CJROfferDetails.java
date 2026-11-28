package net.one97.paytm.common.entity.prime.userofferdetail;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROfferDetails implements IJRDataModel {

    @SerializedName("descriptions")
    String descriptions;

    @SerializedName("isClaimOffer")
    boolean isClaimOffer;

    @SerializedName("stepsLabel")
    String stepsLabel;

    public CJROfferDetails(String str, boolean z10, String str2) {
        this.descriptions = str;
        this.isClaimOffer = z10;
        this.stepsLabel = str2;
    }

    public String getDescriptions() {
        return this.descriptions;
    }

    public String getStepsLabel() {
        return this.stepsLabel;
    }

    public boolean isClaimOffer() {
        return this.isClaimOffer;
    }
}
