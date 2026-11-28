package androidx.compose.foundation.layout;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.core.view.HTDmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements ANa7XE {
    public final int aXYSYCVY;
    public final String eLbhX59K;
    public final androidx.compose.runtime.FjjWA4N zDWsfFRp = AWBQ0Hz.ivfTYNl(xg1i86h.N1vNRFSd.ivfTYNl, null, 2, null);
    public final androidx.compose.runtime.FjjWA4N ivfTYNl = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);

    public LNd998w(int i10, String str) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = str;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        return ivfTYNl().aXYSYCVY;
    }

    public final void dUI84(boolean z10) {
        this.ivfTYNl.setValue(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eLbhX59K(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return ivfTYNl().eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && this.aXYSYCVY == ((LNd998w) obj).aXYSYCVY;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eszJ2B0a(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return ivfTYNl().eszJ2B0a;
    }

    public int hashCode() {
        return this.aXYSYCVY;
    }

    public final xg1i86h.N1vNRFSd ivfTYNl() {
        return (xg1i86h.N1vNRFSd) this.zDWsfFRp.getValue();
    }

    public final void oZ7qYn(HTDmd hTDmd, int i10) {
        if (i10 == 0 || (i10 & this.aXYSYCVY) != 0) {
            osx7Pl0E(hTDmd.osx7Pl0E(this.aXYSYCVY));
            dUI84(hTDmd.jAM6dcNA(this.aXYSYCVY));
        }
    }

    public final void osx7Pl0E(xg1i86h.N1vNRFSd n1vNRFSd) {
        this.zDWsfFRp.setValue(n1vNRFSd);
    }

    public String toString() {
        return this.eLbhX59K + '(' + ivfTYNl().eszJ2B0a + ", " + ivfTYNl().aXYSYCVY + ", " + ivfTYNl().eLbhX59K + ", " + ivfTYNl().zDWsfFRp + ')';
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        return ivfTYNl().zDWsfFRp;
    }
}
