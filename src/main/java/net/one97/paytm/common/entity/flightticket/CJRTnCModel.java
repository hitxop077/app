package net.one97.paytm.common.entity.flightticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRTnCModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("promocode")
    private String promoCode;

    @SerializedName("terms")
    private String terms;

    public String getPromoCode() {
        return this.promoCode;
    }

    public String getTerms() {
        return this.terms;
    }

    public void setPromoCode(String str) {
        this.promoCode = str;
    }

    public void setTerms(String str) {
        this.terms = str;
    }
}
