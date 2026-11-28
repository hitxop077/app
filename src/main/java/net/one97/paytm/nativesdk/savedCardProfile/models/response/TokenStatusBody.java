package net.one97.paytm.nativesdk.savedCardProfile.models.response;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.ResultInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/models/response/TokenStatusBody;", "", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/common/model/ResultInfo;", "tokenInfo", "Lnet/one97/paytm/nativesdk/savedCardProfile/models/response/TokenInfo;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/ResultInfo;Lnet/one97/paytm/nativesdk/savedCardProfile/models/response/TokenInfo;)V", "getResultInfo", "()Lnet/one97/paytm/nativesdk/common/model/ResultInfo;", "getTokenInfo", "()Lnet/one97/paytm/nativesdk/savedCardProfile/models/response/TokenInfo;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TokenStatusBody {
    public static final int $stable = 8;
    private final ResultInfo resultInfo;
    private final TokenInfo tokenInfo;

    public TokenStatusBody() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TokenStatusBody copy$default(TokenStatusBody tokenStatusBody, ResultInfo resultInfo, TokenInfo tokenInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            resultInfo = tokenStatusBody.resultInfo;
        }
        if ((i10 & 2) != 0) {
            tokenInfo = tokenStatusBody.tokenInfo;
        }
        return tokenStatusBody.copy(resultInfo, tokenInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TokenInfo getTokenInfo() {
        return this.tokenInfo;
    }

    public final TokenStatusBody copy(ResultInfo resultInfo, TokenInfo tokenInfo) {
        return new TokenStatusBody(resultInfo, tokenInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenStatusBody)) {
            return false;
        }
        TokenStatusBody tokenStatusBody = (TokenStatusBody) other;
        return Intrinsics.areEqual(this.resultInfo, tokenStatusBody.resultInfo) && Intrinsics.areEqual(this.tokenInfo, tokenStatusBody.tokenInfo);
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final TokenInfo getTokenInfo() {
        return this.tokenInfo;
    }

    public int hashCode() {
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode = (resultInfo == null ? 0 : resultInfo.hashCode()) * 31;
        TokenInfo tokenInfo = this.tokenInfo;
        return iHashCode + (tokenInfo != null ? tokenInfo.hashCode() : 0);
    }

    public String toString() {
        return "TokenStatusBody(resultInfo=" + this.resultInfo + ", tokenInfo=" + this.tokenInfo + ")";
    }

    public TokenStatusBody(ResultInfo resultInfo, TokenInfo tokenInfo) {
        this.resultInfo = resultInfo;
        this.tokenInfo = tokenInfo;
    }

    public /* synthetic */ TokenStatusBody(ResultInfo resultInfo, TokenInfo tokenInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : resultInfo, (i10 & 2) != 0 ? null : tokenInfo);
    }
}
