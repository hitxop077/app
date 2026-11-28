package p393mo;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final int dUI84;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final String ivfTYNl;
    public final boolean osx7Pl0E;
    public final N1vNRFSd zDWsfFRp;

    public AAnYcst(boolean z10, List list, boolean z11, N1vNRFSd n1vNRFSd, String str, boolean z12, int i10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = list;
        this.eLbhX59K = z11;
        this.zDWsfFRp = n1vNRFSd;
        this.ivfTYNl = str;
        this.osx7Pl0E = z12;
        this.dUI84 = i10;
    }

    public final List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean dUI84() {
        return this.eszJ2B0a;
    }

    public final N1vNRFSd eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && this.osx7Pl0E == aAnYcst.osx7Pl0E && this.dUI84 == aAnYcst.dUI84;
    }

    public final boolean eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        List list = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        N1vNRFSd n1vNRFSd = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31;
        String str = this.ivfTYNl;
        return ((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Integer.hashCode(this.dUI84);
    }

    public final int ivfTYNl() {
        return this.dUI84;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "UpiPluginSetPrimaryBankUiStates(isLoading=" + this.eszJ2B0a + ", bankList=" + this.aXYSYCVY + ", noNetworkError=" + this.eLbhX59K + ", error=" + this.zDWsfFRp + ", initialCheckError=" + this.ivfTYNl + ", authenticationError=" + this.osx7Pl0E + ", instrumentType=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ AAnYcst(boolean z10, List list, boolean z11, N1vNRFSd n1vNRFSd, String str, boolean z12, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? null : n1vNRFSd, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? false : z12, (i11 & 64) != 0 ? 1 : i10);
    }
}
