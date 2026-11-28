package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.CWlPQz9u;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements IMpOqqn {
    public int aXYSYCVY = -1;
    public final androidx.compose.runtime.collection.AAnYcst eLbhX59K = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst[16], 0);
    public final int eszJ2B0a;
    public boolean zDWsfFRp;

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }

    @Override // androidx.compose.foundation.lazy.grid.IMpOqqn
    public void eLbhX59K(RkdvoZ rkdvoZ, float f10, O5Z56VT6 o5z56vt6) {
        int iZPJpxWz;
        int index;
        androidx.compose.runtime.collection.AAnYcst aAnYcst;
        int iBsO5Vo;
        androidx.compose.runtime.collection.AAnYcst aAnYcst2;
        int iBsO5Vo2;
        androidx.compose.runtime.collection.AAnYcst aAnYcst3;
        int iBsO5Vo3;
        if (o5z56vt6.rjljd6i().isEmpty()) {
            return;
        }
        int i10 = 0;
        boolean z10 = f10 < 0.0f;
        if (z10) {
            Lx1jI lx1jI = (Lx1jI) CollectionsKt.last(o5z56vt6.rjljd6i());
            iZPJpxWz = (o5z56vt6.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? lx1jI.zPJpxWz() : lx1jI.eszJ2B0a()) + 1;
            index = ((Lx1jI) CollectionsKt.last(o5z56vt6.rjljd6i())).getIndex() + 1;
        } else {
            Lx1jI lx1jI2 = (Lx1jI) CollectionsKt.first(o5z56vt6.rjljd6i());
            iZPJpxWz = (o5z56vt6.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? lx1jI2.zPJpxWz() : lx1jI2.eszJ2B0a()) - 1;
            index = ((Lx1jI) CollectionsKt.first(o5z56vt6.rjljd6i())).getIndex() - 1;
        }
        if (index < 0 || index >= o5z56vt6.dUI84()) {
            return;
        }
        if (iZPJpxWz != this.aXYSYCVY && iZPJpxWz >= 0) {
            if (this.zDWsfFRp != z10 && (iBsO5Vo3 = (aAnYcst3 = this.eLbhX59K).bsO5Vo()) > 0) {
                Object[] objArrOyaOvpOs = aAnYcst3.oyaOvpOs();
                int i11 = 0;
                do {
                    ((androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst) objArrOyaOvpOs[i11]).cancel();
                    i11++;
                } while (i11 < iBsO5Vo3);
            }
            this.zDWsfFRp = z10;
            this.aXYSYCVY = iZPJpxWz;
            this.eLbhX59K.q1ORKN();
            androidx.compose.runtime.collection.AAnYcst aAnYcst4 = this.eLbhX59K;
            aAnYcst4.dUI84(aAnYcst4.bsO5Vo(), rkdvoZ.eszJ2B0a(iZPJpxWz));
        }
        if (!z10) {
            if (o5z56vt6.zDWsfFRp() - androidx.compose.foundation.gestures.snapping.N1vNRFSd.eszJ2B0a((Lx1jI) CollectionsKt.first(o5z56vt6.rjljd6i()), o5z56vt6.eszJ2B0a()) >= f10 || (iBsO5Vo = (aAnYcst = this.eLbhX59K).bsO5Vo()) <= 0) {
                return;
            }
            Object[] objArrOyaOvpOs2 = aAnYcst.oyaOvpOs();
            do {
                ((androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst) objArrOyaOvpOs2[i10]).eszJ2B0a();
                i10++;
            } while (i10 < iBsO5Vo);
            return;
        }
        Lx1jI lx1jI3 = (Lx1jI) CollectionsKt.last(o5z56vt6.rjljd6i());
        if (((androidx.compose.foundation.gestures.snapping.N1vNRFSd.eszJ2B0a(lx1jI3, o5z56vt6.eszJ2B0a()) + androidx.compose.foundation.gestures.snapping.N1vNRFSd.aXYSYCVY(lx1jI3, o5z56vt6.eszJ2B0a())) + o5z56vt6.oZ7qYn()) - o5z56vt6.ivfTYNl() >= (-f10) || (iBsO5Vo2 = (aAnYcst2 = this.eLbhX59K).bsO5Vo()) <= 0) {
            return;
        }
        Object[] objArrOyaOvpOs3 = aAnYcst2.oyaOvpOs();
        do {
            ((androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst) objArrOyaOvpOs3[i10]).eszJ2B0a();
            i10++;
        } while (i10 < iBsO5Vo2);
    }

    @Override // androidx.compose.foundation.lazy.grid.IMpOqqn
    public void eszJ2B0a(CWlPQz9u cWlPQz9u, int i10) {
        int i11 = this.eszJ2B0a;
        for (int i12 = 0; i12 < i11; i12++) {
            cWlPQz9u.eszJ2B0a(i10 + i12);
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.IMpOqqn
    public void zDWsfFRp(RkdvoZ rkdvoZ, O5Z56VT6 o5z56vt6) {
        int iZPJpxWz;
        if (this.aXYSYCVY == -1 || o5z56vt6.rjljd6i().isEmpty()) {
            return;
        }
        if (this.zDWsfFRp) {
            Lx1jI lx1jI = (Lx1jI) CollectionsKt.last(o5z56vt6.rjljd6i());
            iZPJpxWz = (o5z56vt6.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? lx1jI.zPJpxWz() : lx1jI.eszJ2B0a()) + 1;
        } else {
            Lx1jI lx1jI2 = (Lx1jI) CollectionsKt.first(o5z56vt6.rjljd6i());
            iZPJpxWz = (o5z56vt6.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? lx1jI2.zPJpxWz() : lx1jI2.eszJ2B0a()) - 1;
        }
        if (this.aXYSYCVY != iZPJpxWz) {
            this.aXYSYCVY = -1;
            androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eLbhX59K;
            int iBsO5Vo = aAnYcst.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                int i10 = 0;
                do {
                    ((androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst) objArrOyaOvpOs[i10]).cancel();
                    i10++;
                } while (i10 < iBsO5Vo);
            }
            this.eLbhX59K.q1ORKN();
        }
    }
}
