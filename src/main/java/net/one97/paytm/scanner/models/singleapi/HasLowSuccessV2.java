package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ&\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "msg", "", "status", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "getStatus", "()Ljava/lang/Boolean;", "setStatus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lnet/one97/paytm/scanner/models/singleapi/HasLowSuccessV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HasLowSuccessV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("msg")
    private String msg;

    @SerializedName("status")
    private Boolean status;

    public HasLowSuccessV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ HasLowSuccessV2 copy$default(HasLowSuccessV2 hasLowSuccessV2, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hasLowSuccessV2.msg;
        }
        if ((i10 & 2) != 0) {
            bool = hasLowSuccessV2.status;
        }
        return hasLowSuccessV2.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getStatus() {
        return this.status;
    }

    public final HasLowSuccessV2 copy(String msg, Boolean status) {
        return new HasLowSuccessV2(msg, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HasLowSuccessV2)) {
            return false;
        }
        HasLowSuccessV2 hasLowSuccessV2 = (HasLowSuccessV2) other;
        return Intrinsics.areEqual(this.msg, hasLowSuccessV2.msg) && Intrinsics.areEqual(this.status, hasLowSuccessV2.status);
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.msg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.status;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setStatus(Boolean bool) {
        this.status = bool;
    }

    public String toString() {
        return "HasLowSuccessV2(msg=" + this.msg + ", status=" + this.status + ")";
    }

    public /* synthetic */ HasLowSuccessV2(String str, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? Boolean.FALSE : bool);
    }

    public HasLowSuccessV2(String str, Boolean bool) {
        this.msg = str;
        this.status = bool;
    }
}
