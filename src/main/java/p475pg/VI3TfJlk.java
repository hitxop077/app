package p475pg;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u0007\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u000b\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, d2 = {"Lpg/VI3TfJlk;", "", "", "grantType", "deviceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "eszJ2B0a", "Ljava/lang/String;", "getGrantType", "()Ljava/lang/String;", "aXYSYCVY", "getDeviceId", "eLbhX59K", "getCode", "(Ljava/lang/String;)V", "code", "zDWsfFRp", "getRefreshToken", "refreshToken", "ivfTYNl", "getAccessToken", "setAccessToken", "accessToken", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VI3TfJlk {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    @SerializedName("deviceId")
    private final String deviceId;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    @SerializedName("code")
    private String code;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    @SerializedName("grantType")
    private final String grantType;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    @SerializedName("accessToken")
    private String accessToken;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    @SerializedName("refreshToken")
    private String refreshToken;

    public VI3TfJlk(String grantType, String deviceId) {
        Intrinsics.checkNotNullParameter(grantType, "grantType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.grantType = grantType;
        this.deviceId = deviceId;
    }

    public final void aXYSYCVY(String str) {
        this.refreshToken = str;
    }

    public final void eszJ2B0a(String str) {
        this.code = str;
    }
}
