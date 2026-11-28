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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006#"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "msg", "", "merchantAccept", "", "userAccountExist", "showDisabled", "status", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getMsg", "()Ljava/lang/String;", "getMerchantAccept", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUserAccountExist", "getShowDisabled", "setShowDisabled", "(Ljava/lang/Boolean;)V", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/one97/paytm/scanner/models/singleapi/IsDisabledV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class IsDisabledV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("merchantAccept")
    private final Boolean merchantAccept;

    @SerializedName("msg")
    private final String msg;

    @SerializedName("showDisabled")
    private Boolean showDisabled;

    @SerializedName("status")
    private final Boolean status;

    @SerializedName("userAccountExist")
    private final Boolean userAccountExist;

    public /* synthetic */ IsDisabledV2(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? Boolean.TRUE : bool, (i10 & 4) != 0 ? Boolean.TRUE : bool2, (i10 & 8) != 0 ? Boolean.FALSE : bool3, (i10 & 16) != 0 ? Boolean.FALSE : bool4);
    }

    public static /* synthetic */ IsDisabledV2 copy$default(IsDisabledV2 isDisabledV2, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = isDisabledV2.msg;
        }
        if ((i10 & 2) != 0) {
            bool = isDisabledV2.merchantAccept;
        }
        if ((i10 & 4) != 0) {
            bool2 = isDisabledV2.userAccountExist;
        }
        if ((i10 & 8) != 0) {
            bool3 = isDisabledV2.showDisabled;
        }
        if ((i10 & 16) != 0) {
            bool4 = isDisabledV2.status;
        }
        Boolean bool5 = bool4;
        Boolean bool6 = bool2;
        return isDisabledV2.copy(str, bool, bool6, bool3, bool5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getMerchantAccept() {
        return this.merchantAccept;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getUserAccountExist() {
        return this.userAccountExist;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShowDisabled() {
        return this.showDisabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getStatus() {
        return this.status;
    }

    public final IsDisabledV2 copy(String msg, Boolean merchantAccept, Boolean userAccountExist, Boolean showDisabled, Boolean status) {
        return new IsDisabledV2(msg, merchantAccept, userAccountExist, showDisabled, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IsDisabledV2)) {
            return false;
        }
        IsDisabledV2 isDisabledV2 = (IsDisabledV2) other;
        return Intrinsics.areEqual(this.msg, isDisabledV2.msg) && Intrinsics.areEqual(this.merchantAccept, isDisabledV2.merchantAccept) && Intrinsics.areEqual(this.userAccountExist, isDisabledV2.userAccountExist) && Intrinsics.areEqual(this.showDisabled, isDisabledV2.showDisabled) && Intrinsics.areEqual(this.status, isDisabledV2.status);
    }

    public final Boolean getMerchantAccept() {
        return this.merchantAccept;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Boolean getShowDisabled() {
        return this.showDisabled;
    }

    public final Boolean getStatus() {
        return this.status;
    }

    public final Boolean getUserAccountExist() {
        return this.userAccountExist;
    }

    public int hashCode() {
        String str = this.msg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.merchantAccept;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.userAccountExist;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showDisabled;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.status;
        return iHashCode4 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final void setShowDisabled(Boolean bool) {
        this.showDisabled = bool;
    }

    public String toString() {
        return "IsDisabledV2(msg=" + this.msg + ", merchantAccept=" + this.merchantAccept + ", userAccountExist=" + this.userAccountExist + ", showDisabled=" + this.showDisabled + ", status=" + this.status + ")";
    }

    public IsDisabledV2(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.msg = str;
        this.merchantAccept = bool;
        this.userAccountExist = bool2;
        this.showDisabled = bool3;
        this.status = bool4;
    }
}
