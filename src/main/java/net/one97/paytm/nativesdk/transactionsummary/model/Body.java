package net.one97.paytm.nativesdk.transactionsummary.model;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0011HÆ\u0003J\u009c\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00069"}, d2 = {"Lnet/one97/paytm/nativesdk/transactionsummary/model/Body;", "", "lastOrderCreationDate", "", "lastOrderId", "lastOrderStatus", "lastOrderAmount", "orderId", "payMode", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/transactionsummary/model/ResultInfo;", "status", "merchantName", SDKConstants.SUBS_ID, "", "respMsg", "subsPaymentInstDetails", "Lnet/one97/paytm/nativesdk/transactionsummary/model/SubsPaymentInstDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/transactionsummary/model/ResultInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lnet/one97/paytm/nativesdk/transactionsummary/model/SubsPaymentInstDetails;)V", "getLastOrderCreationDate", "()Ljava/lang/String;", "getLastOrderId", "getLastOrderStatus", "getLastOrderAmount", "getOrderId", "getPayMode", "getResultInfo", "()Lnet/one97/paytm/nativesdk/transactionsummary/model/ResultInfo;", "getStatus", "getMerchantName", "getSubsId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRespMsg", "getSubsPaymentInstDetails", "()Lnet/one97/paytm/nativesdk/transactionsummary/model/SubsPaymentInstDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/transactionsummary/model/ResultInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lnet/one97/paytm/nativesdk/transactionsummary/model/SubsPaymentInstDetails;)Lnet/one97/paytm/nativesdk/transactionsummary/model/Body;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body {
    public static final int $stable = 0;
    private final String lastOrderAmount;
    private final String lastOrderCreationDate;
    private final String lastOrderId;
    private final String lastOrderStatus;
    private final String merchantName;
    private final String orderId;
    private final String payMode;
    private final String respMsg;
    private final ResultInfo resultInfo;
    private final String status;
    private final Long subsId;
    private final SubsPaymentInstDetails subsPaymentInstDetails;

    public Body(String str, String str2, String str3, String str4, String str5, String str6, ResultInfo resultInfo, String str7, String str8, Long l10, String str9, SubsPaymentInstDetails subsPaymentInstDetails) {
        Intrinsics.checkNotNullParameter(subsPaymentInstDetails, "subsPaymentInstDetails");
        this.lastOrderCreationDate = str;
        this.lastOrderId = str2;
        this.lastOrderStatus = str3;
        this.lastOrderAmount = str4;
        this.orderId = str5;
        this.payMode = str6;
        this.resultInfo = resultInfo;
        this.status = str7;
        this.merchantName = str8;
        this.subsId = l10;
        this.respMsg = str9;
        this.subsPaymentInstDetails = subsPaymentInstDetails;
    }

    public static /* synthetic */ Body copy$default(Body body, String str, String str2, String str3, String str4, String str5, String str6, ResultInfo resultInfo, String str7, String str8, Long l10, String str9, SubsPaymentInstDetails subsPaymentInstDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = body.lastOrderCreationDate;
        }
        if ((i10 & 2) != 0) {
            str2 = body.lastOrderId;
        }
        if ((i10 & 4) != 0) {
            str3 = body.lastOrderStatus;
        }
        if ((i10 & 8) != 0) {
            str4 = body.lastOrderAmount;
        }
        if ((i10 & 16) != 0) {
            str5 = body.orderId;
        }
        if ((i10 & 32) != 0) {
            str6 = body.payMode;
        }
        if ((i10 & 64) != 0) {
            resultInfo = body.resultInfo;
        }
        if ((i10 & 128) != 0) {
            str7 = body.status;
        }
        if ((i10 & 256) != 0) {
            str8 = body.merchantName;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            l10 = body.subsId;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str9 = body.respMsg;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            subsPaymentInstDetails = body.subsPaymentInstDetails;
        }
        String str10 = str9;
        SubsPaymentInstDetails subsPaymentInstDetails2 = subsPaymentInstDetails;
        String str11 = str8;
        Long l11 = l10;
        ResultInfo resultInfo2 = resultInfo;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        return body.copy(str, str2, str3, str4, str13, str14, resultInfo2, str12, str11, l11, str10, subsPaymentInstDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLastOrderCreationDate() {
        return this.lastOrderCreationDate;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getSubsId() {
        return this.subsId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRespMsg() {
        return this.respMsg;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final SubsPaymentInstDetails getSubsPaymentInstDetails() {
        return this.subsPaymentInstDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastOrderId() {
        return this.lastOrderId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastOrderStatus() {
        return this.lastOrderStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastOrderAmount() {
        return this.lastOrderAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayMode() {
        return this.payMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    public final Body copy(String lastOrderCreationDate, String lastOrderId, String lastOrderStatus, String lastOrderAmount, String orderId, String payMode, ResultInfo resultInfo, String status, String merchantName, Long subsId, String respMsg, SubsPaymentInstDetails subsPaymentInstDetails) {
        Intrinsics.checkNotNullParameter(subsPaymentInstDetails, "subsPaymentInstDetails");
        return new Body(lastOrderCreationDate, lastOrderId, lastOrderStatus, lastOrderAmount, orderId, payMode, resultInfo, status, merchantName, subsId, respMsg, subsPaymentInstDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.lastOrderCreationDate, body.lastOrderCreationDate) && Intrinsics.areEqual(this.lastOrderId, body.lastOrderId) && Intrinsics.areEqual(this.lastOrderStatus, body.lastOrderStatus) && Intrinsics.areEqual(this.lastOrderAmount, body.lastOrderAmount) && Intrinsics.areEqual(this.orderId, body.orderId) && Intrinsics.areEqual(this.payMode, body.payMode) && Intrinsics.areEqual(this.resultInfo, body.resultInfo) && Intrinsics.areEqual(this.status, body.status) && Intrinsics.areEqual(this.merchantName, body.merchantName) && Intrinsics.areEqual(this.subsId, body.subsId) && Intrinsics.areEqual(this.respMsg, body.respMsg) && Intrinsics.areEqual(this.subsPaymentInstDetails, body.subsPaymentInstDetails);
    }

    public final String getLastOrderAmount() {
        return this.lastOrderAmount;
    }

    public final String getLastOrderCreationDate() {
        return this.lastOrderCreationDate;
    }

    public final String getLastOrderId() {
        return this.lastOrderId;
    }

    public final String getLastOrderStatus() {
        return this.lastOrderStatus;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPayMode() {
        return this.payMode;
    }

    public final String getRespMsg() {
        return this.respMsg;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Long getSubsId() {
        return this.subsId;
    }

    public final SubsPaymentInstDetails getSubsPaymentInstDetails() {
        return this.subsPaymentInstDetails;
    }

    public int hashCode() {
        String str = this.lastOrderCreationDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastOrderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastOrderStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastOrderAmount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.orderId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payMode;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode7 = (iHashCode6 + (resultInfo == null ? 0 : resultInfo.hashCode())) * 31;
        String str7 = this.status;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.merchantName;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Long l10 = this.subsId;
        int iHashCode10 = (iHashCode9 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str9 = this.respMsg;
        return ((iHashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.subsPaymentInstDetails.hashCode();
    }

    public String toString() {
        return "Body(lastOrderCreationDate=" + this.lastOrderCreationDate + ", lastOrderId=" + this.lastOrderId + ", lastOrderStatus=" + this.lastOrderStatus + ", lastOrderAmount=" + this.lastOrderAmount + ", orderId=" + this.orderId + ", payMode=" + this.payMode + ", resultInfo=" + this.resultInfo + ", status=" + this.status + ", merchantName=" + this.merchantName + ", subsId=" + this.subsId + ", respMsg=" + this.respMsg + ", subsPaymentInstDetails=" + this.subsPaymentInstDetails + ")";
    }
}
