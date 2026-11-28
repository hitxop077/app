package androidx.compose.foundation.pager;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.BcXKTU;
import androidx.compose.runtime.IvVqPzQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi {
    public final AjKBk aXYSYCVY;
    public final BcXKTU eLbhX59K;
    public final AliKj1I eszJ2B0a;
    public Object ivfTYNl;
    public final androidx.compose.foundation.lazy.layout.ItX6BnZf osx7Pl0E;
    public boolean zDWsfFRp;

    public H8UuVVi(int i10, float f10, AliKj1I aliKj1I) {
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = ANdw3bYe.eszJ2B0a(i10);
        this.eLbhX59K = IvVqPzQ.eszJ2B0a(f10);
        this.osx7Pl0E = new androidx.compose.foundation.lazy.layout.ItX6BnZf(i10, 30, 100);
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    public final void dUI84(int i10) {
        this.aXYSYCVY.dUI84(i10);
    }

    public final float eLbhX59K() {
        return this.eLbhX59K.eszJ2B0a();
    }

    public final void eszJ2B0a(int i10) {
        oZ7qYn(eLbhX59K() + (this.eszJ2B0a.egsKh() == 0 ? 0.0f : i10 / this.eszJ2B0a.egsKh()));
    }

    public final int ivfTYNl(NUIvmoc nUIvmoc, int i10) {
        int iEszJ2B0a = androidx.compose.foundation.lazy.layout.Jg4Z0Io9.eszJ2B0a(nUIvmoc, this.ivfTYNl, i10);
        if (i10 != iEszJ2B0a) {
            dUI84(iEszJ2B0a);
            this.osx7Pl0E.sMxPLer(i10);
        }
        return iEszJ2B0a;
    }

    public final void oZ7qYn(float f10) {
        this.eLbhX59K.mTWLV(f10);
    }

    public final void osx7Pl0E(int i10, float f10) {
        rjljd6i(i10, f10);
        this.ivfTYNl = null;
    }

    public final void qLLw0g(JmXmcSi jmXmcSi) {
        N1vNRFSd n1vNRFSdYxejkub = jmXmcSi.yxejkub();
        this.ivfTYNl = n1vNRFSdYxejkub != null ? n1vNRFSdYxejkub.zDWsfFRp() : null;
        if (this.zDWsfFRp || !jmXmcSi.zPJpxWz().isEmpty()) {
            this.zDWsfFRp = true;
            N1vNRFSd n1vNRFSdYxejkub2 = jmXmcSi.yxejkub();
            rjljd6i(n1vNRFSdYxejkub2 != null ? n1vNRFSdYxejkub2.getIndex() : 0, jmXmcSi.mTWLV());
        }
    }

    public final void rjljd6i(int i10, float f10) {
        dUI84(i10);
        this.osx7Pl0E.sMxPLer(i10);
        oZ7qYn(f10);
    }

    public final androidx.compose.foundation.lazy.layout.ItX6BnZf zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final void zPJpxWz(float f10) {
        oZ7qYn(f10);
    }
}
