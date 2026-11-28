package Mj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mj.O5Z56VT6, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LMj/O5Z56VT6;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "LMj/Gyx10a;", "upiProfileDetail", "LMj/VVpVRy;", "upiMetaDetails", "<init>", "(LMj/Gyx10a;LMj/VVpVRy;)V", "component1", "()LMj/Gyx10a;", "component2", "()LMj/VVpVRy;", "copy", "(LMj/Gyx10a;LMj/VVpVRy;)LMj/O5Z56VT6;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LMj/Gyx10a;", "getUpiProfileDetail", "setUpiProfileDetail", "(LMj/Gyx10a;)V", "LMj/VVpVRy;", "getUpiMetaDetails", "setUpiMetaDetails", "(LMj/VVpVRy;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiRespDetails extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName("metaDetails")
    private UpiMetaDetails upiMetaDetails;

    @SerializedName("profileDetail")
    private UpiProfileDetail upiProfileDetail;

    public UpiRespDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UpiRespDetails copy$default(UpiRespDetails upiRespDetails, UpiProfileDetail upiProfileDetail, UpiMetaDetails upiMetaDetails, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            upiProfileDetail = upiRespDetails.upiProfileDetail;
        }
        if ((i10 & 2) != 0) {
            upiMetaDetails = upiRespDetails.upiMetaDetails;
        }
        return upiRespDetails.copy(upiProfileDetail, upiMetaDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpiProfileDetail getUpiProfileDetail() {
        return this.upiProfileDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpiMetaDetails getUpiMetaDetails() {
        return this.upiMetaDetails;
    }

    public final UpiRespDetails copy(UpiProfileDetail upiProfileDetail, UpiMetaDetails upiMetaDetails) {
        return new UpiRespDetails(upiProfileDetail, upiMetaDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiRespDetails)) {
            return false;
        }
        UpiRespDetails upiRespDetails = (UpiRespDetails) other;
        return Intrinsics.areEqual(this.upiProfileDetail, upiRespDetails.upiProfileDetail) && Intrinsics.areEqual(this.upiMetaDetails, upiRespDetails.upiMetaDetails);
    }

    public final UpiMetaDetails getUpiMetaDetails() {
        return this.upiMetaDetails;
    }

    public final UpiProfileDetail getUpiProfileDetail() {
        return this.upiProfileDetail;
    }

    public int hashCode() {
        UpiProfileDetail upiProfileDetail = this.upiProfileDetail;
        int iHashCode = (upiProfileDetail == null ? 0 : upiProfileDetail.hashCode()) * 31;
        UpiMetaDetails upiMetaDetails = this.upiMetaDetails;
        return iHashCode + (upiMetaDetails != null ? upiMetaDetails.hashCode() : 0);
    }

    public final void setUpiMetaDetails(UpiMetaDetails upiMetaDetails) {
        this.upiMetaDetails = upiMetaDetails;
    }

    public final void setUpiProfileDetail(UpiProfileDetail upiProfileDetail) {
        this.upiProfileDetail = upiProfileDetail;
    }

    public String toString() {
        return "UpiRespDetails(upiProfileDetail=" + this.upiProfileDetail + ", upiMetaDetails=" + this.upiMetaDetails + ")";
    }

    public /* synthetic */ UpiRespDetails(UpiProfileDetail upiProfileDetail, UpiMetaDetails upiMetaDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new UpiProfileDetail(null, null, null, null, null, null, null, null, null, null, null, 2047, null) : upiProfileDetail, (i10 & 2) != 0 ? new UpiMetaDetails(null, null, null, null, 15, null) : upiMetaDetails);
    }

    public UpiRespDetails(UpiProfileDetail upiProfileDetail, UpiMetaDetails upiMetaDetails) {
        this.upiProfileDetail = upiProfileDetail;
        this.upiMetaDetails = upiMetaDetails;
    }
}
