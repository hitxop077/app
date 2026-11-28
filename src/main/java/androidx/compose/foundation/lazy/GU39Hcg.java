package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.D4KLUvX;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements androidx.compose.foundation.lazy.layout.VVpVRy {
    public final int aXYSYCVY;
    public final PGzD6265 eszJ2B0a;

    public GU39Hcg(PGzD6265 pGzD6265, int i10) {
        this.eszJ2B0a = pGzD6265;
        this.aXYSYCVY = i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int aXYSYCVY() {
        return Math.max(0, this.eszJ2B0a.rtsRj() - this.aXYSYCVY);
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public boolean eLbhX59K() {
        return !this.eszJ2B0a.c1pvtY().rjljd6i().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public void eszJ2B0a() {
        D4KLUvX d4KLUvXGA0EO = this.eszJ2B0a.gA0EO();
        if (d4KLUvXGA0EO != null) {
            d4KLUvXGA0EO.osx7Pl0E();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int getItemCount() {
        return this.eszJ2B0a.c1pvtY().dUI84();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int zDWsfFRp() {
        return Math.min(getItemCount() - 1, ((Bv3FS) CollectionsKt.last(this.eszJ2B0a.c1pvtY().rjljd6i())).getIndex() + this.aXYSYCVY);
    }
}
