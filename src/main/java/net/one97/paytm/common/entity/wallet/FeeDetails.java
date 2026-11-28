package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FeeDetails extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("allowedFreeLimit")
    private String allowedFreeLimit;

    @SerializedName("cardHash")
    private String cardHash;

    @SerializedName("cardIndexNo")
    private String cardIndexNo;

    @SerializedName("consumedLimit")
    private String consumedLimit;

    @SerializedName("displayMsg")
    private String displayMsg;

    @SerializedName("feeAmount")
    private String feeAmount;

    @SerializedName("feeApplied")
    private boolean feeApplied;

    @SerializedName("feeDetailsBreakupList")
    private ArrayList<FeeDetailsBreakupList> feeDetailsBreakupList;

    @SerializedName("feePercent")
    private String feePercent;

    @SerializedName("msg")
    private String msg;

    @SerializedName("offerMsg")
    private String offerMsg;

    @SerializedName("orderAmount")
    private String orderAmount;

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName(SDKConstants.KEY_PAYABLE_AMOUNT)
    private String payableAmount;

    @SerializedName("rejectMsg")
    private String rejectMsg;

    public String getAllowedFreeLimit() {
        return this.allowedFreeLimit;
    }

    public String getCardHash() {
        return this.cardHash;
    }

    public String getCardIndexNo() {
        return this.cardIndexNo;
    }

    public String getConsumedLimit() {
        return this.consumedLimit;
    }

    public String getDisplayMsg() {
        return this.displayMsg;
    }

    public String getFeeAmount() {
        return this.feeAmount;
    }

    public ArrayList<FeeDetailsBreakupList> getFeeDetailsBreakupList() {
        return this.feeDetailsBreakupList;
    }

    public String getFeePercent() {
        return this.feePercent;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOfferMsg() {
        return this.offerMsg;
    }

    public String getOrderAmount() {
        return this.orderAmount;
    }

    public String getPayMethod() {
        return this.payMethod;
    }

    public String getPayableAmount() {
        return this.payableAmount;
    }

    public String getRejectMsg() {
        return this.rejectMsg;
    }

    public boolean isFeeApplied() {
        return this.feeApplied;
    }

    public void setAllowedFreeLimit(String str) {
        this.allowedFreeLimit = str;
    }

    public void setCardHash(String str) {
        this.cardHash = str;
    }

    public void setCardIndexNo(String str) {
        this.cardIndexNo = str;
    }

    public void setConsumedLimit(String str) {
        this.consumedLimit = str;
    }

    public void setDisplayMsg(String str) {
        this.displayMsg = str;
    }

    public void setFeeAmount(String str) {
        this.feeAmount = str;
    }

    public void setFeeApplied(boolean z10) {
        this.feeApplied = z10;
    }

    public void setFeeDetailsBreakupList(ArrayList<FeeDetailsBreakupList> arrayList) {
        this.feeDetailsBreakupList = arrayList;
    }

    public void setFeePercent(String str) {
        this.feePercent = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOfferMsg(String str) {
        this.offerMsg = str;
    }

    public void setOrderAmount(String str) {
        this.orderAmount = str;
    }

    public void setPayMethod(String str) {
        this.payMethod = str;
    }

    public void setPayableAmount(String str) {
        this.payableAmount = str;
    }

    public void setRejectMsg(String str) {
        this.rejectMsg = str;
    }
}
