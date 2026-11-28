package net.one97.paytm.nativesdk.app;

import android.text.SpannableString;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.UPISubPayModeConvFee;
import net.one97.paytm.nativesdk.orflow.promo.model.CJRPromoData;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface PaytmSDKRequestClient {

    /* JADX INFO: compiled from: Obfuscated */
    public static class ApiResponseError extends BaseDataModel {

        @SerializedName("closePgWithoutError")
        private boolean closePgWithoutError;

        @SerializedName("errorMsg")
        private String errorMsg;

        @SerializedName("errorTitle")
        private String errorTitle;

        @SerializedName("shouldClosePG")
        private boolean shouldClosePG;

        @SerializedName("statusCode")
        private int statusCode;

        public String getErrorMsg() {
            return this.errorMsg;
        }

        public String getErrorTitle() {
            return this.errorTitle;
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public boolean isClosePgWithoutError() {
            return this.closePgWithoutError;
        }

        public boolean isShouldClosePG() {
            return this.shouldClosePG;
        }

        public void setClosePgWithoutError(boolean z10) {
            this.closePgWithoutError = z10;
        }

        public void setErrorMsg(String str) {
            this.errorMsg = str;
        }

        public void setErrorTitle(String str) {
            this.errorTitle = str;
        }

        public void setShouldClosePG(boolean z10) {
            this.shouldClosePG = z10;
        }

        public void setStatusCode(int i10) {
            this.statusCode = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ApplyAnotherOfferListener {
        void onError(ApiResponseError apiResponseError);

        void onSuccess();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class CallbackData {

        @SerializedName("additionalInfo")
        private JSONObject additionalInfo;
        private JSONObject emiOffers;
        private Double fta;
        private JSONObject offerBody;
        private ArrayList<PaymentIntent> paymentIntents;
        private double rcf;
        private String unifiedOffersToken;

        public JSONObject getAdditionalInfo() {
            return this.additionalInfo;
        }

        public JSONObject getEmiOffers() {
            return this.emiOffers;
        }

        public Double getFta() {
            return this.fta;
        }

        public JSONObject getOfferBody() {
            return this.offerBody;
        }

        public ArrayList<PaymentIntent> getPaymentIntents() {
            return this.paymentIntents;
        }

        public double getRcf() {
            return this.rcf;
        }

        public String getUnifiedOffersToken() {
            return this.unifiedOffersToken;
        }

        public void setAdditionalInfo(JSONObject jSONObject) {
            this.additionalInfo = jSONObject;
        }

        public void setEmiOffers(JSONObject jSONObject) {
            this.emiOffers = jSONObject;
        }

        public void setFta(Double d10) {
            this.fta = d10;
        }

        public void setOfferBody(JSONObject jSONObject) {
            this.offerBody = jSONObject;
        }

        public void setPaymentIntents(ArrayList<PaymentIntent> arrayList) {
            this.paymentIntents = arrayList;
        }

        public void setRcf(double d10) {
            this.rcf = d10;
        }

        public void setUnifiedOffersToken(String str) {
            this.unifiedOffersToken = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class CheckoutResponseData {
        private CreateOrderResponse createOrderResponse;

        public CreateOrderResponse getCreateOrderResponse() {
            return this.createOrderResponse;
        }

        public void setCreateOrderResponse(CreateOrderResponse createOrderResponse) {
            this.createOrderResponse = createOrderResponse;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnCheckoutResponse {
        void onCheckoutError(ApiResponseError apiResponseError);

        void onCheckoutSuccess(CheckoutResponseData checkoutResponseData);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnVerifyResponse {
        void onVerifyError(ApiResponseError apiResponseError);

        void onVerifySuccess(VerifyResponseData verifyResponseData);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface OtherPayOptionsListener {
        void onError(ApiResponseError apiResponseError);

        void setFetchPayOptionsResponse(CJPayMethodResponse cJPayMethodResponse, double d10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ShowOrderInfoFragment {
        void showFragment(RFQ3AA8 rfq3aa8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VerifyResponseData {
        private ConvFeeResponse convFeeResponse;
        private Double effectivePromoDeduction;
        private Double effectivePromoSaving;
        private List<CJRPromoData> freebieItems;
        private Boolean is8DigitBin;
        private String mid;
        private String offerText;
        private double paytmCashBack;
        private double paytmDiscount;
        private String promoCode;
        private Object promoContext;
        private Object savings;
        private int status;
        private JSONObject unifiedOffer;
        private String unifiedOffersToken;
        private Object verifyModel;

        public VerifyResponseData() {
            Double dValueOf = Double.valueOf(0.0d);
            this.effectivePromoDeduction = dValueOf;
            this.effectivePromoSaving = dValueOf;
        }

        public ConvFeeResponse getConvFeeResponse() {
            return this.convFeeResponse;
        }

        public Double getEffectivePromoDeduction() {
            return this.effectivePromoDeduction;
        }

        public Double getEffectivePromoSaving() {
            return this.effectivePromoSaving;
        }

        public List<CJRPromoData> getFreebieItems() {
            return this.freebieItems;
        }

        public Boolean getIs8DigitBin() {
            return this.is8DigitBin;
        }

        public String getMid() {
            return this.mid;
        }

        public String getOfferText() {
            return this.offerText;
        }

        public double getPaytmCashBack() {
            return this.paytmCashBack;
        }

        public double getPaytmDiscount() {
            return this.paytmDiscount;
        }

        public String getPromoCode() {
            return this.promoCode;
        }

        public Object getPromoContext() {
            return this.promoContext;
        }

        public Object getSavings() {
            return this.savings;
        }

        public int getStatus() {
            return this.status;
        }

        public JSONObject getUnifiedOffer() {
            return this.unifiedOffer;
        }

        public String getUnifiedOffersToken() {
            return this.unifiedOffersToken;
        }

        public Object getVerifyModel() {
            return this.verifyModel;
        }

        public void setConvFeeResponse(ConvFeeResponse convFeeResponse) {
            this.convFeeResponse = convFeeResponse;
        }

        public void setEffectivePromoDeduction(Double d10) {
            this.effectivePromoDeduction = d10;
        }

        public void setEffectivePromoSaving(Double d10) {
            this.effectivePromoSaving = d10;
        }

        public void setFreebieItems(List<CJRPromoData> list) {
            this.freebieItems = list;
        }

        public void setIs8DigitBin(Boolean bool) {
            this.is8DigitBin = bool;
        }

        public void setMid(String str) {
            this.mid = str;
        }

        public void setOfferText(String str) {
            this.offerText = str;
        }

        public void setPaytmCashBack(double d10) {
            this.paytmCashBack = d10;
        }

        public void setPaytmDiscount(double d10) {
            this.paytmDiscount = d10;
        }

        public void setPromoCode(String str) {
            this.promoCode = str;
        }

        public void setPromoContext(Object obj) {
            this.promoContext = obj;
        }

        public void setSavings(Object obj) {
            this.savings = obj;
        }

        public void setStatus(int i10) {
            this.status = i10;
        }

        public void setUnifiedOffer(JSONObject jSONObject) {
            this.unifiedOffer = jSONObject;
        }

        public void setUnifiedOffersToken(String str) {
            this.unifiedOffersToken = str;
        }

        public void setVerifyModel(Object obj) {
            this.verifyModel = obj;
        }
    }

    void applyAnotherOffer(ApplyAnotherOfferListener applyAnotherOfferListener);

    void createOrderInfoFragment(ShowOrderInfoFragment showOrderInfoFragment, Object obj);

    void doCheckout(CallbackData callbackData, OnCheckoutResponse onCheckoutResponse);

    boolean isConvFeeEnabled();

    void onOtherPayModeSelected(boolean z10, OtherPayOptionsListener otherPayOptionsListener);

    void verifyCart(CallbackData callbackData, OnVerifyResponse onVerifyResponse);

    /* JADX INFO: compiled from: Obfuscated */
    public static class ConvFeeResponse extends BaseDataModel {

        @SerializedName("aggregatePGConvFee")
        private String aggregatePGConvFee;

        @SerializedName("convFeeLabel")
        private String convFeeLabel;

        @SerializedName("convenienceFeeText")
        private String convenienceFeeText;

        @SerializedName("feePercent")
        private String feePercent;

        @SerializedName("offerMsg")
        private String offerMsg;

        @SerializedName("payText")
        private SpannableString payText;

        @SerializedName("paymentBreakupMap")
        private HashMap<String, String> paymentBreakupMap;

        @SerializedName("platFormFeeText")
        private String platFormFeeText;

        @SerializedName("spannableConvFeeText")
        private SpannableString spannableConvFeeText;

        @SerializedName("totalAmtExConvFee")
        private String totalAmtExConvFee;

        @SerializedName("totalAmtIncConvFee")
        private String totalAmtIncConvFee;
        private UPISubPayModeConvFee upiSubPayModeConvFee;

        public String getAggregatePGConvFee() {
            return this.aggregatePGConvFee;
        }

        public String getConvFeeLabel() {
            return this.convFeeLabel;
        }

        public String getConvenienceFeeText() {
            return this.convenienceFeeText;
        }

        public String getFeePercent() {
            return this.feePercent;
        }

        public String getOfferMsg() {
            return this.offerMsg;
        }

        public SpannableString getPayText() {
            return this.payText;
        }

        public HashMap<String, String> getPaymentBreakupMap() {
            return this.paymentBreakupMap;
        }

        public String getPlatFormFeeText() {
            return this.platFormFeeText;
        }

        public SpannableString getSpannableConvFeeText() {
            return this.spannableConvFeeText;
        }

        public String getTotalAmtExConvFee() {
            return this.totalAmtExConvFee;
        }

        public String getTotalAmtIncConvFee() {
            return this.totalAmtIncConvFee;
        }

        public UPISubPayModeConvFee getUpiConvFeeSubMode() {
            return this.upiSubPayModeConvFee;
        }

        public void setAggregatePGConvFee(String str) {
            this.aggregatePGConvFee = str;
        }

        public void setConvFeeLabel(String str) {
            this.convFeeLabel = str;
        }

        public void setConvenienceFeeText(String str) {
            this.convenienceFeeText = str;
        }

        public void setFeePercent(String str) {
            this.feePercent = str;
        }

        public void setOfferMsg(String str) {
            this.offerMsg = str;
        }

        public void setPayText(SpannableString spannableString) {
            this.payText = spannableString;
        }

        public void setPaymentBreakupMap(HashMap<String, String> map) {
            this.paymentBreakupMap = map;
        }

        public void setPlatFormFeeText(String str) {
            this.platFormFeeText = str;
        }

        public void setSpannableConvFeeText(SpannableString spannableString) {
            this.spannableConvFeeText = spannableString;
        }

        public void setTotalAmtExConvFee(String str) {
            this.totalAmtExConvFee = str;
        }

        public void setTotalAmtIncConvFee(String str) {
            this.totalAmtIncConvFee = str;
        }

        public void setUpiConvFeeSubMode(UPISubPayModeConvFee uPISubPayModeConvFee) {
            this.upiSubPayModeConvFee = uPISubPayModeConvFee;
        }

        @Deprecated
        public void setConvFeeText(String str) {
        }
    }
}
