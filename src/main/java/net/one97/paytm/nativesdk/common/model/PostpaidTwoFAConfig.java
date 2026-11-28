package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PostpaidTwoFAConfig;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "securityShield", "Lnet/one97/paytm/nativesdk/common/model/SecurityShield;", SDKConstants.POSTPAID_AUTH_TOKEN, "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/SecurityShield;Ljava/lang/String;)V", "getSecurityShield", "()Lnet/one97/paytm/nativesdk/common/model/SecurityShield;", "getAuthToken", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostpaidTwoFAConfig extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.POSTPAID_AUTH_TOKEN)
    private final String authToken;

    @SerializedName("securityShield")
    private final SecurityShield securityShield;

    public PostpaidTwoFAConfig(SecurityShield securityShield, String str) {
        this.securityShield = securityShield;
        this.authToken = str;
    }

    public static /* synthetic */ PostpaidTwoFAConfig copy$default(PostpaidTwoFAConfig postpaidTwoFAConfig, SecurityShield securityShield, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            securityShield = postpaidTwoFAConfig.securityShield;
        }
        if ((i10 & 2) != 0) {
            str = postpaidTwoFAConfig.authToken;
        }
        return postpaidTwoFAConfig.copy(securityShield, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SecurityShield getSecurityShield() {
        return this.securityShield;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    public final PostpaidTwoFAConfig copy(SecurityShield securityShield, String authToken) {
        return new PostpaidTwoFAConfig(securityShield, authToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostpaidTwoFAConfig)) {
            return false;
        }
        PostpaidTwoFAConfig postpaidTwoFAConfig = (PostpaidTwoFAConfig) other;
        return Intrinsics.areEqual(this.securityShield, postpaidTwoFAConfig.securityShield) && Intrinsics.areEqual(this.authToken, postpaidTwoFAConfig.authToken);
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final SecurityShield getSecurityShield() {
        return this.securityShield;
    }

    public int hashCode() {
        SecurityShield securityShield = this.securityShield;
        int iHashCode = (securityShield == null ? 0 : securityShield.hashCode()) * 31;
        String str = this.authToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PostpaidTwoFAConfig(securityShield=" + this.securityShield + ", authToken=" + this.authToken + ")";
    }
}
