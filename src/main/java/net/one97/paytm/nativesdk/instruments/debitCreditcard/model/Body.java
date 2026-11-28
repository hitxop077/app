package net.one97.paytm.nativesdk.instruments.debitCreditcard.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Body {

    @SerializedName("emiDetail")
    @Expose
    private EmiDetail emiDetail;

    @SerializedName("promoCodeDetail")
    @Expose
    private PromoCodeDetail promoCodeDetail;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    @Expose
    private ResultInfo resultInfo;

    @SerializedName("showKFSLink")
    @Expose
    private boolean showKFSLink;

    @SerializedName(SDKConstants.KEY_SHOW_LENDING_CONSENT)
    @Expose
    private boolean showLendingConsent;

    public EmiDetail getEmiDetail() {
        return this.emiDetail;
    }

    public PromoCodeDetail getPromoCodeDetail() {
        return this.promoCodeDetail;
    }

    public ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public boolean isShowKFSLink() {
        return this.showKFSLink;
    }

    public boolean isShowLendingConsent() {
        return this.showLendingConsent;
    }

    public void setEmiDetail(EmiDetail emiDetail) {
        this.emiDetail = emiDetail;
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public void setShowKFSLink(boolean z10) {
        this.showKFSLink = z10;
    }

    public void setShowLendingConsent(boolean z10) {
        this.showLendingConsent = z10;
    }
}
