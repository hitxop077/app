package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ApplyPromoResponse extends BaseDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Body extends BaseDataModel {

        @SerializedName("paymentOffer")
        private PaymentOffer paymentOffer;

        @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
        private ResultInfo resultInfo;

        public PaymentOffer getPaymentOffer() {
            return this.paymentOffer;
        }

        public ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        public void setPaymentOffer(PaymentOffer paymentOffer) {
            this.paymentOffer = paymentOffer;
        }

        public void setResultInfo(ResultInfo resultInfo) {
            this.resultInfo = resultInfo;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Head extends BaseDataModel {

        @SerializedName("requestId")
        private String requestId;

        @SerializedName("responseTimestamp")
        private String responseTimestamp;

        @SerializedName("version")
        private String version;

        public String getRequestId() {
            return this.requestId;
        }

        public String getResponseTimestamp() {
            return this.responseTimestamp;
        }

        public String getVersion() {
            return this.version;
        }

        public void setRequestId(String str) {
            this.requestId = str;
        }

        public void setResponseTimestamp(String str) {
            this.responseTimestamp = str;
        }

        public void setVersion(String str) {
            this.version = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class OfferBreakup extends BaseDataModel {

        @SerializedName(SDKConstants.KEY_APPLICABLE_TENURES)
        private ArrayList<String> applicableTenures;

        @SerializedName("cashbackAmount")
        private String cashbackAmount;

        @SerializedName("instantDiscount")
        private String instantDiscount;

        @SerializedName(SDKConstants.PAY_METHOD)
        private String payMethod;

        @SerializedName("promoVisibility")
        private String promoVisibility;

        @SerializedName("promocodeApplied")
        private String promocodeApplied;

        @SerializedName(SFMiYa.PROMOTEXT)
        private String promotext;

        @SerializedName("tncUrl")
        private String tncUrl;

        public ArrayList<String> getApplicableTenures() {
            return this.applicableTenures;
        }

        public String getCashbackAmount() {
            return this.cashbackAmount;
        }

        public String getInstantDiscount() {
            return this.instantDiscount;
        }

        public String getPayMethod() {
            return this.payMethod;
        }

        public String getPromoVisibility() {
            return this.promoVisibility;
        }

        public String getPromocodeApplied() {
            return this.promocodeApplied;
        }

        public String getPromotext() {
            return this.promotext;
        }

        public String getTncUrl() {
            return this.tncUrl;
        }

        public boolean isPromoVisible() {
            return !TextUtils.isEmpty(this.promoVisibility) && "true".equalsIgnoreCase(this.promoVisibility.toLowerCase());
        }

        public void setApplicableTenures(ArrayList<String> arrayList) {
            this.applicableTenures = arrayList;
        }

        public void setCashbackAmount(String str) {
            this.cashbackAmount = str;
        }

        public void setInstantDiscount(String str) {
            this.instantDiscount = str;
        }

        public void setPayMethod(String str) {
            this.payMethod = str;
        }

        public void setPromoVisibility(String str) {
            this.promoVisibility = str;
        }

        public void setPromocodeApplied(String str) {
            this.promocodeApplied = str;
        }

        public void setPromotext(String str) {
            this.promotext = str;
        }

        public void setTncUrl(String str) {
            this.tncUrl = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PaymentOffer extends BaseDataModel {

        @SerializedName(SDKConstants.KEY_TOTAL_INSTANT_DISCOUNT)
        private Double effectivePromoDeduction;

        @SerializedName("effectivePromoSaving")
        private Double effectivePromoSaving;
        private boolean hasBothCashbackAndDiscount;
        private boolean isItemBasedOffer;
        private boolean isMultiItem;
        private boolean isUnifiedOffer;
        private ArrayList<EmiItemWiseDetailsModel> itemDetailsList;

        @SerializedName("offerBreakup")
        private ArrayList<OfferBreakup> offerBreakup;

        @SerializedName(SDKConstants.PAY_METHOD)
        private String payMethod;

        @SerializedName("prePromoText")
        private String prePromoText;

        @SerializedName("promoCode")
        private String promoCode;

        @SerializedName("promoContext")
        private Object promoContext;

        @SerializedName("promoVisibility")
        private boolean promoVisibility;

        @SerializedName("promocode")
        private String promocode;

        @SerializedName(SFMiYa.PROMOTEXT)
        private String promotext;

        @SerializedName("responseCode")
        private int responseCode;

        @SerializedName("savings")
        private Object savings;

        @SerializedName("status")
        private int status;

        @SerializedName("tncUrl")
        private String tncUrl;

        @SerializedName("totalCashbackAmount")
        private String totalCashbackAmount;
        private Double totalEffectivePrice;

        @SerializedName("totalInstantDiscount")
        private String totalInstantDiscount;
        private Double totalPayableAmount;
        private UnifiedOfferBody unifiedOfferObject;

        @SerializedName("verificationCode")
        private String verificationCode;

        public PaymentOffer() {
            Double dValueOf = Double.valueOf(0.0d);
            this.effectivePromoDeduction = dValueOf;
            this.effectivePromoSaving = dValueOf;
            this.itemDetailsList = null;
            this.isMultiItem = false;
            this.hasBothCashbackAndDiscount = false;
            this.totalPayableAmount = dValueOf;
            this.totalEffectivePrice = null;
            this.isUnifiedOffer = false;
        }

        public Double getEffectivePromoDeduction() {
            return this.effectivePromoDeduction;
        }

        public Double getEffectivePromoSaving() {
            return this.effectivePromoSaving;
        }

        public ArrayList<EmiItemWiseDetailsModel> getItemDetailsList() {
            return this.itemDetailsList;
        }

        public ArrayList<OfferBreakup> getOfferBreakup() {
            return this.offerBreakup;
        }

        public String getPayMethod() {
            return this.payMethod;
        }

        public String getPrePromoText() {
            return this.prePromoText;
        }

        public String getPromoCode() {
            return this.promoCode;
        }

        public Object getPromoContext() {
            return this.promoContext;
        }

        public String getPromocode() {
            return this.promocode;
        }

        public String getPromotext() {
            return this.promotext;
        }

        public int getResponseCode() {
            return this.responseCode;
        }

        public Object getSavings() {
            return this.savings;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTncUrl() {
            return this.tncUrl;
        }

        public String getTotalCashbackAmount() {
            return this.totalCashbackAmount;
        }

        public Double getTotalEffectivePrice() {
            return this.totalEffectivePrice;
        }

        public String getTotalInstantDiscount() {
            return this.totalInstantDiscount;
        }

        public Double getTotalPayableAmount() {
            return this.totalPayableAmount;
        }

        public UnifiedOfferBody getUnifiedOfferObject() {
            return this.unifiedOfferObject;
        }

        public String getVerificationCode() {
            return this.verificationCode;
        }

        public boolean isHasBothCashbackAndDiscount() {
            return this.hasBothCashbackAndDiscount;
        }

        public boolean isItemBasedOffer() {
            return this.isItemBasedOffer;
        }

        public boolean isMultiItem() {
            return this.isMultiItem;
        }

        public boolean isPromoVisibility() {
            return this.promoVisibility;
        }

        public boolean isUnifiedOffer() {
            return this.isUnifiedOffer;
        }

        public void setEffectivePromoDeduction(Double d10) {
            this.effectivePromoDeduction = d10;
        }

        public void setEffectivePromoSaving(Double d10) {
            this.effectivePromoSaving = d10;
        }

        public void setHasBothCashbackAndDiscount(boolean z10) {
            this.hasBothCashbackAndDiscount = z10;
        }

        public void setItemBasedOffer(boolean z10) {
            this.isItemBasedOffer = z10;
        }

        public void setItemDetailsList(ArrayList<EmiItemWiseDetailsModel> arrayList) {
            this.itemDetailsList = arrayList;
        }

        public void setMultiItem(boolean z10) {
            this.isMultiItem = z10;
        }

        public void setOfferBreakup(ArrayList<OfferBreakup> arrayList) {
            this.offerBreakup = arrayList;
        }

        public void setPayMethod(String str) {
            this.payMethod = str;
        }

        public void setPrePromoText(String str) {
            this.prePromoText = str;
        }

        public void setPromoCode(String str) {
            this.promoCode = str;
        }

        public void setPromoContext(Object obj) {
            this.promoContext = obj;
        }

        public void setPromoVisibility(boolean z10) {
            this.promoVisibility = z10;
        }

        public void setPromocode(String str) {
            this.promocode = str;
        }

        public void setPromotext(String str) {
            this.promotext = str;
        }

        public void setResponseCode(int i10) {
            this.responseCode = i10;
        }

        public void setSavings(Object obj) {
            this.savings = obj;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setTncUrl(String str) {
            this.tncUrl = str;
        }

        public void setTotalCashbackAmount(String str) {
            this.totalCashbackAmount = str;
        }

        public void setTotalEffectivePrice(Double d10) {
            this.totalEffectivePrice = d10;
        }

        public void setTotalInstantDiscount(String str) {
            this.totalInstantDiscount = str;
        }

        public void setTotalPayableAmount(Double d10) {
            this.totalPayableAmount = d10;
        }

        public void setUnifiedOffer(boolean z10) {
            this.isUnifiedOffer = z10;
        }

        public void setUnifiedOfferObject(UnifiedOfferBody unifiedOfferBody) {
            this.unifiedOfferObject = unifiedOfferBody;
        }

        public void setVerificationCode(String str) {
            this.verificationCode = str;
        }
    }

    public Body getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public void setHead(Head head) {
        this.head = head;
    }
}
