package net.one97.paytm.referral.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class PGzD6265 extends IJRPaytmDataModel {

    @SerializedName("terms")
    String terms;

    @SerializedName("terms_title")
    String terms_title;

    public String getTerms() {
        return this.terms;
    }

    public String getTerms_title() {
        return this.terms_title;
    }

    public void setTerms(String str) {
        this.terms = str;
    }

    public void setTerms_title(String str) {
        this.terms_title = str;
    }
}
