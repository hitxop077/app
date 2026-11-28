package androidx.compose.ui.node;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u {
    public final U080F aXYSYCVY;
    public long dUI84;
    public boolean eLbhX59K;
    public final EY5bX eszJ2B0a;
    public final KpPYc30 ivfTYNl;
    public final androidx.compose.runtime.collection.AAnYcst oZ7qYn;
    public final androidx.compose.runtime.collection.AAnYcst osx7Pl0E;
    public fxz8mb.AAnYcst rjljd6i;
    public boolean zDWsfFRp;
    public final UvR31Td zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EY5bX.N1vNRFSd.values().length];
            try {
                iArr[EY5bX.N1vNRFSd.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final EY5bX eszJ2B0a;

        public MY3jR(EY5bX eY5bX, boolean z10, boolean z11) {
            this.eszJ2B0a = eY5bX;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final EY5bX eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public CWlPQz9u(EY5bX eY5bX) {
        this.eszJ2B0a = eY5bX;
        PNhZ1c.MY3jR mY3jR = PNhZ1c.oZ7qYn;
        U080F u080f = new U080F(mY3jR.eszJ2B0a());
        this.aXYSYCVY = u080f;
        this.ivfTYNl = new KpPYc30();
        this.osx7Pl0E = new androidx.compose.runtime.collection.AAnYcst(new PNhZ1c.AAnYcst[16], 0);
        this.dUI84 = 1L;
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);
        this.oZ7qYn = aAnYcst;
        this.zPJpxWz = mY3jR.eszJ2B0a() ? new UvR31Td(eY5bX, u080f, aAnYcst.qLLw0g()) : null;
    }

    public static /* synthetic */ boolean eImdmIyv(CWlPQz9u cWlPQz9u, EY5bX eY5bX, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return cWlPQz9u.c1pvtY(eY5bX, z10, z11);
    }

    public static /* synthetic */ boolean z3luKc(CWlPQz9u cWlPQz9u, EY5bX eY5bX, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return cWlPQz9u.fk0tr(eY5bX, z10);
    }

    public static /* synthetic */ void zDWsfFRp(CWlPQz9u cWlPQz9u, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        cWlPQz9u.eLbhX59K(z10);
    }

    public final void aXYSYCVY() {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            do {
                ((PNhZ1c.AAnYcst) objArrOyaOvpOs[i10]).q1ORKN();
                i10++;
            } while (i10 < iBsO5Vo);
        }
        this.osx7Pl0E.q1ORKN();
    }

    public final void bsO5Vo(EY5bX eY5bX) {
        this.aXYSYCVY.rjljd6i(eY5bX);
        this.ivfTYNl.osx7Pl0E(eY5bX);
    }

    public final boolean c1pvtY(EY5bX eY5bX, boolean z10, boolean z11) {
        fxz8mb.AAnYcst aAnYcst;
        boolean zIvfTYNl;
        EY5bX eY5bXRCZ0V;
        if (eY5bX.bJd1xA()) {
            return false;
        }
        if (!eY5bX.bsO5Vo() && !eY5bX.oZuW0() && !qLLw0g(eY5bX) && !Intrinsics.areEqual(eY5bX.rD35B(), Boolean.TRUE) && !q1ORKN(eY5bX) && !eY5bX.fk0tr()) {
            return false;
        }
        if (eY5bX == this.eszJ2B0a) {
            aAnYcst = this.rjljd6i;
            Intrinsics.checkNotNull(aAnYcst);
        } else {
            aAnYcst = null;
        }
        if (z10) {
            zIvfTYNl = eY5bX.akPTh9t() ? ivfTYNl(eY5bX, aAnYcst) : false;
            if (z11 && ((zIvfTYNl || eY5bX.wZvYQ()) && Intrinsics.areEqual(eY5bX.rD35B(), Boolean.TRUE))) {
                eY5bX.tV9jQB5();
            }
        } else {
            boolean zOsx7Pl0E = eY5bX.baBvqf() ? osx7Pl0E(eY5bX, aAnYcst) : false;
            if (z11 && eY5bX.jNLC3lHE() && (eY5bX == this.eszJ2B0a || ((eY5bXRCZ0V = eY5bX.rCZ0V()) != null && eY5bXRCZ0V.bsO5Vo() && eY5bX.oZuW0()))) {
                if (eY5bX == this.eszJ2B0a) {
                    eY5bX.xtDvlagA(0, 0);
                } else {
                    eY5bX.iqeJCB();
                }
                this.ivfTYNl.zDWsfFRp(eY5bX);
                UvR31Td uvR31Td = this.zPJpxWz;
                if (uvR31Td != null) {
                    uvR31Td.eszJ2B0a();
                }
            }
            zIvfTYNl = zOsx7Pl0E;
        }
        dUI84();
        return zIvfTYNl;
    }

    public final void dUI84() {
        if (this.oZ7qYn.eImdmIyv()) {
            androidx.compose.runtime.collection.AAnYcst aAnYcst = this.oZ7qYn;
            int iBsO5Vo = aAnYcst.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                int i10 = 0;
                do {
                    MY3jR mY3jR = (MY3jR) objArrOyaOvpOs[i10];
                    if (mY3jR.eszJ2B0a().oyaOvpOs()) {
                        if (mY3jR.eLbhX59K()) {
                            EY5bX.qTUhfZ(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY(), false, false, 2, null);
                        } else {
                            EY5bX.dSqtT(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY(), false, false, 2, null);
                        }
                    }
                    i10++;
                } while (i10 < iBsO5Vo);
            }
            this.oZ7qYn.q1ORKN();
        }
    }

    public final void eLbhX59K(boolean z10) {
        if (z10) {
            this.ivfTYNl.ivfTYNl(this.eszJ2B0a);
        }
        this.ivfTYNl.eszJ2B0a();
    }

    public final void eTQUrp(EY5bX eY5bX, boolean z10) {
        fxz8mb.AAnYcst aAnYcst;
        if (eY5bX.bJd1xA()) {
            return;
        }
        if (eY5bX == this.eszJ2B0a) {
            aAnYcst = this.rjljd6i;
            Intrinsics.checkNotNull(aAnYcst);
        } else {
            aAnYcst = null;
        }
        if (z10) {
            ivfTYNl(eY5bX, aAnYcst);
        } else {
            osx7Pl0E(eY5bX, aAnYcst);
        }
    }

    public final void egsKh(long j10) {
        fxz8mb.AAnYcst aAnYcst = this.rjljd6i;
        if (aAnYcst == null ? false : fxz8mb.AAnYcst.osx7Pl0E(aAnYcst.jAM6dcNA(), j10)) {
            return;
        }
        if (this.eLbhX59K) {
            hery3p.MY3jR.eszJ2B0a("updateRootConstraints called while measuring");
        }
        this.rjljd6i = fxz8mb.AAnYcst.eszJ2B0a(j10);
        if (this.eszJ2B0a.htsFy() != null) {
            this.eszJ2B0a.elpzZmY();
        }
        this.eszJ2B0a.rxiMtKDl();
        U080F u080f = this.aXYSYCVY;
        EY5bX eY5bX = this.eszJ2B0a;
        u080f.eLbhX59K(eY5bX, eY5bX.htsFy() != null);
    }

    public final boolean fk0tr(EY5bX eY5bX, boolean z10) {
        int i10 = AAnYcst.eszJ2B0a[eY5bX.kOOHmYh().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (eY5bX.baBvqf() && !z10) {
                    return false;
                }
                eY5bX.rxiMtKDl();
                if (eY5bX.bJd1xA()) {
                    return false;
                }
                if (!eY5bX.bsO5Vo() && !qLLw0g(eY5bX)) {
                    return false;
                }
                EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
                if (eY5bXRCZ0V == null || !eY5bXRCZ0V.baBvqf()) {
                    this.aXYSYCVY.eLbhX59K(eY5bX, false);
                }
                return !this.zDWsfFRp;
            }
            this.oZ7qYn.eLbhX59K(new MY3jR(eY5bX, false, z10));
            UvR31Td uvR31Td = this.zPJpxWz;
            if (uvR31Td != null) {
                uvR31Td.eszJ2B0a();
            }
        }
        return false;
    }

    public final boolean gA0EO(EY5bX eY5bX, boolean z10) {
        int i10 = AAnYcst.eszJ2B0a[eY5bX.kOOHmYh().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            UvR31Td uvR31Td = this.zPJpxWz;
            if (uvR31Td != null) {
                uvR31Td.eszJ2B0a();
            }
            return false;
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (!z10 && eY5bX.bsO5Vo() == eY5bX.oZuW0() && (eY5bX.baBvqf() || eY5bX.jNLC3lHE())) {
            UvR31Td uvR31Td2 = this.zPJpxWz;
            if (uvR31Td2 != null) {
                uvR31Td2.eszJ2B0a();
            }
            return false;
        }
        eY5bX.sxIF4R1();
        if (!eY5bX.bJd1xA() && eY5bX.oZuW0()) {
            EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
            if ((eY5bXRCZ0V == null || !eY5bXRCZ0V.jNLC3lHE()) && (eY5bXRCZ0V == null || !eY5bXRCZ0V.baBvqf())) {
                this.aXYSYCVY.eLbhX59K(eY5bX, false);
            }
            if (!this.zDWsfFRp) {
                return true;
            }
        }
        return false;
    }

    public final boolean ivfTYNl(EY5bX eY5bX, fxz8mb.AAnYcst aAnYcst) {
        if (eY5bX.htsFy() == null) {
            return false;
        }
        boolean zH50zL1N = aAnYcst != null ? eY5bX.h50zL1N(aAnYcst) : EY5bX.xAepMXB(eY5bX, null, 1, null);
        EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
        if (zH50zL1N && eY5bXRCZ0V != null) {
            if (eY5bXRCZ0V.htsFy() == null) {
                EY5bX.dSqtT(eY5bXRCZ0V, false, false, false, 3, null);
                return zH50zL1N;
            }
            if (eY5bX.gbFHS2() == EY5bX.W7Cnq5.InMeasureBlock) {
                EY5bX.qTUhfZ(eY5bXRCZ0V, false, false, false, 3, null);
                return zH50zL1N;
            }
            if (eY5bX.gbFHS2() == EY5bX.W7Cnq5.InLayoutBlock) {
                EY5bX.tF6en9aP(eY5bXRCZ0V, false, 1, null);
            }
        }
        return zH50zL1N;
    }

    public final boolean jAM6dcNA(Function0 function0) throws Throwable {
        CWlPQz9u cWlPQz9u;
        Throwable th2;
        boolean z10;
        EY5bX eY5bXIvfTYNl;
        if (!this.eszJ2B0a.oyaOvpOs()) {
            hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called with unattached root");
        }
        if (!this.eszJ2B0a.bsO5Vo()) {
            hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called with unplaced root");
        }
        if (this.eLbhX59K) {
            hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called during measure layout");
        }
        boolean z11 = false;
        if (this.rjljd6i != null) {
            this.eLbhX59K = true;
            this.zDWsfFRp = true;
            try {
                if (this.aXYSYCVY.oZ7qYn()) {
                    U080F u080f = this.aXYSYCVY;
                    z10 = false;
                    while (u080f.oZ7qYn()) {
                        boolean zZDWsfFRp = u080f.eszJ2B0a.zDWsfFRp();
                        boolean z12 = !zZDWsfFRp;
                        if (zZDWsfFRp) {
                            eY5bXIvfTYNl = u080f.aXYSYCVY.ivfTYNl();
                        } else {
                            try {
                                eY5bXIvfTYNl = u080f.eszJ2B0a.ivfTYNl();
                            } catch (Throwable th3) {
                                th2 = th3;
                                cWlPQz9u = this;
                                cWlPQz9u.eLbhX59K = false;
                                cWlPQz9u.zDWsfFRp = false;
                                throw th2;
                            }
                        }
                        EY5bX eY5bX = eY5bXIvfTYNl;
                        cWlPQz9u = this;
                        try {
                            boolean zEImdmIyv = eImdmIyv(cWlPQz9u, eY5bX, z12, false, 4, null);
                            if (eY5bX == this.eszJ2B0a && zEImdmIyv) {
                                z10 = true;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            cWlPQz9u.eLbhX59K = false;
                            cWlPQz9u.zDWsfFRp = false;
                            throw th2;
                        }
                    }
                    cWlPQz9u = this;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    cWlPQz9u = this;
                    z10 = false;
                }
                cWlPQz9u.eLbhX59K = false;
                cWlPQz9u.zDWsfFRp = false;
                UvR31Td uvR31Td = cWlPQz9u.zPJpxWz;
                if (uvR31Td != null) {
                    uvR31Td.eszJ2B0a();
                }
                z11 = z10;
            } catch (Throwable th5) {
                th = th5;
                cWlPQz9u = this;
            }
        }
        aXYSYCVY();
        return z11;
    }

    public final void jdF33N(EY5bX eY5bX) {
        this.ivfTYNl.zDWsfFRp(eY5bX);
    }

    public final void mK94T(EY5bX eY5bX) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = eY5bX.cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX2 = (EY5bX) objArrOyaOvpOs[i10];
                if (yxejkub(eY5bX2)) {
                    if (QChIE25g.eszJ2B0a(eY5bX2)) {
                        eTQUrp(eY5bX2, true);
                    } else {
                        mK94T(eY5bX2);
                    }
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final boolean mTWLV(EY5bX eY5bX) {
        androidx.compose.ui.node.AAnYcst aAnYcstWtGiK9b;
        androidx.compose.ui.node.MY3jR mY3jRJAM6dcNA;
        return eY5bX.gbFHS2() == EY5bX.W7Cnq5.InMeasureBlock || !((aAnYcstWtGiK9b = eY5bX.bzHsCEa().wtGiK9b()) == null || (mY3jRJAM6dcNA = aAnYcstWtGiK9b.jAM6dcNA()) == null || !mY3jRJAM6dcNA.qLLw0g());
    }

    public final boolean n84TFkA9(EY5bX eY5bX, boolean z10) {
        return z10 ? eY5bX.akPTh9t() : eY5bX.baBvqf();
    }

    public final boolean nyeBEo(EY5bX eY5bX, boolean z10) {
        int i10 = AAnYcst.eszJ2B0a[eY5bX.kOOHmYh().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4 && i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((eY5bX.akPTh9t() || eY5bX.wZvYQ()) && !z10) {
                UvR31Td uvR31Td = this.zPJpxWz;
                if (uvR31Td != null) {
                    uvR31Td.eszJ2B0a();
                }
                return false;
            }
            eY5bX.hFmLjv();
            eY5bX.sxIF4R1();
            if (eY5bX.bJd1xA()) {
                return false;
            }
            EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
            if (Intrinsics.areEqual(eY5bX.rD35B(), Boolean.TRUE) && ((eY5bXRCZ0V == null || !eY5bXRCZ0V.akPTh9t()) && (eY5bXRCZ0V == null || !eY5bXRCZ0V.wZvYQ()))) {
                this.aXYSYCVY.eLbhX59K(eY5bX, true);
            } else if (eY5bX.bsO5Vo() && ((eY5bXRCZ0V == null || !eY5bXRCZ0V.jNLC3lHE()) && (eY5bXRCZ0V == null || !eY5bXRCZ0V.baBvqf()))) {
                this.aXYSYCVY.eLbhX59K(eY5bX, false);
            }
            return !this.zDWsfFRp;
        }
        UvR31Td uvR31Td2 = this.zPJpxWz;
        if (uvR31Td2 != null) {
            uvR31Td2.eszJ2B0a();
        }
        return false;
    }

    public final void oZ7qYn(EY5bX eY5bX) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = eY5bX.cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX2 = (EY5bX) objArrOyaOvpOs[i10];
                if (Intrinsics.areEqual(eY5bX2.rD35B(), Boolean.TRUE) && !eY5bX2.bJd1xA()) {
                    if (this.aXYSYCVY.ivfTYNl(eY5bX2, true)) {
                        eY5bX2.tV9jQB5();
                    }
                    oZ7qYn(eY5bX2);
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public final boolean osx7Pl0E(EY5bX eY5bX, fxz8mb.AAnYcst aAnYcst) {
        boolean zK3b39g5 = aAnYcst != null ? eY5bX.k3b39g5(aAnYcst) : EY5bX.r1Qlf(eY5bX, null, 1, null);
        EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
        if (zK3b39g5 && eY5bXRCZ0V != null) {
            if (eY5bX.oFBLnx7() == EY5bX.W7Cnq5.InMeasureBlock) {
                EY5bX.dSqtT(eY5bXRCZ0V, false, false, false, 3, null);
                return zK3b39g5;
            }
            if (eY5bX.oFBLnx7() == EY5bX.W7Cnq5.InLayoutBlock) {
                EY5bX.pCNha(eY5bXRCZ0V, false, 1, null);
            }
        }
        return zK3b39g5;
    }

    public final void oyaOvpOs() {
        if (this.aXYSYCVY.oZ7qYn()) {
            if (!this.eszJ2B0a.oyaOvpOs()) {
                hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called with unattached root");
            }
            if (!this.eszJ2B0a.bsO5Vo()) {
                hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called with unplaced root");
            }
            if (this.eLbhX59K) {
                hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called during measure layout");
            }
            if (this.rjljd6i != null) {
                this.eLbhX59K = true;
                this.zDWsfFRp = false;
                try {
                    if (!this.aXYSYCVY.dUI84(true)) {
                        if (this.eszJ2B0a.htsFy() != null) {
                            eTQUrp(this.eszJ2B0a, true);
                        } else {
                            mK94T(this.eszJ2B0a);
                        }
                    }
                    eTQUrp(this.eszJ2B0a, false);
                    this.eLbhX59K = false;
                    this.zDWsfFRp = false;
                    UvR31Td uvR31Td = this.zPJpxWz;
                    if (uvR31Td != null) {
                        uvR31Td.eszJ2B0a();
                    }
                } catch (Throwable th2) {
                    this.eLbhX59K = false;
                    this.zDWsfFRp = false;
                    throw th2;
                }
            }
        }
    }

    public final boolean q1ORKN(EY5bX eY5bX) {
        return eY5bX.akPTh9t() && mTWLV(eY5bX);
    }

    public final boolean qLLw0g(EY5bX eY5bX) {
        return eY5bX.baBvqf() && yxejkub(eY5bX);
    }

    public final long rJCQt16() {
        if (!this.eLbhX59K) {
            hery3p.MY3jR.eszJ2B0a("measureIteration should be only used during the measure/layout pass");
        }
        return this.dUI84;
    }

    public final void rjljd6i(EY5bX eY5bX, boolean z10) {
        if (this.aXYSYCVY.dUI84(z10)) {
            return;
        }
        if (!this.eLbhX59K) {
            hery3p.MY3jR.aXYSYCVY("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (n84TFkA9(eY5bX, z10)) {
            hery3p.MY3jR.eszJ2B0a("node not yet measured");
        }
        zPJpxWz(eY5bX, z10);
    }

    public final void rtsRj(EY5bX eY5bX, long j10) {
        if (eY5bX.bJd1xA()) {
            return;
        }
        if (Intrinsics.areEqual(eY5bX, this.eszJ2B0a)) {
            hery3p.MY3jR.eszJ2B0a("measureAndLayout called on root");
        }
        if (!this.eszJ2B0a.oyaOvpOs()) {
            hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called with unattached root");
        }
        if (!this.eszJ2B0a.bsO5Vo()) {
            hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called with unplaced root");
        }
        if (this.eLbhX59K) {
            hery3p.MY3jR.eszJ2B0a("performMeasureAndLayout called during measure layout");
        }
        if (this.rjljd6i != null) {
            this.eLbhX59K = true;
            this.zDWsfFRp = false;
            try {
                this.aXYSYCVY.rjljd6i(eY5bX);
                if (ivfTYNl(eY5bX, fxz8mb.AAnYcst.eszJ2B0a(j10)) || eY5bX.wZvYQ()) {
                    if (Intrinsics.areEqual(eY5bX.rD35B(), Boolean.TRUE)) {
                        eY5bX.tV9jQB5();
                    }
                }
                oZ7qYn(eY5bX);
                osx7Pl0E(eY5bX, fxz8mb.AAnYcst.eszJ2B0a(j10));
                if (eY5bX.jNLC3lHE() && eY5bX.bsO5Vo()) {
                    eY5bX.iqeJCB();
                    this.ivfTYNl.zDWsfFRp(eY5bX);
                }
                dUI84();
                this.eLbhX59K = false;
                this.zDWsfFRp = false;
                UvR31Td uvR31Td = this.zPJpxWz;
                if (uvR31Td != null) {
                    uvR31Td.eszJ2B0a();
                }
            } catch (Throwable th2) {
                this.eLbhX59K = false;
                this.zDWsfFRp = false;
                throw th2;
            }
        }
        aXYSYCVY();
    }

    public final void sMxPLer(EY5bX eY5bX, boolean z10) {
        if (n84TFkA9(eY5bX, z10) && this.aXYSYCVY.ivfTYNl(eY5bX, z10)) {
            c1pvtY(eY5bX, z10, false);
        }
    }

    public final boolean uTIfLNK0() {
        return this.aXYSYCVY.oZ7qYn();
    }

    public final boolean uYRSwDm() {
        return this.ivfTYNl.eLbhX59K();
    }

    public final boolean wtGiK9b(EY5bX eY5bX, boolean z10) {
        EY5bX eY5bXRCZ0V;
        EY5bX eY5bXRCZ0V2;
        if (!(eY5bX.htsFy() != null)) {
            hery3p.MY3jR.aXYSYCVY("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i10 = AAnYcst.eszJ2B0a[eY5bX.kOOHmYh().ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (eY5bX.akPTh9t() && !z10) {
                    return false;
                }
                eY5bX.elpzZmY();
                eY5bX.rxiMtKDl();
                if (eY5bX.bJd1xA()) {
                    return false;
                }
                if ((Intrinsics.areEqual(eY5bX.rD35B(), Boolean.TRUE) || q1ORKN(eY5bX)) && ((eY5bXRCZ0V = eY5bX.rCZ0V()) == null || !eY5bXRCZ0V.akPTh9t())) {
                    this.aXYSYCVY.eLbhX59K(eY5bX, true);
                } else if ((eY5bX.bsO5Vo() || qLLw0g(eY5bX)) && ((eY5bXRCZ0V2 = eY5bX.rCZ0V()) == null || !eY5bXRCZ0V2.baBvqf())) {
                    this.aXYSYCVY.eLbhX59K(eY5bX, false);
                }
                return !this.zDWsfFRp;
            }
            this.oZ7qYn.eLbhX59K(new MY3jR(eY5bX, true, z10));
            UvR31Td uvR31Td = this.zPJpxWz;
            if (uvR31Td != null) {
                uvR31Td.eszJ2B0a();
            }
        }
        return false;
    }

    public final boolean yxejkub(EY5bX eY5bX) {
        return eY5bX.oFBLnx7() == EY5bX.W7Cnq5.InMeasureBlock || eY5bX.bzHsCEa().jAM6dcNA().jAM6dcNA().qLLw0g();
    }

    public final void zPJpxWz(EY5bX eY5bX, boolean z10) {
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = eY5bX.cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX2 = (EY5bX) objArrOyaOvpOs[i10];
                if ((!z10 && yxejkub(eY5bX2)) || (z10 && mTWLV(eY5bX2))) {
                    if (QChIE25g.eszJ2B0a(eY5bX2) && !z10) {
                        if (eY5bX2.akPTh9t() && this.aXYSYCVY.ivfTYNl(eY5bX2, true)) {
                            c1pvtY(eY5bX2, true, false);
                        } else {
                            rjljd6i(eY5bX2, true);
                        }
                    }
                    sMxPLer(eY5bX2, z10);
                    if (!n84TFkA9(eY5bX2, z10)) {
                        zPJpxWz(eY5bX2, z10);
                    }
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
        sMxPLer(eY5bX, z10);
    }
}
