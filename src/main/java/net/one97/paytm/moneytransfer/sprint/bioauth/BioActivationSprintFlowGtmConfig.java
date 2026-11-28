package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.sprint.bioauth.RkdvoZ, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/moneytransfer/sprint/bioauth/RkdvoZ;", "", "", "layoutUrl", "dataUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "aXYSYCVY", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BioActivationSprintFlowGtmConfig {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("dataUrl")
    private final String dataUrl;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("layoutUrl")
    private final String layoutUrl;

    public BioActivationSprintFlowGtmConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getLayoutUrl() {
        return this.layoutUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BioActivationSprintFlowGtmConfig)) {
            return false;
        }
        BioActivationSprintFlowGtmConfig bioActivationSprintFlowGtmConfig = (BioActivationSprintFlowGtmConfig) other;
        return Intrinsics.areEqual(this.layoutUrl, bioActivationSprintFlowGtmConfig.layoutUrl) && Intrinsics.areEqual(this.dataUrl, bioActivationSprintFlowGtmConfig.dataUrl);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getDataUrl() {
        return this.dataUrl;
    }

    public int hashCode() {
        String str = this.layoutUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dataUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "BioActivationSprintFlowGtmConfig(layoutUrl=" + this.layoutUrl + ", dataUrl=" + this.dataUrl + ")";
    }

    public BioActivationSprintFlowGtmConfig(String str, String str2) {
        this.layoutUrl = str;
        this.dataUrl = str2;
    }

    public /* synthetic */ BioActivationSprintFlowGtmConfig(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
