package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import net.one97.storefront.modal.grid.CJROfferV1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class OfferData implements Serializable {

    @SerializedName("isFlashCode")
    private Boolean isFlashSale;

    @SerializedName("cashback")
    private String mCashback;

    @SerializedName("code")
    private String mCode;

    @SerializedName("offer")
    private OfferDataModel mOffer;

    @SerializedName("offerText")
    private String mOfferText;

    @SerializedName("totalSavings")
    private String mTotalSavings;

    @SerializedName("validFrom")
    private String mValidFrom;

    @SerializedName("validUpto")
    private String mValidUpto;

    @SerializedName("visibleFrom")
    private String mVisibleFrom;

    @SerializedName("visibleUpto")
    private String mVisibleUpto;

    @SerializedName("offer_v1")
    private CJROfferV1 offerV1;

    public Boolean getFlashSale() {
        return this.isFlashSale;
    }

    public CJROfferV1 getOfferV1() {
        return this.offerV1;
    }

    public String getmCashback() {
        return this.mCashback;
    }

    public String getmCode() {
        return this.mCode;
    }

    public OfferDataModel getmOffer() {
        return this.mOffer;
    }

    public String getmOfferText() {
        return this.mOfferText;
    }

    public String getmTotalSavings() {
        return this.mTotalSavings;
    }

    public String getmValidFrom() {
        return this.mValidFrom;
    }

    public String getmValidUpto() {
        return this.mValidUpto;
    }

    public String getmVisibleFrom() {
        return this.mVisibleFrom;
    }

    public String getmVisibleUpto() {
        return this.mVisibleUpto;
    }

    public void setFlashSale(Boolean bool) {
        this.isFlashSale = bool;
    }

    public void setOfferV1(CJROfferV1 cJROfferV1) {
        this.offerV1 = cJROfferV1;
    }

    public void setmCashback(String str) {
        this.mCashback = str;
    }

    public void setmCode(String str) {
        this.mCode = str;
    }

    public void setmOffer(OfferDataModel offerDataModel) {
        this.mOffer = offerDataModel;
    }

    public void setmOfferText(String str) {
        this.mOfferText = str;
    }

    public void setmTotalSavings(String str) {
        this.mTotalSavings = str;
    }

    public void setmValidFrom(String str) {
        this.mValidFrom = str;
    }

    public void setmValidUpto(String str) {
        this.mValidUpto = str;
    }

    public void setmVisibleFrom(String str) {
        this.mVisibleFrom = str;
    }

    public void setmVisibleUpto(String str) {
        this.mVisibleUpto = str;
    }
}
