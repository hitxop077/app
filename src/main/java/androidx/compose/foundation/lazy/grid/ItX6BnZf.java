package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf {
    public final AjKBk aXYSYCVY;
    public boolean eLbhX59K;
    public final AjKBk eszJ2B0a;
    public final androidx.compose.foundation.lazy.layout.ItX6BnZf ivfTYNl;
    public Object zDWsfFRp;

    public ItX6BnZf(int i10, int i11) {
        this.eszJ2B0a = ANdw3bYe.eszJ2B0a(i10);
        this.aXYSYCVY = ANdw3bYe.eszJ2B0a(i11);
        this.ivfTYNl = new androidx.compose.foundation.lazy.layout.ItX6BnZf(i10, 90, 200);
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

    public final void oZ7qYn(JmXmcSi jmXmcSi) {
        Jg4Z0Io9[] jg4Z0Io9ArrAXYSYCVY;
        Jg4Z0Io9 jg4Z0Io9;
        Jg4Z0Io9[] jg4Z0Io9ArrAXYSYCVY2;
        Jg4Z0Io9 jg4Z0Io10;
        H8UuVVi h8UuVViUYRSwDm = jmXmcSi.uYRSwDm();
        this.zDWsfFRp = (h8UuVViUYRSwDm == null || (jg4Z0Io9ArrAXYSYCVY2 = h8UuVViUYRSwDm.aXYSYCVY()) == null || (jg4Z0Io10 = (Jg4Z0Io9) ArraysKt.firstOrNull(jg4Z0Io9ArrAXYSYCVY2)) == null) ? null : jg4Z0Io10.getKey();
        if (this.eLbhX59K || jmXmcSi.dUI84() > 0) {
            this.eLbhX59K = true;
            int iYxejkub = jmXmcSi.yxejkub();
            if (iYxejkub >= 0.0f) {
                H8UuVVi h8UuVViUYRSwDm2 = jmXmcSi.uYRSwDm();
                dUI84((h8UuVViUYRSwDm2 == null || (jg4Z0Io9ArrAXYSYCVY = h8UuVViUYRSwDm2.aXYSYCVY()) == null || (jg4Z0Io9 = (Jg4Z0Io9) ArraysKt.firstOrNull(jg4Z0Io9ArrAXYSYCVY)) == null) ? 0 : jg4Z0Io9.getIndex(), iYxejkub);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + iYxejkub + ')').toString());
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

    public final int zPJpxWz(Bv3FS bv3FS, int i10) {
        int iEszJ2B0a = androidx.compose.foundation.lazy.layout.Jg4Z0Io9.eszJ2B0a(bv3FS, this.zDWsfFRp, i10);
        if (i10 != iEszJ2B0a) {
            ivfTYNl(iEszJ2B0a);
            this.ivfTYNl.sMxPLer(i10);
        }
        return iEszJ2B0a;
    }
}
