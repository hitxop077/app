package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class H8UuVVi extends IJRPaytmDataModel {

    @SerializedName("displayable")
    boolean displayable;

    @SerializedName("value")
    String value;

    public String getValue() {
        return this.value;
    }

    public boolean isDisplayable() {
        return this.displayable;
    }

    public void setDisplayable(boolean z10) {
        this.displayable = z10;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
