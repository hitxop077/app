package net.one97.paytm.recharge.model.imps;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import easypay.manager.Constants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R \u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R \u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R \u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R \u0010 \u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R \u0010#\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u0010R \u0010&\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R*\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R*\u00102\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R \u00105\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u000e\"\u0004\b7\u0010\u0010R \u00108\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u000e\"\u0004\b:\u0010\u0010R \u0010;\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u000e\"\u0004\b=\u0010\u0010¨\u0006>"}, d2 = {"Lnet/one97/paytm/recharge/model/imps/CJRRefundAllocatedInfoV8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "selectedIndex", "", "getSelectedIndex", "()Ljava/lang/Integer;", "setSelectedIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "destinationText", "", "getDestinationText", "()Ljava/lang/String;", "setDestinationText", "(Ljava/lang/String;)V", "destinationSubText", "getDestinationSubText", "setDestinationSubText", "source_text", "getSource_text", "setSource_text", "targetPayMethod", "getTargetPayMethod", "setTargetPayMethod", SDKConstants.PAY_METHOD, "getPayMethod", "setPayMethod", "maskedAccountNo", "getMaskedAccountNo", "setMaskedAccountNo", Constants.EVENTS_BANK_NAME, "getBankName", "setBankName", "assetId", "getAssetId", "setAssetId", "holderName", "getHolderName", "setHolderName", "amount", "Ljava/util/HashMap;", "getAmount", "()Ljava/util/HashMap;", "setAmount", "(Ljava/util/HashMap;)V", "maxRefundTime", "getMaxRefundTime", "setMaxRefundTime", "custom_texts", "getCustom_texts", "setCustom_texts", "mAccountId", "getMAccountId", "setMAccountId", "bankImageUrl", "getBankImageUrl", "setBankImageUrl", "status", "getStatus", "setStatus", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRefundAllocatedInfoV8 extends IJRPaytmDataModel {

    @SerializedName("assetId")
    private String assetId;

    @SerializedName("iconImageUrl")
    private String bankImageUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("destinationSubText")
    private String destinationSubText;

    @SerializedName("destinationText")
    private String destinationText;

    @SerializedName("holderName")
    private String holderName;

    @SerializedName("accountId")
    private String mAccountId;

    @SerializedName("maskedAccountNo")
    private String maskedAccountNo;

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName("selectedIndex")
    private Integer selectedIndex;

    @SerializedName("source_text")
    private String source_text;

    @SerializedName("status")
    private String status;

    @SerializedName("targetPayMethod")
    private String targetPayMethod;

    @SerializedName("amount")
    private HashMap<String, String> amount = new HashMap<>();

    @SerializedName("maxRefundTime")
    private HashMap<String, String> maxRefundTime = new HashMap<>();

    @SerializedName("custom_texts")
    private HashMap<String, String> custom_texts = new HashMap<>();

    public final HashMap<String, String> getAmount() {
        return this.amount;
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getBankImageUrl() {
        return this.bankImageUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final HashMap<String, String> getCustom_texts() {
        return this.custom_texts;
    }

    public final String getDestinationSubText() {
        return this.destinationSubText;
    }

    public final String getDestinationText() {
        return this.destinationText;
    }

    public final String getHolderName() {
        return this.holderName;
    }

    public final String getMAccountId() {
        return this.mAccountId;
    }

    public final String getMaskedAccountNo() {
        return this.maskedAccountNo;
    }

    public final HashMap<String, String> getMaxRefundTime() {
        return this.maxRefundTime;
    }

    public final String getPayMethod() {
        return this.payMethod;
    }

    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    public final String getSource_text() {
        return this.source_text;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTargetPayMethod() {
        return this.targetPayMethod;
    }

    public final void setAmount(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.amount = map;
    }

    public final void setAssetId(String str) {
        this.assetId = str;
    }

    public final void setBankImageUrl(String str) {
        this.bankImageUrl = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCustom_texts(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.custom_texts = map;
    }

    public final void setDestinationSubText(String str) {
        this.destinationSubText = str;
    }

    public final void setDestinationText(String str) {
        this.destinationText = str;
    }

    public final void setHolderName(String str) {
        this.holderName = str;
    }

    public final void setMAccountId(String str) {
        this.mAccountId = str;
    }

    public final void setMaskedAccountNo(String str) {
        this.maskedAccountNo = str;
    }

    public final void setMaxRefundTime(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.maxRefundTime = map;
    }

    public final void setPayMethod(String str) {
        this.payMethod = str;
    }

    public final void setSelectedIndex(Integer num) {
        this.selectedIndex = num;
    }

    public final void setSource_text(String str) {
        this.source_text = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setTargetPayMethod(String str) {
        this.targetPayMethod = str;
    }
}
