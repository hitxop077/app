package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.CWlPQz9u;
import androidx.compose.foundation.lazy.layout.Qq2TyU2J;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements XR9Xco {
    public int aXYSYCVY = -1;
    public Qq2TyU2J.AAnYcst eLbhX59K;
    public final int eszJ2B0a;
    public boolean zDWsfFRp;

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }

    @Override // androidx.compose.foundation.lazy.XR9Xco
    public void eLbhX59K(Jg4Z0Io9 jg4Z0Io9, float f10, Gyx10a gyx10a) {
        Qq2TyU2J.AAnYcst aAnYcst;
        Qq2TyU2J.AAnYcst aAnYcst2;
        Qq2TyU2J.AAnYcst aAnYcst3;
        if (gyx10a.rjljd6i().isEmpty()) {
            return;
        }
        boolean z10 = f10 < 0.0f;
        int index = z10 ? ((Bv3FS) CollectionsKt.last(gyx10a.rjljd6i())).getIndex() + 1 : ((Bv3FS) CollectionsKt.first(gyx10a.rjljd6i())).getIndex() - 1;
        if (index < 0 || index >= gyx10a.dUI84()) {
            return;
        }
        if (index != this.aXYSYCVY) {
            if (this.zDWsfFRp != z10 && (aAnYcst3 = this.eLbhX59K) != null) {
                aAnYcst3.cancel();
            }
            this.zDWsfFRp = z10;
            this.aXYSYCVY = index;
            this.eLbhX59K = jg4Z0Io9.eszJ2B0a(index);
        }
        if (!z10) {
            if (gyx10a.zDWsfFRp() - ((Bv3FS) CollectionsKt.first(gyx10a.rjljd6i())).eszJ2B0a() >= f10 || (aAnYcst = this.eLbhX59K) == null) {
                return;
            }
            aAnYcst.eszJ2B0a();
            return;
        }
        Bv3FS bv3FS = (Bv3FS) CollectionsKt.last(gyx10a.rjljd6i());
        if (((bv3FS.eszJ2B0a() + bv3FS.aXYSYCVY()) + gyx10a.oZ7qYn()) - gyx10a.ivfTYNl() >= (-f10) || (aAnYcst2 = this.eLbhX59K) == null) {
            return;
        }
        aAnYcst2.eszJ2B0a();
    }

    @Override // androidx.compose.foundation.lazy.XR9Xco
    public void eszJ2B0a(CWlPQz9u cWlPQz9u, int i10) {
        int i11 = this.eszJ2B0a;
        for (int i12 = 0; i12 < i11; i12++) {
            cWlPQz9u.eszJ2B0a(i10 + i12);
        }
    }

    @Override // androidx.compose.foundation.lazy.XR9Xco
    public void zDWsfFRp(Jg4Z0Io9 jg4Z0Io9, Gyx10a gyx10a) {
        if (this.aXYSYCVY == -1 || gyx10a.rjljd6i().isEmpty()) {
            return;
        }
        if (this.aXYSYCVY != (this.zDWsfFRp ? ((Bv3FS) CollectionsKt.last(gyx10a.rjljd6i())).getIndex() + 1 : ((Bv3FS) CollectionsKt.first(gyx10a.rjljd6i())).getIndex() - 1)) {
            this.aXYSYCVY = -1;
            Qq2TyU2J.AAnYcst aAnYcst = this.eLbhX59K;
            if (aAnYcst != null) {
                aAnYcst.cancel();
            }
            this.eLbhX59K = null;
        }
    }
}
