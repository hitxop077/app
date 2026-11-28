package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.common.model.lightWeightUnified.UnifiedOfferLightWeight;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaymentOffer extends BaseDataModel {
    private List<PaymentOffer> emiOffers;

    @SerializedName("isAddNPayConvertOffer")
    private boolean isAddNPayConvertOffer;

    @SerializedName("isPromoVisible")
    private String isPromoVisible;

    @SerializedName("offer")
    private Offer offer;
    private String payMethod;

    @SerializedName("paymentOptions")
    private ArrayList<String> paymentOptions;

    @SerializedName("promoCode")
    private String promoCode;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("termTitle")
    private String termTitle;

    @SerializedName(alternate = {"terms"}, value = "termsUrl")
    private String termsUrl;
    private UnifiedOfferLightWeight unifiedOfferObject;

    @SerializedName("validFrom")
    private String validFrom;

    @SerializedName("validUpto")
    private String validUpto;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Offer extends BaseDataModel {

        @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
        private String icon;
        private String offerDescription;

        @SerializedName("termsTitle")
        private String termsTitle;

        @SerializedName(alternate = {"terms"}, value = "termsUrl")
        private String termsUrl;

        @SerializedName("text")
        private String text;

        @SerializedName("textRegional")
        private String textRegional;

        @SerializedName("title")
        private String title;

        @SerializedName("titleRegional")
        private String titleRegional;

        public String getIcon() {
            return this.icon;
        }

        public String getOfferDescription() {
            return this.offerDescription;
        }

        public String getTermsTitle() {
            return this.termsTitle;
        }

        public String getTermsUrl() {
            return this.termsUrl;
        }

        public String getText() {
            return this.text;
        }

        public String getTextRegional() {
            return TextUtils.isEmpty(this.textRegional) ? this.text : this.textRegional;
        }

        public String getTitle() {
            return this.title;
        }

        public String getTitleRegional() {
            return TextUtils.isEmpty(this.titleRegional) ? this.title : this.titleRegional;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setOfferDescription(String str) {
            this.offerDescription = str;
        }

        public void setTermsTitle(String str) {
            this.termsTitle = str;
        }

        public void setTermsUrl(String str) {
            this.termsUrl = str;
        }

        public void setText(String str) {
            this.text = str;
        }

        public void setTextRegional(String str) {
            this.textRegional = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setTitleRegional(String str) {
            this.titleRegional = str;
        }
    }

    public List<PaymentOffer> getEmiOffers() {
        return this.emiOffers;
    }

    public String getIsPromoVisible() {
        return this.isPromoVisible;
    }

    public Offer getOffer() {
        return this.offer;
    }

    public String getPayMethod() {
        return this.payMethod;
    }

    public ArrayList<String> getPaymentOptions() {
        return this.paymentOptions;
    }

    public String getPromoCode() {
        String str = this.promoCode;
        if (str != null && !str.isEmpty()) {
            return this.promoCode;
        }
        String str2 = this.promocode;
        return (str2 == null || str2.isEmpty()) ? "" : this.promocode;
    }

    public String getTermTitle() {
        return this.termTitle;
    }

    public String getTermsUrl() {
        return this.termsUrl;
    }

    public UnifiedOfferLightWeight getUnifiedOfferObject() {
        return this.unifiedOfferObject;
    }

    public String getValidFrom() {
        return this.validFrom;
    }

    public String getValidUpto() {
        return this.validUpto;
    }

    public boolean isAddNPayConvertOffer() {
        return this.isAddNPayConvertOffer;
    }

    public void setAddNPayConvertOffer(boolean z10) {
        this.isAddNPayConvertOffer = z10;
    }

    public void setEmiOffers(List<PaymentOffer> list) {
        this.emiOffers = list;
    }

    public void setIsPromoVisible(String str) {
        this.isPromoVisible = str;
    }

    public void setOffer(Offer offer) {
        this.offer = offer;
    }

    public void setPayMethod(String str) {
        this.payMethod = str;
    }

    public void setPromoCode(String str) {
        this.promoCode = str;
    }

    public void setTermTitle(String str) {
        this.termTitle = str;
    }

    public void setTermsUrl(String str) {
        this.termsUrl = str;
    }

    public void setUnifiedOfferObject(UnifiedOfferLightWeight unifiedOfferLightWeight) {
        this.unifiedOfferObject = unifiedOfferLightWeight;
    }

    public void setValidFrom(String str) {
        this.validFrom = str;
    }

    public void setValidUpto(String str) {
        this.validUpto = str;
    }
}
