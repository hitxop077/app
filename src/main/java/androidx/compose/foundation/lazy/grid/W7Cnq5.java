package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.D4KLUvX;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements androidx.compose.foundation.lazy.layout.VVpVRy {
    public final AfGFIA eszJ2B0a;

    public W7Cnq5(AfGFIA afGFIA) {
        this.eszJ2B0a = afGFIA;
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int aXYSYCVY() {
        return this.eszJ2B0a.jAM6dcNA();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public boolean eLbhX59K() {
        return !this.eszJ2B0a.bsO5Vo().rjljd6i().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public void eszJ2B0a() {
        D4KLUvX d4KLUvXWtGiK9b = this.eszJ2B0a.wtGiK9b();
        if (d4KLUvXWtGiK9b != null) {
            d4KLUvXWtGiK9b.osx7Pl0E();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int getItemCount() {
        return this.eszJ2B0a.bsO5Vo().dUI84();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int zDWsfFRp() {
        return ((Lx1jI) CollectionsKt.last(this.eszJ2B0a.bsO5Vo().rjljd6i())).getIndex();
    }
}
