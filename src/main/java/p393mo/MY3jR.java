package p393mo;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final boolean aXYSYCVY;
    public final boolean dUI84;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final N1vNRFSd zDWsfFRp;

    public MY3jR(boolean z10, boolean z11, String updatedBankName, N1vNRFSd n1vNRFSd, boolean z12, boolean z13, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(updatedBankName, "updatedBankName");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = updatedBankName;
        this.zDWsfFRp = n1vNRFSd;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
        this.dUI84 = z14;
        this.oZ7qYn = z15;
    }

    public final boolean aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final String dUI84() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && this.ivfTYNl == mY3jR.ivfTYNl && this.osx7Pl0E == mY3jR.osx7Pl0E && this.dUI84 == mY3jR.dUI84 && this.oZ7qYn == mY3jR.oZ7qYn;
    }

    public final boolean eszJ2B0a() {
        return this.dUI84;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
        N1vNRFSd n1vNRFSd = this.zDWsfFRp;
        return ((((((((iHashCode + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn);
    }

    public final N1vNRFSd ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final boolean oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "UpiPluginSetPrimaryBankState(isLoading=" + this.eszJ2B0a + ", updateSuccessful=" + this.aXYSYCVY + ", updatedBankName=" + this.eLbhX59K + ", updateFailure=" + this.zDWsfFRp + ", selectedDefaultBank=" + this.ivfTYNl + ", noNetworkError=" + this.osx7Pl0E + ", authenticationError=" + this.dUI84 + ", defaultPPBLFound=" + this.oZ7qYn + ")";
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ MY3jR(boolean z10, boolean z11, String str, N1vNRFSd n1vNRFSd, boolean z12, boolean z13, boolean z14, boolean z15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? null : n1vNRFSd, (i10 & 16) != 0 ? false : z12, (i10 & 32) != 0 ? false : z13, (i10 & 64) != 0 ? false : z14, (i10 & 128) != 0 ? false : z15);
    }
}
