package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "Ljava/io/Serializable;", "deepLink", "", "orderId", SDKConstants.KEY_TRANS_ID, SDKConstants.KEY_CASHIER_REQUEST_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeepLink", "()Ljava/lang/String;", "setDeepLink", "(Ljava/lang/String;)V", "getOrderId", "setOrderId", "getTransId", "setTransId", "getCashierRequestId", "setCashierRequestId", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeeplinkInfo implements Serializable {
    public static final int $stable = 8;
    private String cashierRequestId;
    private String deepLink;
    private String orderId;
    private String transId;

    public DeeplinkInfo(String str, String str2, String str3, String str4) {
        this.deepLink = str;
        this.orderId = str2;
        this.transId = str3;
        this.cashierRequestId = str4;
    }

    public static /* synthetic */ DeeplinkInfo copy$default(DeeplinkInfo deeplinkInfo, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deeplinkInfo.deepLink;
        }
        if ((i10 & 2) != 0) {
            str2 = deeplinkInfo.orderId;
        }
        if ((i10 & 4) != 0) {
            str3 = deeplinkInfo.transId;
        }
        if ((i10 & 8) != 0) {
            str4 = deeplinkInfo.cashierRequestId;
        }
        return deeplinkInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransId() {
        return this.transId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCashierRequestId() {
        return this.cashierRequestId;
    }

    public final DeeplinkInfo copy(String deepLink, String orderId, String transId, String cashierRequestId) {
        return new DeeplinkInfo(deepLink, orderId, transId, cashierRequestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeeplinkInfo)) {
            return false;
        }
        DeeplinkInfo deeplinkInfo = (DeeplinkInfo) other;
        return Intrinsics.areEqual(this.deepLink, deeplinkInfo.deepLink) && Intrinsics.areEqual(this.orderId, deeplinkInfo.orderId) && Intrinsics.areEqual(this.transId, deeplinkInfo.transId) && Intrinsics.areEqual(this.cashierRequestId, deeplinkInfo.cashierRequestId);
    }

    public final String getCashierRequestId() {
        return this.cashierRequestId;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getTransId() {
        return this.transId;
    }

    public int hashCode() {
        String str = this.deepLink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cashierRequestId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setCashierRequestId(String str) {
        this.cashierRequestId = str;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setTransId(String str) {
        this.transId = str;
    }

    public String toString() {
        return "DeeplinkInfo(deepLink=" + this.deepLink + ", orderId=" + this.orderId + ", transId=" + this.transId + ", cashierRequestId=" + this.cashierRequestId + ")";
    }
}
