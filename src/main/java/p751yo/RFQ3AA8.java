package p751yo;

import Oa.zP.COsHXoE;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011J\u0088\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b.\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b/\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b0\u0010\u0011R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b1\u0010\u0011R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b2\u0010\u0011¨\u00063"}, d2 = {"Lyo/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "paymentMode", "senderAccRefId", "senderAccountType", "paymentFlow", "receiverIdType", "receiverIdValue", "txnTime", "errorCode", "txnAmount", "txnStatus", HicDZW.KEY_TXN_CATEGORY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lyo/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPaymentMode", "getSenderAccRefId", "getSenderAccountType", "getPaymentFlow", "getReceiverIdType", "getReceiverIdValue", "getTxnTime", "getErrorCode", "getTxnAmount", "getTxnStatus", "getTxnCategory", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RFQ3AA8 extends IJRPaytmDataModel {

    @SerializedName("errorCode")
    private final String errorCode;

    @SerializedName("paymentFlow")
    private final String paymentFlow;

    @SerializedName("paymentMode")
    private final String paymentMode;

    @SerializedName("receiverIdType")
    private final String receiverIdType;

    @SerializedName("receiverIdValue")
    private final String receiverIdValue;

    @SerializedName("senderAccRefId")
    private final String senderAccRefId;

    @SerializedName("senderAccountType")
    private final String senderAccountType;

    @SerializedName("txnAmount")
    private final String txnAmount;

    @SerializedName(HicDZW.KEY_TXN_CATEGORY)
    private final String txnCategory;

    @SerializedName("txnStatus")
    private final String txnStatus;

    @SerializedName("txnTime")
    private final String txnTime;

    public RFQ3AA8(String paymentMode, String str, String str2, String paymentFlow, String receiverIdType, String str3, String txnTime, String str4, String str5, String txnStatus, String txnCategory) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(receiverIdType, "receiverIdType");
        Intrinsics.checkNotNullParameter(txnTime, "txnTime");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(txnCategory, "txnCategory");
        this.paymentMode = paymentMode;
        this.senderAccRefId = str;
        this.senderAccountType = str2;
        this.paymentFlow = paymentFlow;
        this.receiverIdType = receiverIdType;
        this.receiverIdValue = str3;
        this.txnTime = txnTime;
        this.errorCode = str4;
        this.txnAmount = str5;
        this.txnStatus = txnStatus;
        this.txnCategory = txnCategory;
    }

    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rfq3aa8.paymentMode;
        }
        if ((i10 & 2) != 0) {
            str2 = rfq3aa8.senderAccRefId;
        }
        if ((i10 & 4) != 0) {
            str3 = rfq3aa8.senderAccountType;
        }
        if ((i10 & 8) != 0) {
            str4 = rfq3aa8.paymentFlow;
        }
        if ((i10 & 16) != 0) {
            str5 = rfq3aa8.receiverIdType;
        }
        if ((i10 & 32) != 0) {
            str6 = rfq3aa8.receiverIdValue;
        }
        if ((i10 & 64) != 0) {
            str7 = rfq3aa8.txnTime;
        }
        if ((i10 & 128) != 0) {
            str8 = rfq3aa8.errorCode;
        }
        if ((i10 & 256) != 0) {
            str9 = rfq3aa8.txnAmount;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = rfq3aa8.txnStatus;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str11 = rfq3aa8.txnCategory;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return rfq3aa8.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTxnCategory() {
        return this.txnCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSenderAccRefId() {
        return this.senderAccRefId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderAccountType() {
        return this.senderAccountType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentFlow() {
        return this.paymentFlow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReceiverIdType() {
        return this.receiverIdType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReceiverIdValue() {
        return this.receiverIdValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnTime() {
        return this.txnTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTxnAmount() {
        return this.txnAmount;
    }

    public final RFQ3AA8 copy(String paymentMode, String senderAccRefId, String senderAccountType, String paymentFlow, String receiverIdType, String receiverIdValue, String txnTime, String errorCode, String txnAmount, String txnStatus, String txnCategory) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(receiverIdType, "receiverIdType");
        Intrinsics.checkNotNullParameter(txnTime, "txnTime");
        Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
        Intrinsics.checkNotNullParameter(txnCategory, "txnCategory");
        return new RFQ3AA8(paymentMode, senderAccRefId, senderAccountType, paymentFlow, receiverIdType, receiverIdValue, txnTime, errorCode, txnAmount, txnStatus, txnCategory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) other;
        return Intrinsics.areEqual(this.paymentMode, rfq3aa8.paymentMode) && Intrinsics.areEqual(this.senderAccRefId, rfq3aa8.senderAccRefId) && Intrinsics.areEqual(this.senderAccountType, rfq3aa8.senderAccountType) && Intrinsics.areEqual(this.paymentFlow, rfq3aa8.paymentFlow) && Intrinsics.areEqual(this.receiverIdType, rfq3aa8.receiverIdType) && Intrinsics.areEqual(this.receiverIdValue, rfq3aa8.receiverIdValue) && Intrinsics.areEqual(this.txnTime, rfq3aa8.txnTime) && Intrinsics.areEqual(this.errorCode, rfq3aa8.errorCode) && Intrinsics.areEqual(this.txnAmount, rfq3aa8.txnAmount) && Intrinsics.areEqual(this.txnStatus, rfq3aa8.txnStatus) && Intrinsics.areEqual(this.txnCategory, rfq3aa8.txnCategory);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getPaymentFlow() {
        return this.paymentFlow;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getReceiverIdType() {
        return this.receiverIdType;
    }

    public final String getReceiverIdValue() {
        return this.receiverIdValue;
    }

    public final String getSenderAccRefId() {
        return this.senderAccRefId;
    }

    public final String getSenderAccountType() {
        return this.senderAccountType;
    }

    public final String getTxnAmount() {
        return this.txnAmount;
    }

    public final String getTxnCategory() {
        return this.txnCategory;
    }

    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final String getTxnTime() {
        return this.txnTime;
    }

    public int hashCode() {
        int iHashCode = this.paymentMode.hashCode() * 31;
        String str = this.senderAccRefId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.senderAccountType;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.paymentFlow.hashCode()) * 31) + this.receiverIdType.hashCode()) * 31;
        String str3 = this.receiverIdValue;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.txnTime.hashCode()) * 31;
        String str4 = this.errorCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.txnAmount;
        return ((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.txnStatus.hashCode()) * 31) + this.txnCategory.hashCode();
    }

    public String toString() {
        return "LastTxnDetailModel(paymentMode=" + this.paymentMode + ", senderAccRefId=" + this.senderAccRefId + ", senderAccountType=" + this.senderAccountType + ", paymentFlow=" + this.paymentFlow + ", receiverIdType=" + this.receiverIdType + COsHXoE.HRhbhMXEjGNj + this.receiverIdValue + ", txnTime=" + this.txnTime + ", errorCode=" + this.errorCode + ", txnAmount=" + this.txnAmount + ", txnStatus=" + this.txnStatus + ", txnCategory=" + this.txnCategory + ")";
    }
}
