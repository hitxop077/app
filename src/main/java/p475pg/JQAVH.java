package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u000eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lpg/JQAVH;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "success", "Lpg/Lx1jI;", "errorType", "", "debFailReason", "", "Lpg/XR9Xco;", "pspIDsStatus", "<init>", "(ZLpg/Lx1jI;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "component1", "()Z", "component2", "()Lpg/Lx1jI;", "component3", "component4", "()Ljava/util/List;", "copy", "(ZLpg/Lx1jI;Ljava/lang/String;Ljava/util/List;)Lpg/JQAVH;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lpg/Lx1jI;", "getErrorType", "Ljava/lang/String;", "getDebFailReason", "Ljava/util/List;", "getPspIDsStatus", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JQAVH extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("deb_fail_reason")
    private final String debFailReason;

    @SerializedName(SprintAnalyticsParams.ERROR_TYPE)
    private final Lx1jI errorType;
    private final List<XR9Xco> pspIDsStatus;

    @SerializedName("success")
    private final boolean success;

    public /* synthetic */ JQAVH(boolean z10, Lx1jI lx1jI, String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : lx1jI, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JQAVH copy$default(JQAVH jqavh, boolean z10, Lx1jI lx1jI, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = jqavh.success;
        }
        if ((i10 & 2) != 0) {
            lx1jI = jqavh.errorType;
        }
        if ((i10 & 4) != 0) {
            str = jqavh.debFailReason;
        }
        if ((i10 & 8) != 0) {
            list = jqavh.pspIDsStatus;
        }
        return jqavh.copy(z10, lx1jI, str, list);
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
    public final String getDebFailReason() {
        return this.debFailReason;
    }

    public final List<XR9Xco> component4() {
        return this.pspIDsStatus;
    }

    public final JQAVH copy(boolean success, Lx1jI errorType, String debFailReason, List<XR9Xco> pspIDsStatus) {
        return new JQAVH(success, errorType, debFailReason, pspIDsStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) other;
        return this.success == jqavh.success && this.errorType == jqavh.errorType && Intrinsics.areEqual(this.debFailReason, jqavh.debFailReason) && Intrinsics.areEqual(this.pspIDsStatus, jqavh.pspIDsStatus);
    }

    public final String getDebFailReason() {
        return this.debFailReason;
    }

    public final Lx1jI getErrorType() {
        return this.errorType;
    }

    public final List<XR9Xco> getPspIDsStatus() {
        return this.pspIDsStatus;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        Lx1jI lx1jI = this.errorType;
        int iHashCode2 = (iHashCode + (lx1jI == null ? 0 : lx1jI.hashCode())) * 31;
        String str = this.debFailReason;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<XR9Xco> list = this.pspIDsStatus;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        boolean z10 = this.success;
        Lx1jI lx1jI = this.errorType;
        return "success=" + z10 + ", error_type=" + (lx1jI != null ? lx1jI.name() : null) + " deb_fail_reason=" + this.debFailReason;
    }

    public JQAVH(boolean z10, Lx1jI lx1jI, String str, List<XR9Xco> list) {
        this.success = z10;
        this.errorType = lx1jI;
        this.debFailReason = str;
        this.pspIDsStatus = list;
    }
}
