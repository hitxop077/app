package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/ResponseDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "profileDetail", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/ProfileData;", "metaDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/MetaData;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/ProfileData;Lnet/one97/paytm/nativesdk/instruments/upipush/model/MetaData;)V", "getProfileDetail", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/ProfileData;", "setProfileDetail", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/ProfileData;)V", "getMetaDetails", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/MetaData;", "setMetaDetails", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/MetaData;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResponseDetails extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("metaDetails")
    private MetaData metaDetails;

    @SerializedName("profileDetail")
    private ProfileData profileDetail;

    public ResponseDetails(ProfileData profileData, MetaData metaData) {
        this.profileDetail = profileData;
        this.metaDetails = metaData;
    }

    public static /* synthetic */ ResponseDetails copy$default(ResponseDetails responseDetails, ProfileData profileData, MetaData metaData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            profileData = responseDetails.profileDetail;
        }
        if ((i10 & 2) != 0) {
            metaData = responseDetails.metaDetails;
        }
        return responseDetails.copy(profileData, metaData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProfileData getProfileDetail() {
        return this.profileDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MetaData getMetaDetails() {
        return this.metaDetails;
    }

    public final ResponseDetails copy(ProfileData profileDetail, MetaData metaDetails) {
        return new ResponseDetails(profileDetail, metaDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseDetails)) {
            return false;
        }
        ResponseDetails responseDetails = (ResponseDetails) other;
        return Intrinsics.areEqual(this.profileDetail, responseDetails.profileDetail) && Intrinsics.areEqual(this.metaDetails, responseDetails.metaDetails);
    }

    public final MetaData getMetaDetails() {
        return this.metaDetails;
    }

    public final ProfileData getProfileDetail() {
        return this.profileDetail;
    }

    public int hashCode() {
        ProfileData profileData = this.profileDetail;
        int iHashCode = (profileData == null ? 0 : profileData.hashCode()) * 31;
        MetaData metaData = this.metaDetails;
        return iHashCode + (metaData != null ? metaData.hashCode() : 0);
    }

    public final void setMetaDetails(MetaData metaData) {
        this.metaDetails = metaData;
    }

    public final void setProfileDetail(ProfileData profileData) {
        this.profileDetail = profileData;
    }

    public String toString() {
        return "ResponseDetails(profileDetail=" + this.profileDetail + ", metaDetails=" + this.metaDetails + ")";
    }
}
