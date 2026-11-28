package androidx.compose.foundation.lazy;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public final AjKBk aXYSYCVY;
    public boolean eLbhX59K;
    public final AjKBk eszJ2B0a;
    public final androidx.compose.foundation.lazy.layout.ItX6BnZf ivfTYNl;
    public Object zDWsfFRp;

    public RkdvoZ(int i10, int i11) {
        this.eszJ2B0a = ANdw3bYe.eszJ2B0a(i10);
        this.aXYSYCVY = ANdw3bYe.eszJ2B0a(i11);
        this.ivfTYNl = new androidx.compose.foundation.lazy.layout.ItX6BnZf(i10, 30, 100);
    }

    public final androidx.compose.foundation.lazy.layout.ItX6BnZf aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final void dUI84(int i10, int i11) {
        if (i10 >= 0.0f) {
            ivfTYNl(i10);
            this.ivfTYNl.sMxPLer(i10);
            osx7Pl0E(i11);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + i10 + ')').toString());
        }
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public final void ivfTYNl(int i10) {
        this.eszJ2B0a.dUI84(i10);
    }

    public final void oZ7qYn(O5Z56VT6 o5z56vt6) {
        AXWzg4r aXWzg4rMTWLV = o5z56vt6.mTWLV();
        this.zDWsfFRp = aXWzg4rMTWLV != null ? aXWzg4rMTWLV.getKey() : null;
        if (this.eLbhX59K || o5z56vt6.dUI84() > 0) {
            this.eLbhX59K = true;
            int iRJCQt16 = o5z56vt6.rJCQt16();
            if (iRJCQt16 >= 0.0f) {
                AXWzg4r aXWzg4rMTWLV2 = o5z56vt6.mTWLV();
                dUI84(aXWzg4rMTWLV2 != null ? aXWzg4rMTWLV2.getIndex() : 0, iRJCQt16);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + iRJCQt16 + ')').toString());
            }
        }
    }

    public final void osx7Pl0E(int i10) {
        this.aXYSYCVY.dUI84(i10);
    }

    public final void rjljd6i(int i10) {
        if (i10 >= 0.0f) {
            osx7Pl0E(i10);
            return;
        }
        throw new IllegalStateException(("scrollOffset should be non-negative (" + i10 + ')').toString());
    }

    public final void zDWsfFRp(int i10, int i11) {
        dUI84(i10, i11);
        this.zDWsfFRp = null;
    }

    public final int zPJpxWz(VVpVRy vVpVRy, int i10) {
        int iEszJ2B0a = androidx.compose.foundation.lazy.layout.Jg4Z0Io9.eszJ2B0a(vVpVRy, this.zDWsfFRp, i10);
        if (i10 != iEszJ2B0a) {
            ivfTYNl(iEszJ2B0a);
            this.ivfTYNl.sMxPLer(i10);
        }
        return iEszJ2B0a;
    }
}
