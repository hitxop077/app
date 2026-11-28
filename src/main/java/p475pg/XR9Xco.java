package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000eJT\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b(\u0010\u000e¨\u0006)"}, d2 = {"Lpg/XR9Xco;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "success", "Lpg/Lx1jI;", "errorType", "", "pspID", "subReason", "pspCustId", "pspDeviceId", "<init>", "(ZLpg/Lx1jI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "()Z", "component2", "()Lpg/Lx1jI;", "component3", "component4", "component5", "component6", "copy", "(ZLpg/Lx1jI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpg/XR9Xco;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lpg/Lx1jI;", "getErrorType", "Ljava/lang/String;", "getPspID", "getSubReason", "getPspCustId", "getPspDeviceId", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class XR9Xco extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName(SprintAnalyticsParams.ERROR_TYPE)
    private final Lx1jI errorType;

    @SerializedName("psp_cust_id")
    private final String pspCustId;

    @SerializedName("psp_device_id")
    private final String pspDeviceId;

    @SerializedName("psp_id")
    private final String pspID;

    @SerializedName("deb_fail_reason")
    private final String subReason;

    @SerializedName("success")
    private final boolean success;

    public /* synthetic */ XR9Xco(boolean z10, Lx1jI lx1jI, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : lx1jI, str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4);
    }

    public static /* synthetic */ XR9Xco copy$default(XR9Xco xR9Xco, boolean z10, Lx1jI lx1jI, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = xR9Xco.success;
        }
        if ((i10 & 2) != 0) {
            lx1jI = xR9Xco.errorType;
        }
        if ((i10 & 4) != 0) {
            str = xR9Xco.pspID;
        }
        if ((i10 & 8) != 0) {
            str2 = xR9Xco.subReason;
        }
        if ((i10 & 16) != 0) {
            str3 = xR9Xco.pspCustId;
        }
        if ((i10 & 32) != 0) {
            str4 = xR9Xco.pspDeviceId;
        }
        String str5 = str3;
        String str6 = str4;
        return xR9Xco.copy(z10, lx1jI, str, str2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Lx1jI getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPspID() {
        return this.pspID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubReason() {
        return this.subReason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPspCustId() {
        return this.pspCustId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPspDeviceId() {
        return this.pspDeviceId;
    }

    public final XR9Xco copy(boolean success, Lx1jI errorType, String pspID, String subReason, String pspCustId, String pspDeviceId) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        return new XR9Xco(success, errorType, pspID, subReason, pspCustId, pspDeviceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) other;
        return this.success == xR9Xco.success && this.errorType == xR9Xco.errorType && Intrinsics.areEqual(this.pspID, xR9Xco.pspID) && Intrinsics.areEqual(this.subReason, xR9Xco.subReason) && Intrinsics.areEqual(this.pspCustId, xR9Xco.pspCustId) && Intrinsics.areEqual(this.pspDeviceId, xR9Xco.pspDeviceId);
    }

    public final Lx1jI getErrorType() {
        return this.errorType;
    }

    public final String getPspCustId() {
        return this.pspCustId;
    }

    public final String getPspDeviceId() {
        return this.pspDeviceId;
    }

    public final String getPspID() {
        return this.pspID;
    }

    public final String getSubReason() {
        return this.subReason;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        Lx1jI lx1jI = this.errorType;
        int iHashCode2 = (((iHashCode + (lx1jI == null ? 0 : lx1jI.hashCode())) * 31) + this.pspID.hashCode()) * 31;
        String str = this.subReason;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pspCustId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pspDeviceId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        boolean z10 = this.success;
        Lx1jI lx1jI = this.errorType;
        return "success=" + z10 + ", error_type=" + (lx1jI != null ? lx1jI.name() : null) + " psp_id=" + this.pspID + ", fail_reasson = " + this.subReason + " psp_cust_id=" + this.pspCustId + " , psp_device_id=" + this.pspDeviceId;
    }

    public XR9Xco(boolean z10, Lx1jI lx1jI, String pspID, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        this.success = z10;
        this.errorType = lx1jI;
        this.pspID = pspID;
        this.subReason = str;
        this.pspCustId = str2;
        this.pspDeviceId = str3;
    }
}
