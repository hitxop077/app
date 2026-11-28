package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CashBackTnCModal extends IJRPaytmDataModel {

    @SerializedName("terms")
    private String terms;

    @SerializedName("terms_title")
    private String terms_title;

    public String getTerms() {
        return this.terms;
    }

    public String getTermsTitle() {
        return this.terms_title;
    }

    public void setTerms(String str) {
        this.terms = str;
    }

    public void setTermsTitle(String str) {
        this.terms_title = str;
    }
}
