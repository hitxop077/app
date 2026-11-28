package Gk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public final boolean aXYSYCVY;
    public final Function1 eLbhX59K;
    public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a;

    public AAnYcst(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bank, boolean z10, Function1 onBankSelected) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(onBankSelected, "onBankSelected");
        this.eszJ2B0a = bank;
        this.aXYSYCVY = z10;
        this.eLbhX59K = onBankSelected;
    }

    public final Function1 aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "OtherBank(bank=" + this.eszJ2B0a + ", isDividerVisible=" + this.aXYSYCVY + ", onBankSelected=" + this.eLbhX59K + ")";
    }
}
