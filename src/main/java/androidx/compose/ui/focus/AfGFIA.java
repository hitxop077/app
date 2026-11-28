package androidx.compose.ui.focus;

import androidx.collection.Kuh1mAB7;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA {
    public boolean eLbhX59K;
    public final androidx.collection.I1KGSb0S eszJ2B0a = Kuh1mAB7.zDWsfFRp();
    public final androidx.compose.runtime.collection.AAnYcst aXYSYCVY = new androidx.compose.runtime.collection.AAnYcst(new Function0[16], 0);

    public final void dUI84() {
        this.eszJ2B0a.rjljd6i();
        int i10 = 0;
        this.eLbhX59K = false;
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.aXYSYCVY;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            do {
                ((Function0) objArrOyaOvpOs[i10]).invoke();
                i10++;
            } while (i10 < iBsO5Vo);
        }
        this.aXYSYCVY.q1ORKN();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    public final void oZ7qYn() {
        androidx.collection.I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        Object[] objArr = i1KGSb0S.aXYSYCVY;
        long[] jArr = i1KGSb0S.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((FocusTargetNode) objArr[(i10 << 3) + i12]).ytuWpJ();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.eszJ2B0a.rjljd6i();
        this.eLbhX59K = false;
        this.aXYSYCVY.q1ORKN();
    }

    public final void osx7Pl0E() {
        this.eLbhX59K = true;
    }

    public final GMtmhHQ rjljd6i(FocusTargetNode focusTargetNode) {
        return (GMtmhHQ) this.eszJ2B0a.eLbhX59K(focusTargetNode);
    }

    public final void zPJpxWz(FocusTargetNode focusTargetNode, GMtmhHQ gMtmhHQ) {
        androidx.collection.I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        if (gMtmhHQ != null) {
            i1KGSb0S.rtsRj(focusTargetNode, gMtmhHQ);
        } else {
            hery3p.MY3jR.eLbhX59K("requires a non-null focus state");
            throw new KotlinNothingValueException();
        }
    }
}
