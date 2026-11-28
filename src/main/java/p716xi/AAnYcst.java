package p716xi;

import Mg.JmXmcSi;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.v2.home.ui.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends JmXmcSi {
    public static final int $stable = 0;
    private final VVpVRy accountState;

    public AAnYcst(VVpVRy accountState) {
        Intrinsics.checkNotNullParameter(accountState, "accountState");
        this.accountState = accountState;
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, VVpVRy vVpVRy, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            vVpVRy = aAnYcst.accountState;
        }
        return aAnYcst.copy(vVpVRy);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final VVpVRy component1() {
        return this.accountState;
    }

    public final AAnYcst copy(VVpVRy accountState) {
        Intrinsics.checkNotNullParameter(accountState, "accountState");
        return new AAnYcst(accountState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.accountState, ((AAnYcst) obj).accountState);
    }

    public final VVpVRy getAccountState() {
        return this.accountState;
    }

    public int hashCode() {
        return this.accountState.hashCode();
    }

    public String toString() {
        return "PBAccountsStateWrapper(accountState=" + this.accountState + ")";
    }
}
