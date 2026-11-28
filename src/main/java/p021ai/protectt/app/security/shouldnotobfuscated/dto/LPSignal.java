package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/LPSignal;", "", "id", "", "pattern", "matchedLine", "isDanger", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "()Z", "getMatchedLine", "getPattern", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LPSignal {
    private final String id;
    private final boolean isDanger;
    private final String matchedLine;
    private final String pattern;

    public LPSignal(String id2, String pattern, String matchedLine, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(matchedLine, "matchedLine");
        this.id = id2;
        this.pattern = pattern;
        this.matchedLine = matchedLine;
        this.isDanger = z10;
    }

    public static /* synthetic */ LPSignal copy$default(LPSignal lPSignal, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lPSignal.id;
        }
        if ((i10 & 2) != 0) {
            str2 = lPSignal.pattern;
        }
        if ((i10 & 4) != 0) {
            str3 = lPSignal.matchedLine;
        }
        if ((i10 & 8) != 0) {
            z10 = lPSignal.isDanger;
        }
        return lPSignal.copy(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPattern() {
        return this.pattern;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMatchedLine() {
        return this.matchedLine;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDanger() {
        return this.isDanger;
    }

    public final LPSignal copy(String id2, String pattern, String matchedLine, boolean isDanger) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(matchedLine, "matchedLine");
        return new LPSignal(id2, pattern, matchedLine, isDanger);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LPSignal)) {
            return false;
        }
        LPSignal lPSignal = (LPSignal) other;
        return Intrinsics.areEqual(this.id, lPSignal.id) && Intrinsics.areEqual(this.pattern, lPSignal.pattern) && Intrinsics.areEqual(this.matchedLine, lPSignal.matchedLine) && this.isDanger == lPSignal.isDanger;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMatchedLine() {
        return this.matchedLine;
    }

    public final String getPattern() {
        return this.pattern;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iIhueSqAL = YEvqLi.ihueSqAL(this.matchedLine, YEvqLi.ihueSqAL(this.pattern, this.id.hashCode() * 31, 31), 31);
        boolean z10 = this.isDanger;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iIhueSqAL + r10;
    }

    public final boolean isDanger() {
        return this.isDanger;
    }

    public String toString() {
        return "LPSignal(id=" + this.id + ", pattern=" + this.pattern + ", matchedLine=" + this.matchedLine + ", isDanger=" + this.isDanger + ")";
    }
}
