package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final VVpVRy aXYSYCVY = new VVpVRy();
    public final androidx.collection.GMtmhHQ eLbhX59K = new androidx.collection.GMtmhHQ(10);
    public final androidx.compose.ui.layout.Jg4Z0Io9 eszJ2B0a;

    public XbU7b(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.eszJ2B0a = jg4Z0Io9;
    }

    public final void aXYSYCVY() {
        this.aXYSYCVY.eLbhX59K();
    }

    public final boolean eLbhX59K(W7Cnq5 w7Cnq5, boolean z10) {
        if (this.aXYSYCVY.eszJ2B0a(w7Cnq5.aXYSYCVY(), this.eszJ2B0a, w7Cnq5, z10)) {
            return this.aXYSYCVY.ivfTYNl(w7Cnq5) || this.aXYSYCVY.osx7Pl0E(w7Cnq5.aXYSYCVY(), this.eszJ2B0a, w7Cnq5, z10);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    public final void eszJ2B0a(long j10, List list, boolean z10) {
        androidx.collection.GMtmhHQ gMtmhHQ;
        Object objAXYSYCVY;
        Object obj;
        VVpVRy vVpVRy = this.aXYSYCVY;
        this.eLbhX59K.dUI84();
        int size = list.size();
        boolean z11 = true;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.JQAVH.RFQ3AA8) list.get(i10);
            if (z11) {
                androidx.compose.runtime.collection.AAnYcst aAnYcstDUI84 = vVpVRy.dUI84();
                int iBsO5Vo = aAnYcstDUI84.bsO5Vo();
                if (iBsO5Vo <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArrOyaOvpOs = aAnYcstDUI84.oyaOvpOs();
                int i11 = 0;
                while (true) {
                    obj = objArrOyaOvpOs[i11];
                    if (Intrinsics.areEqual(((Bv3FS) obj).qLLw0g(), rfq3aa8)) {
                        break;
                    }
                    i11++;
                    if (i11 >= iBsO5Vo) {
                        obj = null;
                        break;
                    }
                }
                Bv3FS bv3FS = (Bv3FS) obj;
                if (bv3FS != null) {
                    bv3FS.uYRSwDm();
                    bv3FS.q1ORKN().aXYSYCVY(j10);
                    androidx.collection.GMtmhHQ gMtmhHQ2 = this.eLbhX59K;
                    Object objAXYSYCVY2 = gMtmhHQ2.aXYSYCVY(j10);
                    if (objAXYSYCVY2 == null) {
                        objAXYSYCVY2 = new androidx.collection.AfGFIA(0, 1, null);
                        gMtmhHQ2.yxejkub(j10, objAXYSYCVY2);
                    }
                    ((androidx.collection.AfGFIA) objAXYSYCVY2).ivfTYNl(bv3FS);
                    vVpVRy = bv3FS;
                } else {
                    z11 = false;
                    Bv3FS bv3FS2 = new Bv3FS(rfq3aa8);
                    bv3FS2.q1ORKN().aXYSYCVY(j10);
                    gMtmhHQ = this.eLbhX59K;
                    objAXYSYCVY = gMtmhHQ.aXYSYCVY(j10);
                    if (objAXYSYCVY == null) {
                        objAXYSYCVY = new androidx.collection.AfGFIA(0, 1, null);
                        gMtmhHQ.yxejkub(j10, objAXYSYCVY);
                    }
                    ((androidx.collection.AfGFIA) objAXYSYCVY).ivfTYNl(bv3FS2);
                    vVpVRy.dUI84().eLbhX59K(bv3FS2);
                    vVpVRy = bv3FS2;
                }
            } else {
                Bv3FS bv3FS3 = new Bv3FS(rfq3aa8);
                bv3FS3.q1ORKN().aXYSYCVY(j10);
                gMtmhHQ = this.eLbhX59K;
                objAXYSYCVY = gMtmhHQ.aXYSYCVY(j10);
                if (objAXYSYCVY == null) {
                    objAXYSYCVY = new androidx.collection.AfGFIA(0, 1, null);
                    gMtmhHQ.yxejkub(j10, objAXYSYCVY);
                }
                ((androidx.collection.AfGFIA) objAXYSYCVY).ivfTYNl(bv3FS3);
                vVpVRy.dUI84().eLbhX59K(bv3FS3);
                vVpVRy = bv3FS3;
            }
        }
        if (!z10) {
            return;
        }
        androidx.collection.GMtmhHQ gMtmhHQ3 = this.eLbhX59K;
        long[] jArr = gMtmhHQ3.aXYSYCVY;
        Object[] objArr = gMtmhHQ3.eLbhX59K;
        long[] jArr2 = gMtmhHQ3.eszJ2B0a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j11 = jArr2[i12];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j11) < 128) {
                        int i15 = (i12 << 3) + i14;
                        osx7Pl0E(jArr[i15], (androidx.collection.AfGFIA) objArr[i15]);
                    }
                    j11 >>= 8;
                }
                if (i13 != 8) {
                    return;
                }
            }
            if (i12 == length) {
                return;
            } else {
                i12++;
            }
        }
    }

    public final void ivfTYNl() {
        this.aXYSYCVY.oZ7qYn();
    }

    public final void osx7Pl0E(long j10, androidx.collection.AfGFIA afGFIA) {
        this.aXYSYCVY.rjljd6i(j10, afGFIA);
    }

    public final void zDWsfFRp() {
        this.aXYSYCVY.zDWsfFRp();
        aXYSYCVY();
    }
}
