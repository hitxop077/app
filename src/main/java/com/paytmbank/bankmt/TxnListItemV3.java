package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: com.paytmbank.bankmt.H8UuVVi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0005\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b#\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u001e\u001a\u0004\b3\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010\u001e\u001a\u0004\b7\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010$\u001a\u0004\b9\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b \u0010<R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b\u001d\u0010<¨\u0006>"}, d2 = {"Lcom/paytmbank/bankmt/H8UuVVi;", "", "", CJRWWalletKYCDetailsKeys.SSO_ID, "", "isLimitPending", "cashbackTxnId", "mId", "txnType", "merchantOrderId", "message", "extendInfo", "pgRefundId", "pgTxnId", "txnGuid", "txnErrorCode", "txnCreateTimeStamp", "", "txnAmount", "status", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "getSsoId", "aXYSYCVY", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "eLbhX59K", "Ljava/lang/Object;", "getCashbackTxnId", "()Ljava/lang/Object;", "zDWsfFRp", "getMId", "ivfTYNl", "osx7Pl0E", "getMerchantOrderId", "dUI84", "getMessage", "oZ7qYn", "getExtendInfo", "rjljd6i", "getPgRefundId", "zPJpxWz", "getPgTxnId", "qLLw0g", "getTxnGuid", "q1ORKN", "getTxnErrorCode", "uTIfLNK0", "getTxnCreateTimeStamp", "uYRSwDm", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "yxejkub", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TxnListItemV3 {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("isLimitPending")
    private final Boolean isLimitPending;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata and from toString */
    @SerializedName("message")
    private final String message;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("cashbackTxnId")
    private final Object cashbackTxnId;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName(CJRWWalletKYCDetailsKeys.SSO_ID)
    private final String ssoId;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata and from toString */
    @SerializedName("txnType")
    private final String txnType;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata and from toString */
    @SerializedName("extendInfo")
    private final Object extendInfo;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata and from toString */
    @SerializedName("merchantOrderId")
    private final String merchantOrderId;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata and from toString */
    @SerializedName("txnErrorCode")
    private final String txnErrorCode;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata and from toString */
    @SerializedName("txnGuid")
    private final String txnGuid;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata and from toString */
    @SerializedName("pgRefundId")
    private final String pgRefundId;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata and from toString */
    @SerializedName("txnCreateTimeStamp")
    private final Object txnCreateTimeStamp;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata and from toString */
    @SerializedName("txnAmount")
    private final Integer txnAmount;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata and from toString */
    @SerializedName("status")
    private final Integer status;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName("mId")
    private final String mId;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata and from toString */
    @SerializedName("pgTxnId")
    private final String pgTxnId;

    public TxnListItemV3() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final Integer getTxnAmount() {
        return this.txnAmount;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TxnListItemV3)) {
            return false;
        }
        TxnListItemV3 txnListItemV3 = (TxnListItemV3) other;
        return Intrinsics.areEqual(this.ssoId, txnListItemV3.ssoId) && Intrinsics.areEqual(this.isLimitPending, txnListItemV3.isLimitPending) && Intrinsics.areEqual(this.cashbackTxnId, txnListItemV3.cashbackTxnId) && Intrinsics.areEqual(this.mId, txnListItemV3.mId) && Intrinsics.areEqual(this.txnType, txnListItemV3.txnType) && Intrinsics.areEqual(this.merchantOrderId, txnListItemV3.merchantOrderId) && Intrinsics.areEqual(this.message, txnListItemV3.message) && Intrinsics.areEqual(this.extendInfo, txnListItemV3.extendInfo) && Intrinsics.areEqual(this.pgRefundId, txnListItemV3.pgRefundId) && Intrinsics.areEqual(this.pgTxnId, txnListItemV3.pgTxnId) && Intrinsics.areEqual(this.txnGuid, txnListItemV3.txnGuid) && Intrinsics.areEqual(this.txnErrorCode, txnListItemV3.txnErrorCode) && Intrinsics.areEqual(this.txnCreateTimeStamp, txnListItemV3.txnCreateTimeStamp) && Intrinsics.areEqual(this.txnAmount, txnListItemV3.txnAmount) && Intrinsics.areEqual(this.status, txnListItemV3.status);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.ssoId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isLimitPending;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Object obj = this.cashbackTxnId;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.mId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.txnType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.merchantOrderId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.message;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj2 = this.extendInfo;
        int iHashCode8 = (iHashCode7 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str6 = this.pgRefundId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pgTxnId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnGuid;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.txnErrorCode;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Object obj3 = this.txnCreateTimeStamp;
        int iHashCode13 = (iHashCode12 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Integer num = this.txnAmount;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.status;
        return iHashCode14 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "TxnListItemV3(ssoId=" + this.ssoId + ", isLimitPending=" + this.isLimitPending + ", cashbackTxnId=" + this.cashbackTxnId + ", mId=" + this.mId + ", txnType=" + this.txnType + ", merchantOrderId=" + this.merchantOrderId + ", message=" + this.message + ", extendInfo=" + this.extendInfo + ", pgRefundId=" + this.pgRefundId + ", pgTxnId=" + this.pgTxnId + ", txnGuid=" + this.txnGuid + ", txnErrorCode=" + this.txnErrorCode + ", txnCreateTimeStamp=" + this.txnCreateTimeStamp + ", txnAmount=" + this.txnAmount + ", status=" + this.status + ")";
    }

    public TxnListItemV3(String str, Boolean bool, Object obj, String str2, String str3, String str4, String str5, Object obj2, String str6, String str7, String str8, String str9, Object obj3, Integer num, Integer num2) {
        this.ssoId = str;
        this.isLimitPending = bool;
        this.cashbackTxnId = obj;
        this.mId = str2;
        this.txnType = str3;
        this.merchantOrderId = str4;
        this.message = str5;
        this.extendInfo = obj2;
        this.pgRefundId = str6;
        this.pgTxnId = str7;
        this.txnGuid = str8;
        this.txnErrorCode = str9;
        this.txnCreateTimeStamp = obj3;
        this.txnAmount = num;
        this.status = num2;
    }

    public /* synthetic */ TxnListItemV3(String str, Boolean bool, Object obj, String str2, String str3, String str4, String str5, Object obj2, String str6, String str7, String str8, String str9, Object obj3, Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : obj, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : obj2, (i10 & 256) != 0 ? null : str6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str9, (i10 & 4096) != 0 ? null : obj3, (i10 & 8192) != 0 ? null : num, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : num2);
    }
}
