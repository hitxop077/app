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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/RespDetailsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "metaDetails", "Lnet/one97/paytm/scanner/models/singleapi/MetaDetailsV2;", "profileDetail", "Lnet/one97/paytm/scanner/models/singleapi/ProfileDetailV2;", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/MetaDetailsV2;Lnet/one97/paytm/scanner/models/singleapi/ProfileDetailV2;)V", "getMetaDetails", "()Lnet/one97/paytm/scanner/models/singleapi/MetaDetailsV2;", "setMetaDetails", "(Lnet/one97/paytm/scanner/models/singleapi/MetaDetailsV2;)V", "getProfileDetail", "()Lnet/one97/paytm/scanner/models/singleapi/ProfileDetailV2;", "setProfileDetail", "(Lnet/one97/paytm/scanner/models/singleapi/ProfileDetailV2;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RespDetailsV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("metaDetails")
    private MetaDetailsV2 metaDetails;

    @SerializedName("profileDetail")
    private ProfileDetailV2 profileDetail;

    public RespDetailsV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RespDetailsV2 copy$default(RespDetailsV2 respDetailsV2, MetaDetailsV2 metaDetailsV2, ProfileDetailV2 profileDetailV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            metaDetailsV2 = respDetailsV2.metaDetails;
        }
        if ((i10 & 2) != 0) {
            profileDetailV2 = respDetailsV2.profileDetail;
        }
        return respDetailsV2.copy(metaDetailsV2, profileDetailV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MetaDetailsV2 getMetaDetails() {
        return this.metaDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProfileDetailV2 getProfileDetail() {
        return this.profileDetail;
    }

    public final RespDetailsV2 copy(MetaDetailsV2 metaDetails, ProfileDetailV2 profileDetail) {
        return new RespDetailsV2(metaDetails, profileDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RespDetailsV2)) {
            return false;
        }
        RespDetailsV2 respDetailsV2 = (RespDetailsV2) other;
        return Intrinsics.areEqual(this.metaDetails, respDetailsV2.metaDetails) && Intrinsics.areEqual(this.profileDetail, respDetailsV2.profileDetail);
    }

    public final MetaDetailsV2 getMetaDetails() {
        return this.metaDetails;
    }

    public final ProfileDetailV2 getProfileDetail() {
        return this.profileDetail;
    }

    public int hashCode() {
        MetaDetailsV2 metaDetailsV2 = this.metaDetails;
        int iHashCode = (metaDetailsV2 == null ? 0 : metaDetailsV2.hashCode()) * 31;
        ProfileDetailV2 profileDetailV2 = this.profileDetail;
        return iHashCode + (profileDetailV2 != null ? profileDetailV2.hashCode() : 0);
    }

    public final void setMetaDetails(MetaDetailsV2 metaDetailsV2) {
        this.metaDetails = metaDetailsV2;
    }

    public final void setProfileDetail(ProfileDetailV2 profileDetailV2) {
        this.profileDetail = profileDetailV2;
    }

    public String toString() {
        return "RespDetailsV2(metaDetails=" + this.metaDetails + ", profileDetail=" + this.profileDetail + ")";
    }

    public /* synthetic */ RespDetailsV2(MetaDetailsV2 metaDetailsV2, ProfileDetailV2 profileDetailV2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : metaDetailsV2, (i10 & 2) != 0 ? null : profileDetailV2);
    }

    public RespDetailsV2(MetaDetailsV2 metaDetailsV2, ProfileDetailV2 profileDetailV2) {
        this.metaDetails = metaDetailsV2;
        this.profileDetail = profileDetailV2;
    }
}
