package net.one97.paytm.nativesdk.walletOtp.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/model/Body;", "", SFMiYa.WX_AUTHENTICATE_KEY, "", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/walletOtp/model/ResultInfo;", "<init>", "(Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/walletOtp/model/ResultInfo;)V", "getAuthenticated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getResultInfo", "()Lnet/one97/paytm/nativesdk/walletOtp/model/ResultInfo;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lnet/one97/paytm/nativesdk/walletOtp/model/ResultInfo;)Lnet/one97/paytm/nativesdk/walletOtp/model/Body;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body {
    public static final int $stable = 0;

    @SerializedName(SFMiYa.WX_AUTHENTICATE_KEY)
    private final Boolean authenticated;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private final ResultInfo resultInfo;

    public Body() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Body copy$default(Body body, Boolean bool, ResultInfo resultInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = body.authenticated;
        }
        if ((i10 & 2) != 0) {
            resultInfo = body.resultInfo;
        }
        return body.copy(bool, resultInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAuthenticated() {
        return this.authenticated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final Body copy(Boolean authenticated, ResultInfo resultInfo) {
        return new Body(authenticated, resultInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.authenticated, body.authenticated) && Intrinsics.areEqual(this.resultInfo, body.resultInfo);
    }

    public final Boolean getAuthenticated() {
        return this.authenticated;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public int hashCode() {
        Boolean bool = this.authenticated;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ResultInfo resultInfo = this.resultInfo;
        return iHashCode + (resultInfo != null ? resultInfo.hashCode() : 0);
    }

    public String toString() {
        return "Body(authenticated=" + this.authenticated + ", resultInfo=" + this.resultInfo + ")";
    }

    public Body(Boolean bool, ResultInfo resultInfo) {
        this.authenticated = bool;
        this.resultInfo = resultInfo;
    }

    public /* synthetic */ Body(Boolean bool, ResultInfo resultInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : resultInfo);
    }
}
