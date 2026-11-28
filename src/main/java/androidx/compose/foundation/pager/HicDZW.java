package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.D4KLUvX;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements androidx.compose.foundation.lazy.layout.VVpVRy {
    public final int aXYSYCVY;
    public final AliKj1I eszJ2B0a;

    public HicDZW(AliKj1I aliKj1I, int i10) {
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int aXYSYCVY() {
        return Math.max(0, this.eszJ2B0a.eImdmIyv() - this.aXYSYCVY);
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public boolean eLbhX59K() {
        return !this.eszJ2B0a.wtGiK9b().zPJpxWz().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public void eszJ2B0a() {
        D4KLUvX d4KLUvXANB31q = this.eszJ2B0a.aNB31q();
        if (d4KLUvXANB31q != null) {
            d4KLUvXANB31q.osx7Pl0E();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int getItemCount() {
        return this.eszJ2B0a.fk0tr();
    }

    @Override // androidx.compose.foundation.lazy.layout.VVpVRy
    public int zDWsfFRp() {
        return Math.min(getItemCount() - 1, ((XbU7b) CollectionsKt.last(this.eszJ2B0a.wtGiK9b().zPJpxWz())).getIndex() + this.aXYSYCVY);
    }
}
