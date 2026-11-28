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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J2\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "upiOnboarding", "", "respDetails", "Lnet/one97/paytm/scanner/models/singleapi/RespDetailsV2;", "priority", "", "<init>", "(Ljava/lang/Boolean;Lnet/one97/paytm/scanner/models/singleapi/RespDetailsV2;Ljava/lang/String;)V", "getUpiOnboarding", "()Ljava/lang/Boolean;", "setUpiOnboarding", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getRespDetails", "()Lnet/one97/paytm/scanner/models/singleapi/RespDetailsV2;", "setRespDetails", "(Lnet/one97/paytm/scanner/models/singleapi/RespDetailsV2;)V", "getPriority", "()Ljava/lang/String;", "setPriority", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lnet/one97/paytm/scanner/models/singleapi/RespDetailsV2;Ljava/lang/String;)Lnet/one97/paytm/scanner/models/singleapi/TpapProfile;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TpapProfile extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("priority")
    private String priority;

    @SerializedName("respDetails")
    private RespDetailsV2 respDetails;

    @SerializedName("upiOnboarding")
    private Boolean upiOnboarding;

    public TpapProfile() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ TpapProfile copy$default(TpapProfile tpapProfile, Boolean bool, RespDetailsV2 respDetailsV2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = tpapProfile.upiOnboarding;
        }
        if ((i10 & 2) != 0) {
            respDetailsV2 = tpapProfile.respDetails;
        }
        if ((i10 & 4) != 0) {
            str = tpapProfile.priority;
        }
        return tpapProfile.copy(bool, respDetailsV2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getUpiOnboarding() {
        return this.upiOnboarding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RespDetailsV2 getRespDetails() {
        return this.respDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    public final TpapProfile copy(Boolean upiOnboarding, RespDetailsV2 respDetails, String priority) {
        return new TpapProfile(upiOnboarding, respDetails, priority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TpapProfile)) {
            return false;
        }
        TpapProfile tpapProfile = (TpapProfile) other;
        return Intrinsics.areEqual(this.upiOnboarding, tpapProfile.upiOnboarding) && Intrinsics.areEqual(this.respDetails, tpapProfile.respDetails) && Intrinsics.areEqual(this.priority, tpapProfile.priority);
    }

    public final String getPriority() {
        return this.priority;
    }

    public final RespDetailsV2 getRespDetails() {
        return this.respDetails;
    }

    public final Boolean getUpiOnboarding() {
        return this.upiOnboarding;
    }

    public int hashCode() {
        Boolean bool = this.upiOnboarding;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        RespDetailsV2 respDetailsV2 = this.respDetails;
        int iHashCode2 = (iHashCode + (respDetailsV2 == null ? 0 : respDetailsV2.hashCode())) * 31;
        String str = this.priority;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setPriority(String str) {
        this.priority = str;
    }

    public final void setRespDetails(RespDetailsV2 respDetailsV2) {
        this.respDetails = respDetailsV2;
    }

    public final void setUpiOnboarding(Boolean bool) {
        this.upiOnboarding = bool;
    }

    public String toString() {
        return "TpapProfile(upiOnboarding=" + this.upiOnboarding + ", respDetails=" + this.respDetails + ", priority=" + this.priority + ")";
    }

    public /* synthetic */ TpapProfile(Boolean bool, RespDetailsV2 respDetailsV2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : respDetailsV2, (i10 & 4) != 0 ? null : str);
    }

    public TpapProfile(Boolean bool, RespDetailsV2 respDetailsV2, String str) {
        this.upiOnboarding = bool;
        this.respDetails = respDetailsV2;
        this.priority = str;
    }
}
