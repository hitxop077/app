package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.Db8eU7XV;
import androidx.compose.ui.node.Wg91SLQ;
import androidx.compose.ui.node.ZIAa4n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends VVpVRy {
    public U080F dUI84;
    public final androidx.compose.ui.JQAVH.RFQ3AA8 eLbhX59K;
    public boolean oZ7qYn;
    public androidx.compose.ui.layout.Jg4Z0Io9 osx7Pl0E;
    public final ukcyk.AAnYcst zDWsfFRp = new ukcyk.AAnYcst();
    public final androidx.collection.Jg4Z0Io9 ivfTYNl = new androidx.collection.Jg4Z0Io9(2);
    public boolean rjljd6i = true;
    public boolean zPJpxWz = true;

    public Bv3FS(androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = rfq3aa8;
    }

    @Override // androidx.compose.ui.input.pointer.VVpVRy
    public void aXYSYCVY(W7Cnq5 w7Cnq5) {
        super.aXYSYCVY(w7Cnq5);
        U080F u080f = this.dUI84;
        if (u080f == null) {
            return;
        }
        this.oZ7qYn = this.rjljd6i;
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            IMpOqqn iMpOqqn = (IMpOqqn) listELbhX59K.get(i10);
            boolean zRjljd6i = iMpOqqn.rjljd6i();
            boolean zEszJ2B0a = w7Cnq5.eszJ2B0a(iMpOqqn.osx7Pl0E());
            boolean z10 = this.rjljd6i;
            if ((!zRjljd6i && !zEszJ2B0a) || (!zRjljd6i && !z10)) {
                this.zDWsfFRp.rjljd6i(iMpOqqn.osx7Pl0E());
            }
        }
        this.rjljd6i = false;
        this.zPJpxWz = O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), O5Z56VT6.eszJ2B0a.aXYSYCVY());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0255  */
    /* JADX WARN: Code duplicated, block: B:104:0x0263  */
    /* JADX WARN: Code duplicated, block: B:95:0x0235  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    @Override // androidx.compose.ui.input.pointer.VVpVRy
    public boolean eszJ2B0a(androidx.collection.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10, W7Cnq5 w7Cnq5, boolean z10) {
        Object obj;
        boolean z11;
        int iOsx7Pl0E;
        O5Z56VT6.MY3jR mY3jR;
        boolean z12;
        int i10;
        boolean zEszJ2B0a = super.eszJ2B0a(jg4Z0Io9, jg4Z0Io10, w7Cnq5, z10);
        boolean z13 = true;
        if (!this.eLbhX59K.aaT6EaG()) {
            return true;
        }
        ?? DUI84 = this.eLbhX59K;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
        ?? aAnYcst = 0;
        while (DUI84 != 0) {
            if (DUI84 instanceof Wg91SLQ) {
                this.osx7Pl0E = ZIAa4n.eszJ2B0a((Wg91SLQ) DUI84);
            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                int i11 = 0;
                DUI84 = DUI84;
                aAnYcst = aAnYcst;
                while (rfq3aa8AJzbOa5L != null) {
                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                        i11++;
                        aAnYcst = aAnYcst;
                        if (i11 == 1) {
                            DUI84 = rfq3aa8AJzbOa5L;
                        } else {
                            if (aAnYcst == 0) {
                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                            }
                            if (DUI84 != 0) {
                                aAnYcst.eLbhX59K(DUI84);
                                DUI84 = 0;
                            }
                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                        }
                    }
                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                    DUI84 = DUI84;
                    aAnYcst = aAnYcst;
                }
                if (i11 == 1) {
                }
            }
            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
        }
        int i12 = 0;
        for (int iMTWLV = jg4Z0Io9.mTWLV(); i12 < iMTWLV; iMTWLV = iMTWLV) {
            long jOZ7qYn = jg4Z0Io9.oZ7qYn(i12);
            IMpOqqn iMpOqqn = (IMpOqqn) jg4Z0Io9.rJCQt16(i12);
            if (this.zDWsfFRp.zDWsfFRp(jOZ7qYn)) {
                boolean z14 = z13;
                int i13 = i12;
                long jQLLw0g = iMpOqqn.qLLw0g();
                z12 = z14;
                long jOZ7qYn2 = iMpOqqn.oZ7qYn();
                if (fu36n3.W7Cnq5.mTWLV(jQLLw0g) && fu36n3.W7Cnq5.mTWLV(jOZ7qYn2)) {
                    ArrayList arrayList = new ArrayList(iMpOqqn.ivfTYNl().size());
                    List listIvfTYNl = iMpOqqn.ivfTYNl();
                    int size = listIvfTYNl.size();
                    int i14 = 0;
                    while (i14 < size) {
                        N1vNRFSd n1vNRFSd = (N1vNRFSd) listIvfTYNl.get(i14);
                        int i15 = size;
                        int i16 = i14;
                        long jAXYSYCVY = n1vNRFSd.aXYSYCVY();
                        if (fu36n3.W7Cnq5.mTWLV(jAXYSYCVY)) {
                            long jELbhX59K = n1vNRFSd.eLbhX59K();
                            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io11 = this.osx7Pl0E;
                            Intrinsics.checkNotNull(jg4Z0Io11);
                            arrayList.add(new N1vNRFSd(jELbhX59K, jg4Z0Io11.bzHsCEa(jg4Z0Io10, jAXYSYCVY), n1vNRFSd.eszJ2B0a(), null));
                        }
                        i14 = i16 + 1;
                        size = i15;
                        i13 = i13;
                    }
                    i10 = i13;
                    androidx.collection.Jg4Z0Io9 jg4Z0Io12 = this.ivfTYNl;
                    androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io13 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(jg4Z0Io13);
                    long jBzHsCEa = jg4Z0Io13.bzHsCEa(jg4Z0Io10, jQLLw0g);
                    androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io14 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(jg4Z0Io14);
                    jg4Z0Io12.rjljd6i(jOZ7qYn, IMpOqqn.eLbhX59K(iMpOqqn, 0L, 0L, jg4Z0Io14.bzHsCEa(jg4Z0Io10, jOZ7qYn2), false, 0L, jBzHsCEa, false, 0, arrayList, 0L, 731, null));
                } else {
                    i10 = i13;
                }
            } else {
                z12 = z13;
                i10 = i12;
            }
            i12 = i10 + 1;
            z13 = z12;
            zEszJ2B0a = zEszJ2B0a;
        }
        boolean z15 = zEszJ2B0a;
        boolean z16 = z13;
        if (this.ivfTYNl.osx7Pl0E()) {
            this.zDWsfFRp.eLbhX59K();
            dUI84().q1ORKN();
            return z16;
        }
        int iOsx7Pl0E2 = this.zDWsfFRp.osx7Pl0E();
        while (true) {
            iOsx7Pl0E2--;
            if (-1 >= iOsx7Pl0E2) {
                break;
            }
            if (!jg4Z0Io9.eLbhX59K(this.zDWsfFRp.ivfTYNl(iOsx7Pl0E2))) {
                this.zDWsfFRp.zPJpxWz(iOsx7Pl0E2);
            }
        }
        ArrayList arrayList2 = new ArrayList(this.ivfTYNl.mTWLV());
        int iMTWLV2 = this.ivfTYNl.mTWLV();
        for (int i17 = 0; i17 < iMTWLV2; i17++) {
            arrayList2.add(this.ivfTYNl.rJCQt16(i17));
        }
        U080F u080f = new U080F(arrayList2, w7Cnq5);
        List listELbhX59K = u080f.eLbhX59K();
        int size2 = listELbhX59K.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                obj = null;
                break;
            }
            Object obj2 = listELbhX59K.get(i18);
            if (w7Cnq5.eszJ2B0a(((IMpOqqn) obj2).osx7Pl0E())) {
                obj = obj2;
                break;
            }
            i18++;
        }
        IMpOqqn iMpOqqn2 = (IMpOqqn) obj;
        if (iMpOqqn2 != null) {
            if (z10) {
                z11 = false;
                if (!this.rjljd6i && (iMpOqqn2.rjljd6i() || iMpOqqn2.q1ORKN())) {
                    androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io15 = this.osx7Pl0E;
                    Intrinsics.checkNotNull(jg4Z0Io15);
                    this.rjljd6i = !VI3TfJlk.ivfTYNl(iMpOqqn2, jg4Z0Io15.aXYSYCVY());
                }
            } else {
                z11 = false;
                this.rjljd6i = false;
            }
            if (this.rjljd6i != this.oZ7qYn) {
                int iOsx7Pl0E3 = u080f.osx7Pl0E();
                O5Z56VT6.MY3jR mY3jR2 = O5Z56VT6.eszJ2B0a;
                if (O5Z56VT6.rjljd6i(iOsx7Pl0E3, mY3jR2.eLbhX59K()) || O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), mY3jR2.eszJ2B0a()) || O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), mY3jR2.aXYSYCVY())) {
                    u080f.dUI84(this.rjljd6i ? mY3jR2.eszJ2B0a() : mY3jR2.aXYSYCVY());
                } else {
                    iOsx7Pl0E = u080f.osx7Pl0E();
                    mY3jR = O5Z56VT6.eszJ2B0a;
                    if (!O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.eszJ2B0a()) && this.oZ7qYn && !this.zPJpxWz) {
                        u080f.dUI84(mY3jR.eLbhX59K());
                    } else if (O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), mY3jR.aXYSYCVY()) && this.rjljd6i && iMpOqqn2.rjljd6i()) {
                        u080f.dUI84(mY3jR.eLbhX59K());
                    }
                }
            } else {
                iOsx7Pl0E = u080f.osx7Pl0E();
                mY3jR = O5Z56VT6.eszJ2B0a;
                if (!O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.eszJ2B0a())) {
                    if (O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), mY3jR.aXYSYCVY())) {
                        u080f.dUI84(mY3jR.eLbhX59K());
                    }
                } else if (O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), mY3jR.aXYSYCVY())) {
                    u080f.dUI84(mY3jR.eLbhX59K());
                }
            }
        } else {
            z11 = false;
        }
        boolean z17 = (z15 || !O5Z56VT6.rjljd6i(u080f.osx7Pl0E(), O5Z56VT6.eszJ2B0a.eLbhX59K()) || uTIfLNK0(this.dUI84, u080f)) ? z16 : z11;
        this.dUI84 = u080f;
        return z17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.compose.ui.input.pointer.VVpVRy
    public boolean ivfTYNl(W7Cnq5 w7Cnq5) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstDUI84;
        int iBsO5Vo;
        boolean z10 = false;
        int i10 = 0;
        z10 = false;
        if (!this.ivfTYNl.osx7Pl0E() && this.eLbhX59K.aaT6EaG()) {
            U080F u080f = this.dUI84;
            Intrinsics.checkNotNull(u080f);
            androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9 = this.osx7Pl0E;
            Intrinsics.checkNotNull(jg4Z0Io9);
            long jAXYSYCVY = jg4Z0Io9.aXYSYCVY();
            ?? DUI84 = this.eLbhX59K;
            int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
            ?? aAnYcst = 0;
            while (DUI84 != 0) {
                if (DUI84 instanceof Wg91SLQ) {
                    ((Wg91SLQ) DUI84).k85yoboL(u080f, Gyx10a.Final, jAXYSYCVY);
                } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                    int i11 = 0;
                    DUI84 = DUI84;
                    aAnYcst = aAnYcst;
                    while (rfq3aa8AJzbOa5L != null) {
                        if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                            i11++;
                            aAnYcst = aAnYcst;
                            if (i11 == 1) {
                                DUI84 = rfq3aa8AJzbOa5L;
                            } else {
                                if (aAnYcst == 0) {
                                    aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (DUI84 != 0) {
                                    aAnYcst.eLbhX59K(DUI84);
                                    DUI84 = 0;
                                }
                                aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                            }
                        }
                        rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                        DUI84 = DUI84;
                        aAnYcst = aAnYcst;
                    }
                    if (i11 == 1) {
                    }
                }
                DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
            }
            if (this.eLbhX59K.aaT6EaG() && (iBsO5Vo = (aAnYcstDUI84 = dUI84()).bsO5Vo()) > 0) {
                Object[] objArrOyaOvpOs = aAnYcstDUI84.oyaOvpOs();
                do {
                    ((Bv3FS) objArrOyaOvpOs[i10]).ivfTYNl(w7Cnq5);
                    i10++;
                } while (i10 < iBsO5Vo);
            }
            z10 = true;
        }
        aXYSYCVY(w7Cnq5);
        zPJpxWz();
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r14v4, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.compose.ui.input.pointer.VVpVRy
    public boolean osx7Pl0E(androidx.collection.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10, W7Cnq5 w7Cnq5, boolean z10) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstDUI84;
        int iBsO5Vo;
        if (this.ivfTYNl.osx7Pl0E() || !this.eLbhX59K.aaT6EaG()) {
            return false;
        }
        U080F u080f = this.dUI84;
        Intrinsics.checkNotNull(u080f);
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io11 = this.osx7Pl0E;
        Intrinsics.checkNotNull(jg4Z0Io11);
        long jAXYSYCVY = jg4Z0Io11.aXYSYCVY();
        ?? DUI84 = this.eLbhX59K;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
        ?? aAnYcst = 0;
        while (DUI84 != 0) {
            if (DUI84 instanceof Wg91SLQ) {
                ((Wg91SLQ) DUI84).k85yoboL(u080f, Gyx10a.Initial, jAXYSYCVY);
            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                int i10 = 0;
                DUI84 = DUI84;
                aAnYcst = aAnYcst;
                while (rfq3aa8AJzbOa5L != null) {
                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                        i10++;
                        aAnYcst = aAnYcst;
                        if (i10 == 1) {
                            DUI84 = rfq3aa8AJzbOa5L;
                        } else {
                            if (aAnYcst == 0) {
                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                            }
                            if (DUI84 != 0) {
                                aAnYcst.eLbhX59K(DUI84);
                                DUI84 = 0;
                            }
                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                        }
                    }
                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                    DUI84 = DUI84;
                    aAnYcst = aAnYcst;
                }
                if (i10 == 1) {
                }
            }
            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
        }
        if (this.eLbhX59K.aaT6EaG() && (iBsO5Vo = (aAnYcstDUI84 = dUI84()).bsO5Vo()) > 0) {
            Object[] objArrOyaOvpOs = aAnYcstDUI84.oyaOvpOs();
            int i11 = 0;
            do {
                Bv3FS bv3FS = (Bv3FS) objArrOyaOvpOs[i11];
                androidx.collection.Jg4Z0Io9 jg4Z0Io12 = this.ivfTYNl;
                androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io13 = this.osx7Pl0E;
                Intrinsics.checkNotNull(jg4Z0Io13);
                bv3FS.osx7Pl0E(jg4Z0Io12, jg4Z0Io13, w7Cnq5, z10);
                i11++;
            } while (i11 < iBsO5Vo);
        }
        if (this.eLbhX59K.aaT6EaG()) {
            ?? DUI85 = this.eLbhX59K;
            int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(16);
            ?? aAnYcst2 = 0;
            while (DUI85 != 0) {
                if (DUI85 instanceof Wg91SLQ) {
                    ((Wg91SLQ) DUI85).k85yoboL(u080f, Gyx10a.Main, jAXYSYCVY);
                } else if ((DUI85.lRish() & iEszJ2B0a2) != 0 && (DUI85 instanceof androidx.compose.ui.node.VVpVRy)) {
                    androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L2 = ((androidx.compose.ui.node.VVpVRy) DUI85).aJzbOa5L();
                    int i12 = 0;
                    aAnYcst2 = aAnYcst2;
                    DUI85 = DUI85;
                    while (rfq3aa8AJzbOa5L2 != null) {
                        if ((rfq3aa8AJzbOa5L2.lRish() & iEszJ2B0a2) != 0) {
                            i12++;
                            aAnYcst2 = aAnYcst2;
                            if (i12 == 1) {
                                DUI85 = rfq3aa8AJzbOa5L2;
                            } else {
                                if (aAnYcst2 == 0) {
                                    aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                                }
                                if (DUI85 != 0) {
                                    aAnYcst2.eLbhX59K(DUI85);
                                    DUI85 = 0;
                                }
                                aAnYcst2.eLbhX59K(rfq3aa8AJzbOa5L2);
                            }
                        }
                        rfq3aa8AJzbOa5L2 = rfq3aa8AJzbOa5L2.fxjjp3L();
                        aAnYcst2 = aAnYcst2;
                        DUI85 = DUI85;
                    }
                    if (i12 == 1) {
                    }
                }
                DUI85 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst2);
            }
        }
        return true;
    }

    public final ukcyk.AAnYcst q1ORKN() {
        return this.zDWsfFRp;
    }

    public final androidx.compose.ui.JQAVH.RFQ3AA8 qLLw0g() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.ui.input.pointer.VVpVRy
    public void rjljd6i(long j10, androidx.collection.AfGFIA afGFIA) {
        if (this.zDWsfFRp.zDWsfFRp(j10) && !afGFIA.eszJ2B0a(this)) {
            this.zDWsfFRp.oZ7qYn(j10);
            this.ivfTYNl.uTIfLNK0(j10);
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcstDUI84 = dUI84();
        int iBsO5Vo = aAnYcstDUI84.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstDUI84.oyaOvpOs();
            int i10 = 0;
            do {
                ((Bv3FS) objArrOyaOvpOs[i10]).rjljd6i(j10, afGFIA);
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public String toString() {
        return "Node(pointerInputFilter=" + this.eLbhX59K + ", children=" + dUI84() + ", pointerIds=" + this.zDWsfFRp + ')';
    }

    public final boolean uTIfLNK0(U080F u080f, U080F u080f2) {
        if (u080f == null || u080f.eLbhX59K().size() != u080f2.eLbhX59K().size()) {
            return true;
        }
        int size = u080f2.eLbhX59K().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!fu36n3.W7Cnq5.zPJpxWz(((IMpOqqn) u080f.eLbhX59K().get(i10)).oZ7qYn(), ((IMpOqqn) u080f2.eLbhX59K().get(i10)).oZ7qYn())) {
                return true;
            }
        }
        return false;
    }

    public final void uYRSwDm() {
        this.rjljd6i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.ui.JQAVH$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.AAnYcst] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // androidx.compose.ui.input.pointer.VVpVRy
    public void zDWsfFRp() {
        androidx.compose.runtime.collection.AAnYcst aAnYcstDUI84 = dUI84();
        int iBsO5Vo = aAnYcstDUI84.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstDUI84.oyaOvpOs();
            int i10 = 0;
            do {
                ((Bv3FS) objArrOyaOvpOs[i10]).zDWsfFRp();
                i10++;
            } while (i10 < iBsO5Vo);
        }
        ?? DUI84 = this.eLbhX59K;
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(16);
        ?? aAnYcst = 0;
        while (DUI84 != 0) {
            if (DUI84 instanceof Wg91SLQ) {
                ((Wg91SLQ) DUI84).ax4dV();
            } else if ((DUI84.lRish() & iEszJ2B0a) != 0 && (DUI84 instanceof androidx.compose.ui.node.VVpVRy)) {
                androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8AJzbOa5L = ((androidx.compose.ui.node.VVpVRy) DUI84).aJzbOa5L();
                int i11 = 0;
                DUI84 = DUI84;
                aAnYcst = aAnYcst;
                while (rfq3aa8AJzbOa5L != null) {
                    if ((rfq3aa8AJzbOa5L.lRish() & iEszJ2B0a) != 0) {
                        i11++;
                        aAnYcst = aAnYcst;
                        if (i11 == 1) {
                            DUI84 = rfq3aa8AJzbOa5L;
                        } else {
                            if (aAnYcst == 0) {
                                aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH.RFQ3AA8[16], 0);
                            }
                            if (DUI84 != 0) {
                                aAnYcst.eLbhX59K(DUI84);
                                DUI84 = 0;
                            }
                            aAnYcst.eLbhX59K(rfq3aa8AJzbOa5L);
                        }
                    }
                    rfq3aa8AJzbOa5L = rfq3aa8AJzbOa5L.fxjjp3L();
                    DUI84 = DUI84;
                    aAnYcst = aAnYcst;
                }
                if (i11 == 1) {
                }
            }
            DUI84 = androidx.compose.ui.node.Lx1jI.dUI84(aAnYcst);
        }
    }

    public final void zPJpxWz() {
        this.ivfTYNl.eszJ2B0a();
        this.osx7Pl0E = null;
    }
}
