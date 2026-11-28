package p021ai.protectt.app.security.auth;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lai/protectt/app/security/auth/AuthFlows;", "", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "", "blockEvent", "<init>", "(Lkotlinx/coroutines/flow/Qq2TyU2J;)V", "component1", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "copy", "(Lkotlinx/coroutines/flow/Qq2TyU2J;)Lai/protectt/app/security/auth/AuthFlows;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "getBlockEvent", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AuthFlows {
    private final Qq2TyU2J blockEvent;

    public AuthFlows(Qq2TyU2J blockEvent) {
        Intrinsics.checkNotNullParameter(blockEvent, "blockEvent");
        this.blockEvent = blockEvent;
    }

    public static /* synthetic */ AuthFlows copy$default(AuthFlows authFlows, Qq2TyU2J qq2TyU2J, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            qq2TyU2J = authFlows.blockEvent;
        }
        return authFlows.copy(qq2TyU2J);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Qq2TyU2J getBlockEvent() {
        return this.blockEvent;
    }

    public final AuthFlows copy(Qq2TyU2J blockEvent) {
        Intrinsics.checkNotNullParameter(blockEvent, "blockEvent");
        return new AuthFlows(blockEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AuthFlows) && Intrinsics.areEqual(this.blockEvent, ((AuthFlows) other).blockEvent);
    }

    public final Qq2TyU2J getBlockEvent() {
        return this.blockEvent;
    }

    public int hashCode() {
        return this.blockEvent.hashCode();
    }

    public String toString() {
        return "AuthFlows(blockEvent=" + this.blockEvent + ")";
    }
}
