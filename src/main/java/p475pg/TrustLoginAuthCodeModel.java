package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: pg.EY5bX, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lpg/EY5bX;", "", "", SFMiYa.AUTH_CODE_EXTRA, "", "isTokenExpired", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "aXYSYCVY", "Z", "()Z", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TrustLoginAuthCodeModel {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("isTokenExpired")
    private final boolean isTokenExpired;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName(SFMiYa.AUTH_CODE_EXTRA)
    private final String authCode;

    public TrustLoginAuthCodeModel(String str, boolean z10) {
        this.authCode = str;
        this.isTokenExpired = z10;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final boolean getIsTokenExpired() {
        return this.isTokenExpired;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrustLoginAuthCodeModel)) {
            return false;
        }
        TrustLoginAuthCodeModel trustLoginAuthCodeModel = (TrustLoginAuthCodeModel) other;
        return Intrinsics.areEqual(this.authCode, trustLoginAuthCodeModel.authCode) && this.isTokenExpired == trustLoginAuthCodeModel.isTokenExpired;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    public int hashCode() {
        String str = this.authCode;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isTokenExpired);
    }

    public String toString() {
        return "TrustLoginAuthCodeModel(authCode=" + this.authCode + ", isTokenExpired=" + this.isTokenExpired + ")";
    }
}
