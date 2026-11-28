package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LksRT6 extends IJRPaytmDataModel {

    @SerializedName("code")
    String code;

    @SerializedName("editable")
    boolean isCodeEditable;

    public String getCode() {
        return this.code;
    }

    public boolean isCodeEditable() {
        return this.isCodeEditable;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCodeEditable(boolean z10) {
        this.isCodeEditable = z10;
    }
}
