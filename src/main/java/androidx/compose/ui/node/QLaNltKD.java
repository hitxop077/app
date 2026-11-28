package androidx.compose.ui.node;

import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QLaNltKD extends androidx.compose.ui.layout.CuakH3s9 implements BgOcqi, ECK8f {
    public androidx.collection.I1KGSb0S bBHqyf;
    public androidx.collection.EY5bX ca3iT;
    public boolean dNE3s;
    public androidx.compose.ui.layout.VaiTyLF fdmP9GD;
    public final androidx.compose.ui.layout.CuakH3s9.MY3jR i2VlO = androidx.compose.ui.layout.IJQvNt.eszJ2B0a(this);
    public boolean pz7TsV;
    public boolean vskcqLTQ;
    public androidx.collection.EY5bX zigsCJW;
    public static final AAnYcst xnFvJEz = new AAnYcst(null);
    public static final Function1 cOkM2 = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.compose.ui.layout.O0DWnU {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ Map eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ Function1 ivfTYNl;
        public final /* synthetic */ QLaNltKD osx7Pl0E;
        public final /* synthetic */ Function1 zDWsfFRp;

        public LNd998w(int i10, int i11, Map map, Function1 function1, Function1 function2, QLaNltKD qLaNltKD) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = map;
            this.zDWsfFRp = function1;
            this.ivfTYNl = function2;
            this.osx7Pl0E = qLaNltKD;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getHeight() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getWidth() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Map jAM6dcNA() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public void oyaOvpOs() {
            this.ivfTYNl.invoke(this.osx7Pl0E.vZ7b2());
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Function1 rtsRj() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AjKBk) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(AjKBk ajKBk) {
            if (ajKBk.cn2fu()) {
                ajKBk.eszJ2B0a().eS7gMnr(ajKBk);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements androidx.compose.ui.layout.VaiTyLF {
        public N1vNRFSd() {
        }

        @Override // fxz8mb.LNd998w
        public float getDensity() {
            return QLaNltKD.this.getDensity();
        }

        @Override // fxz8mb.Bv3FS
        public float hdY4U1I() {
            return QLaNltKD.this.hdY4U1I();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ AjKBk $placeableResult;
        final /* synthetic */ QLaNltKD this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AjKBk ajKBk, QLaNltKD qLaNltKD) {
            super(0);
            this.$placeableResult = ajKBk;
            this.this$0 = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m215invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m215invoke() {
            Function1 function1RtsRj = this.$placeableResult.aXYSYCVY().rtsRj();
            if (function1RtsRj != null) {
                function1RtsRj.invoke(this.this$0.t6NhO2());
            }
        }
    }

    @Override // androidx.compose.ui.layout.YcaGN
    public final int cNOKsX(androidx.compose.ui.layout.MY3jR mY3jR) {
        int iLeZeY;
        if (vBYu1() && (iLeZeY = leZeY(mY3jR)) != Integer.MIN_VALUE) {
            return iLeZeY + fxz8mb.SFMiYa.qLLw0g(xAepMXB());
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.ECK8f
    public void cSo0B(boolean z10) {
        this.vskcqLTQ = z10;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x010b A[LOOP:2: B:43:0x00c1->B:59:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0111  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113 A[EDGE_INSN: B:90:0x0113->B:61:0x0113 BREAK  A[LOOP:2: B:43:0x00c1->B:59:0x010b], SYNTHETIC] */
    public final void eS7gMnr(AjKBk ajKBk) {
        long j10;
        QLaNltKD qLaNltKDN40GqHTQ;
        androidx.collection.UjGBKKw ujGBKKw;
        ROakya snapshotObserver;
        char c10;
        if (this.dNE3s) {
            return;
        }
        Function1 function1RtsRj = ajKBk.aXYSYCVY().rtsRj();
        androidx.collection.I1KGSb0S i1KGSb0S = this.bBHqyf;
        char c11 = 7;
        int i10 = 8;
        if (function1RtsRj == null) {
            if (i1KGSb0S != null) {
                Object[] objArr = i1KGSb0S.eLbhX59K;
                long[] jArr = i1KGSb0S.eszJ2B0a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j11 = jArr[i11];
                        if ((((~j11) << c11) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j11 & 255) < 128) {
                                    lLajV96G((androidx.collection.UjGBKKw) objArr[(i11 << 3) + i13]);
                                }
                                j11 >>= 8;
                                i13++;
                                c11 = c11;
                            }
                            c10 = c11;
                            if (i12 != 8) {
                                break;
                            }
                        } else {
                            c10 = c11;
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                        c11 = c10;
                    }
                }
                i1KGSb0S.rjljd6i();
                return;
            }
            return;
        }
        androidx.collection.EY5bX eY5bX = this.ca3iT;
        if (eY5bX == null) {
            eY5bX = new androidx.collection.EY5bX(0, 1, null);
            this.ca3iT = eY5bX;
        }
        androidx.collection.EY5bX eY5bX2 = this.zigsCJW;
        if (eY5bX2 == null) {
            eY5bX2 = new androidx.collection.EY5bX(0, 1, null);
            this.zigsCJW = eY5bX2;
        }
        eY5bX.rJCQt16(eY5bX2);
        eY5bX2.zPJpxWz();
        PNhZ1c pNhZ1cIQPti = jwHWK().iQPti();
        if (pNhZ1cIQPti != null && (snapshotObserver = pNhZ1cIQPti.getSnapshotObserver()) != null) {
            snapshotObserver.rjljd6i(ajKBk, cOkM2, new RFQ3AA8(ajKBk, this));
        }
        if (i1KGSb0S != null) {
            Object[] objArr2 = eY5bX.aXYSYCVY;
            float[] fArr = eY5bX.eLbhX59K;
            long[] jArr2 = eY5bX.eszJ2B0a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                j10 = -9187201950435737472L;
                int i14 = 0;
                while (true) {
                    long j12 = jArr2[i14];
                    int i15 = i10;
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8 - ((~(i14 - length2)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j12 & 255) < 128) {
                                int i18 = (i14 << 3) + i17;
                                Object obj = objArr2[i18];
                                float f10 = fArr[i18];
                                android.support.v4.media.MY3jR.eszJ2B0a(obj);
                                if (eY5bX2.osx7Pl0E(null, Float.NaN) != f10 && (ujGBKKw = (androidx.collection.UjGBKKw) i1KGSb0S.mTWLV(null)) != null) {
                                    lLajV96G(ujGBKKw);
                                }
                            }
                            j12 >>= i15;
                        }
                        if (i16 != i15) {
                            break;
                        }
                        if (i14 != length2) {
                            break;
                        }
                        i14++;
                        i10 = 8;
                    } else if (i14 != length2) {
                        break;
                        break;
                    } else {
                        i14++;
                        i10 = 8;
                    }
                }
            } else {
                j10 = -9187201950435737472L;
            }
        } else {
            j10 = -9187201950435737472L;
        }
        Object[] objArr3 = eY5bX2.aXYSYCVY;
        long[] jArr3 = eY5bX2.eszJ2B0a;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i19 = 0;
            while (true) {
                long j13 = jArr3[i19];
                if ((((~j13) << 7) & j13 & j10) != j10) {
                    int i20 = 8 - ((~(i19 - length3)) >>> 31);
                    for (int i21 = 0; i21 < i20; i21++) {
                        if ((j13 & 255) < 128) {
                            android.support.v4.media.MY3jR.eszJ2B0a(objArr3[(i19 << 3) + i21]);
                            if (!eY5bX.eszJ2B0a(null) && (qLaNltKDN40GqHTQ = n40GqHTQ()) != null) {
                                qLaNltKDN40GqHTQ.zY0gbzI(null);
                            }
                        }
                        j13 >>= 8;
                    }
                    if (i20 != 8) {
                        break;
                    }
                }
                if (i19 == length3) {
                    break;
                } else {
                    i19++;
                }
            }
        }
        eY5bX.zPJpxWz();
    }

    public boolean fxjjp3L() {
        return this.vskcqLTQ;
    }

    @Override // androidx.compose.ui.layout.QLaNltKD
    public androidx.compose.ui.layout.O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2) {
        if (!((i10 & p497q7.SFMiYa.QR_KEY_BLACK) == 0 && ((-16777216) & i11) == 0)) {
            hery3p.MY3jR.aXYSYCVY("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new LNd998w(i10, i11, map, function1, function2, this);
    }

    public abstract androidx.compose.ui.layout.Jg4Z0Io9 iH2Sq1o7();

    public abstract QLaNltKD jAMNa31d();

    public abstract EY5bX jwHWK();

    public final void kHUok5hr(DrXCNOo9 drXCNOo9) {
        androidx.compose.ui.node.MY3jR mY3jRJAM6dcNA;
        DrXCNOo9 drXCNOo9RoOlr = drXCNOo9.roOlr();
        if (!Intrinsics.areEqual(drXCNOo9RoOlr != null ? drXCNOo9RoOlr.jwHWK() : null, drXCNOo9.jwHWK())) {
            drXCNOo9.mtvoSHYx().jAM6dcNA().uTIfLNK0();
            return;
        }
        androidx.compose.ui.node.AAnYcst aAnYcstWZvYQ = drXCNOo9.mtvoSHYx().wZvYQ();
        if (aAnYcstWZvYQ == null || (mY3jRJAM6dcNA = aAnYcstWZvYQ.jAM6dcNA()) == null) {
            return;
        }
        mY3jRJAM6dcNA.uTIfLNK0();
    }

    public final boolean lAA5v0F() {
        return this.pz7TsV;
    }

    public final void lLajV96G(androidx.collection.UjGBKKw ujGBKKw) {
        EY5bX eY5bX;
        Object[] objArr = ujGBKKw.aXYSYCVY;
        long[] jArr = ujGBKKw.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128 && (eY5bX = (EY5bX) ((WeakReference) objArr[(i10 << 3) + i12]).get()) != null) {
                        if (nCkWf()) {
                            eY5bX.yRR2N(false);
                        } else {
                            eY5bX.eS7gMnr(false);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public abstract void lRish();

    public abstract int leZeY(androidx.compose.ui.layout.MY3jR mY3jR);

    public abstract androidx.compose.ui.layout.O0DWnU mdZSo();

    public abstract QLaNltKD n40GqHTQ();

    @Override // androidx.compose.ui.layout.NUIvmoc
    public boolean nCkWf() {
        return false;
    }

    public final QLaNltKD owktvLvb(androidx.compose.ui.layout.PNhZ1c pNhZ1c) {
        QLaNltKD qLaNltKD = this;
        while (true) {
            androidx.collection.EY5bX eY5bX = qLaNltKD.zigsCJW;
            if (eY5bX != null && eY5bX.eszJ2B0a(pNhZ1c)) {
                return qLaNltKD;
            }
            QLaNltKD qLaNltKDN40GqHTQ = qLaNltKD.n40GqHTQ();
            if (qLaNltKDN40GqHTQ == null) {
                return qLaNltKD;
            }
            qLaNltKD = qLaNltKDN40GqHTQ;
        }
    }

    public abstract long pYrsb();

    public final void rOicYIrx(boolean z10) {
        this.pz7TsV = z10;
    }

    public final androidx.compose.ui.layout.VaiTyLF t6NhO2() {
        androidx.compose.ui.layout.VaiTyLF vaiTyLF = this.fdmP9GD;
        return vaiTyLF == null ? new N1vNRFSd() : vaiTyLF;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[LOOP:0: B:10:0x001a->B:20:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[EDGE_INSN: B:29:0x0054->B:21:0x0054 BREAK  A[LOOP:0: B:10:0x001a->B:20:0x0051], SYNTHETIC] */
    public final void tLvuDX9(androidx.compose.ui.layout.O0DWnU o0DWnU) {
        if (o0DWnU != null) {
            eS7gMnr(new AjKBk(o0DWnU, this));
            return;
        }
        androidx.collection.I1KGSb0S i1KGSb0S = this.bBHqyf;
        if (i1KGSb0S != null) {
            Object[] objArr = i1KGSb0S.eLbhX59K;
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
                                lLajV96G((androidx.collection.UjGBKKw) objArr[(i10 << 3) + i12]);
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
        }
        androidx.collection.I1KGSb0S i1KGSb0S2 = this.bBHqyf;
        if (i1KGSb0S2 != null) {
            i1KGSb0S2.rjljd6i();
        }
        androidx.collection.EY5bX eY5bX = this.zigsCJW;
        if (eY5bX != null) {
            eY5bX.zPJpxWz();
        }
    }

    public abstract boolean vBYu1();

    public final androidx.compose.ui.layout.CuakH3s9.MY3jR vZ7b2() {
        return this.i2VlO;
    }

    public final void vtWRdB6(boolean z10) {
        this.dNE3s = z10;
    }

    public final boolean xaBTL6e() {
        return this.dNE3s;
    }

    public final void zY0gbzI(androidx.compose.ui.layout.PNhZ1c pNhZ1c) {
        androidx.collection.I1KGSb0S i1KGSb0S = owktvLvb(pNhZ1c).bBHqyf;
        androidx.collection.UjGBKKw ujGBKKw = i1KGSb0S != null ? (androidx.collection.UjGBKKw) i1KGSb0S.mTWLV(pNhZ1c) : null;
        if (ujGBKKw != null) {
            lLajV96G(ujGBKKw);
        }
    }
}
