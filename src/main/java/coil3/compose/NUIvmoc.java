package coil3.compose;

import androidx.compose.ui.graphics.CpUzy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc implements H8UuVVi, androidx.compose.foundation.layout.Lx1jI {
    public final N1vNRFSd aXYSYCVY;
    public final CpUzy dUI84;
    public final String eLbhX59K;
    public final androidx.compose.foundation.layout.Lx1jI eszJ2B0a;
    public final androidx.compose.ui.layout.Lx1jI ivfTYNl;
    public final boolean oZ7qYn;
    public final float osx7Pl0E;
    public final androidx.compose.ui.RFQ3AA8 zDWsfFRp;

    public NUIvmoc(androidx.compose.foundation.layout.Lx1jI lx1jI, N1vNRFSd n1vNRFSd, String str, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI2, float f10, CpUzy cpUzy, boolean z10) {
        this.eszJ2B0a = lx1jI;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = str;
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = lx1jI2;
        this.osx7Pl0E = f10;
        this.dUI84 = cpUzy;
        this.oZ7qYn = z10;
    }

    @Override // coil3.compose.H8UuVVi
    public CpUzy aXYSYCVY() {
        return this.dUI84;
    }

    @Override // androidx.compose.foundation.layout.Lx1jI
    public androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        return this.eszJ2B0a.dUI84(jqavh, rfq3aa8);
    }

    @Override // coil3.compose.H8UuVVi
    public N1vNRFSd eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, nUIvmoc.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, nUIvmoc.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, nUIvmoc.ivfTYNl) && Float.compare(this.osx7Pl0E, nUIvmoc.osx7Pl0E) == 0 && Intrinsics.areEqual(this.dUI84, nUIvmoc.dUI84) && this.oZ7qYn == nUIvmoc.oZ7qYn;
    }

    @Override // coil3.compose.H8UuVVi
    public float eszJ2B0a() {
        return this.osx7Pl0E;
    }

    @Override // coil3.compose.H8UuVVi
    public String getContentDescription() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + Float.hashCode(this.osx7Pl0E)) * 31;
        CpUzy cpUzy = this.dUI84;
        return ((iHashCode2 + (cpUzy != null ? cpUzy.hashCode() : 0)) * 31) + Boolean.hashCode(this.oZ7qYn);
    }

    @Override // coil3.compose.H8UuVVi
    public boolean mTWLV() {
        return this.oZ7qYn;
    }

    @Override // coil3.compose.H8UuVVi
    public androidx.compose.ui.layout.Lx1jI osx7Pl0E() {
        return this.ivfTYNl;
    }

    @Override // coil3.compose.H8UuVVi
    public androidx.compose.ui.RFQ3AA8 rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.eszJ2B0a + ", painter=" + this.aXYSYCVY + ", contentDescription=" + this.eLbhX59K + ", alignment=" + this.zDWsfFRp + ", contentScale=" + this.ivfTYNl + ", alpha=" + this.osx7Pl0E + ", colorFilter=" + this.dUI84 + ", clipToBounds=" + this.oZ7qYn + ")";
    }

    @Override // androidx.compose.foundation.layout.Lx1jI
    public androidx.compose.ui.JQAVH zPJpxWz(androidx.compose.ui.JQAVH jqavh) {
        return this.eszJ2B0a.zPJpxWz(jqavh);
    }
}
