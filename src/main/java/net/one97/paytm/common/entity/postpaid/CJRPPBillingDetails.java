package net.one97.paytm.common.entity.postpaid;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR \u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "billStartDate", "", "getBillStartDate", "()Ljava/lang/String;", "setBillStartDate", "(Ljava/lang/String;)V", "billEndDate", "getBillEndDate", "setBillEndDate", "cutOffDate", "getCutOffDate", "setCutOffDate", "billTotalAmount", "", "getBillTotalAmount", "()Ljava/lang/Double;", "setBillTotalAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "billDate", "getBillDate", "setBillDate", "billDueInfo", "Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDueInfo;", "getBillDueInfo", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDueInfo;", "setBillDueInfo", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDueInfo;)V", "billingMessage", "Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingMessage;", "getBillingMessage", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingMessage;", "setBillingMessage", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingMessage;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPPBillingDetails extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("billDate")
    private String billDate;

    @SerializedName("billDueInfo")
    private CJRPPBillingDueInfo billDueInfo;

    @SerializedName("billEndDate")
    private String billEndDate;

    @SerializedName("billStartDate")
    private String billStartDate;

    @SerializedName("billTotalAmount")
    private Double billTotalAmount;

    @SerializedName("billingMessage")
    private CJRPPBillingMessage billingMessage;

    @SerializedName("cutOffDate")
    private String cutOffDate;

    public final String getBillDate() {
        return this.billDate;
    }

    public final CJRPPBillingDueInfo getBillDueInfo() {
        return this.billDueInfo;
    }

    public final String getBillEndDate() {
        return this.billEndDate;
    }

    public final String getBillStartDate() {
        return this.billStartDate;
    }

    public final Double getBillTotalAmount() {
        return this.billTotalAmount;
    }

    public final CJRPPBillingMessage getBillingMessage() {
        return this.billingMessage;
    }

    public final String getCutOffDate() {
        return this.cutOffDate;
    }

    public final void setBillDate(String str) {
        this.billDate = str;
    }

    public final void setBillDueInfo(CJRPPBillingDueInfo cJRPPBillingDueInfo) {
        this.billDueInfo = cJRPPBillingDueInfo;
    }

    public final void setBillEndDate(String str) {
        this.billEndDate = str;
    }

    public final void setBillStartDate(String str) {
        this.billStartDate = str;
    }

    public final void setBillTotalAmount(Double d10) {
        this.billTotalAmount = d10;
    }

    public final void setBillingMessage(CJRPPBillingMessage cJRPPBillingMessage) {
        this.billingMessage = cJRPPBillingMessage;
    }

    public final void setCutOffDate(String str) {
        this.cutOffDate = str;
    }
}
