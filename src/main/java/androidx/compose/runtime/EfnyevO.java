package androidx.compose.runtime;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EfnyevO implements OTtpwH, GJpNs6 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public C7hy1o aXYSYCVY;
    public androidx.collection.I1KGSb0S dUI84;
    public LNd998w eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public androidx.collection.Qq2TyU2J osx7Pl0E;
    public Function2 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.collection.Qq2TyU2J $instances;
        final /* synthetic */ int $token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, androidx.collection.Qq2TyU2J qq2TyU2J) {
            super(1);
            this.$token = i10;
            this.$instances = qq2TyU2J;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((NUIvmoc) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(NUIvmoc nUIvmoc) {
            int i10;
            if (EfnyevO.this.ivfTYNl != this.$token || !Intrinsics.areEqual(this.$instances, EfnyevO.this.osx7Pl0E) || !(nUIvmoc instanceof JmXmcSi)) {
                return;
            }
            androidx.collection.Qq2TyU2J qq2TyU2J = this.$instances;
            int i11 = this.$token;
            EfnyevO efnyevO = EfnyevO.this;
            long[] jArr = qq2TyU2J.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((255 & j10) < 128) {
                            int i16 = (i12 << 3) + i15;
                            Object obj = qq2TyU2J.aXYSYCVY[i16];
                            boolean z10 = qq2TyU2J.eLbhX59K[i16] != i11;
                            i10 = i13;
                            if (z10) {
                                JmXmcSi jmXmcSi = (JmXmcSi) nUIvmoc;
                                jmXmcSi.d3penA(obj, efnyevO);
                                if (obj instanceof I1KGSb0S) {
                                    jmXmcSi.ceTXybVl((I1KGSb0S) obj);
                                    androidx.collection.I1KGSb0S i1KGSb0S = efnyevO.dUI84;
                                    if (i1KGSb0S != null) {
                                        i1KGSb0S.mTWLV(obj);
                                    }
                                }
                            }
                            if (z10) {
                                qq2TyU2J.mTWLV(i16);
                            }
                        } else {
                            i10 = i13;
                        }
                        j10 >>= i10;
                        i15++;
                        i13 = i10;
                    }
                    if (i14 != i13) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(ArqY6z arqY6z, List list, C7hy1o c7hy1o) {
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object objPjLCAo = arqY6z.pjLCAo((LNd998w) list.get(i10), 0);
                EfnyevO efnyevO = objPjLCAo instanceof EfnyevO ? (EfnyevO) objPjLCAo : null;
                if (efnyevO != null) {
                    efnyevO.ivfTYNl(c7hy1o);
                }
            }
        }

        public MY3jR() {
        }
    }

    public EfnyevO(C7hy1o c7hy1o) {
        this.aXYSYCVY = c7hy1o;
    }

    public final void bsO5Vo(I1KGSb0S i1KGSb0S, Object obj) {
        androidx.collection.I1KGSb0S i1KGSb0S2 = this.dUI84;
        if (i1KGSb0S2 == null) {
            i1KGSb0S2 = new androidx.collection.I1KGSb0S(0, 1, null);
            this.dUI84 = i1KGSb0S2;
        }
        i1KGSb0S2.rtsRj(i1KGSb0S, obj);
    }

    public final void c1pvtY() {
        C7hy1o c7hy1o = this.aXYSYCVY;
        if (c7hy1o != null) {
            c7hy1o.zDWsfFRp(this);
        }
        this.aXYSYCVY = null;
        this.osx7Pl0E = null;
        this.dUI84 = null;
    }

    public final void ceTXybVl(int i10) {
        this.ivfTYNl = i10;
        z3luKc(false);
    }

    public final void dUI84(SFMiYa sFMiYa) {
        Unit unit;
        Function2 function2 = this.zDWsfFRp;
        if (function2 != null) {
            function2.invoke(sFMiYa, 1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[LOOP:0: B:10:0x001b->B:23:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[EDGE_INSN: B:32:0x0058->B:24:0x0058 BREAK  A[LOOP:0: B:10:0x001b->B:23:0x0055], SYNTHETIC] */
    public final void eImdmIyv() {
        androidx.collection.Qq2TyU2J qq2TyU2J;
        C7hy1o c7hy1o = this.aXYSYCVY;
        if (c7hy1o == null || (qq2TyU2J = this.osx7Pl0E) == null) {
            return;
        }
        fk0tr(true);
        try {
            Object[] objArr = qq2TyU2J.aXYSYCVY;
            int[] iArr = qq2TyU2J.eLbhX59K;
            long[] jArr = qq2TyU2J.eszJ2B0a;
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
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr[i13];
                                int i14 = iArr[i13];
                                c7hy1o.eszJ2B0a(obj);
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
        } finally {
            fk0tr(false);
        }
    }

    public final void eTQUrp(LNd998w lNd998w) {
        this.eLbhX59K = lNd998w;
    }

    public final void egsKh(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 1;
        } else {
            this.eszJ2B0a &= -2;
        }
    }

    @Override // androidx.compose.runtime.OTtpwH
    public void eszJ2B0a(Function2 function2) {
        this.zDWsfFRp = function2;
    }

    public final void fk0tr(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 32;
        } else {
            this.eszJ2B0a &= -33;
        }
    }

    public final void gA0EO(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 8;
        } else {
            this.eszJ2B0a &= -9;
        }
    }

    @Override // androidx.compose.runtime.GJpNs6
    public void invalidate() {
        C7hy1o c7hy1o = this.aXYSYCVY;
        if (c7hy1o != null) {
            c7hy1o.ivfTYNl(this, null);
        }
    }

    public final void ivfTYNl(C7hy1o c7hy1o) {
        this.aXYSYCVY = c7hy1o;
    }

    public final boolean jAM6dcNA() {
        if (this.aXYSYCVY != null) {
            LNd998w lNd998w = this.eLbhX59K;
            if (lNd998w != null ? lNd998w.aXYSYCVY() : false) {
                return true;
            }
        }
        return false;
    }

    public final void jdF33N(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 64;
        } else {
            this.eszJ2B0a &= -65;
        }
    }

    public final void mK94T() {
        z3luKc(true);
    }

    public final boolean mTWLV() {
        return (this.eszJ2B0a & 16) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[LOOP:0: B:19:0x002f->B:33:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[EDGE_INSN: B:36:0x0071->B:34:0x0071 BREAK  A[LOOP:0: B:19:0x002f->B:33:0x006e], SYNTHETIC] */
    public final boolean n84TFkA9(Object obj) {
        androidx.collection.I1KGSb0S i1KGSb0S;
        if (obj == null || (i1KGSb0S = this.dUI84) == null) {
            return true;
        }
        if (obj instanceof I1KGSb0S) {
            return osx7Pl0E((I1KGSb0S) obj, i1KGSb0S);
        }
        if (!(obj instanceof androidx.collection.ECK8f)) {
            return true;
        }
        androidx.collection.ECK8f eCK8f = (androidx.collection.ECK8f) obj;
        if (eCK8f.ivfTYNl()) {
            Object[] objArr = eCK8f.aXYSYCVY;
            long[] jArr = eCK8f.eszJ2B0a;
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
                                Object obj2 = objArr[(i10 << 3) + i12];
                                if (!(obj2 instanceof I1KGSb0S) || osx7Pl0E((I1KGSb0S) obj2, i1KGSb0S)) {
                                    return true;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return false;
    }

    public final void nyeBEo(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 2;
        } else {
            this.eszJ2B0a &= -3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[LOOP:0: B:9:0x001c->B:22:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[SYNTHETIC] */
    public final Function1 oZ7qYn(int i10) {
        androidx.collection.Qq2TyU2J qq2TyU2J = this.osx7Pl0E;
        if (qq2TyU2J != null && !mTWLV()) {
            Object[] objArr = qq2TyU2J.aXYSYCVY;
            int[] iArr = qq2TyU2J.eLbhX59K;
            long[] jArr = qq2TyU2J.eszJ2B0a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = objArr[i14];
                                if (iArr[i14] != i10) {
                                    return new AAnYcst(i10, qq2TyU2J);
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 == 8) {
                            if (i11 != length) {
                                i11++;
                            }
                        }
                    } else if (i11 != length) {
                        i11++;
                    }
                }
            }
        }
        return null;
    }

    public final boolean osx7Pl0E(I1KGSb0S i1KGSb0S, androidx.collection.I1KGSb0S i1KGSb0S2) {
        Intrinsics.checkNotNull(i1KGSb0S, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        KeEzd6Yp keEzd6YpELbhX59K = i1KGSb0S.eLbhX59K();
        if (keEzd6YpELbhX59K == null) {
            keEzd6YpELbhX59K = SvaBAkIt.oyaOvpOs();
        }
        return !keEzd6YpELbhX59K.eszJ2B0a(i1KGSb0S.wtGiK9b().eszJ2B0a(), i1KGSb0S2.eLbhX59K(i1KGSb0S));
    }

    public final boolean oyaOvpOs() {
        return this.dUI84 != null;
    }

    public final boolean q1ORKN() {
        return (this.eszJ2B0a & 4) != 0;
    }

    public final boolean qLLw0g() {
        return (this.eszJ2B0a & 2) != 0;
    }

    public final boolean rJCQt16() {
        return (this.eszJ2B0a & 1) != 0;
    }

    public final LNd998w rjljd6i() {
        return this.eLbhX59K;
    }

    public final ZnYtB8l rtsRj(Object obj) {
        ZnYtB8l znYtB8lIvfTYNl;
        C7hy1o c7hy1o = this.aXYSYCVY;
        return (c7hy1o == null || (znYtB8lIvfTYNl = c7hy1o.ivfTYNl(this, obj)) == null) ? ZnYtB8l.IGNORED : znYtB8lIvfTYNl;
    }

    public final boolean sMxPLer(Object obj) {
        if (yxejkub()) {
            return false;
        }
        androidx.collection.Qq2TyU2J qq2TyU2J = this.osx7Pl0E;
        if (qq2TyU2J == null) {
            qq2TyU2J = new androidx.collection.Qq2TyU2J(0, 1, null);
            this.osx7Pl0E = qq2TyU2J;
        }
        return qq2TyU2J.yxejkub(obj, this.ivfTYNl, -1) == this.ivfTYNl;
    }

    public final boolean uTIfLNK0() {
        return (this.eszJ2B0a & 64) != 0;
    }

    public final boolean uYRSwDm() {
        return (this.eszJ2B0a & 8) != 0;
    }

    public final void wtGiK9b(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 4;
        } else {
            this.eszJ2B0a &= -5;
        }
    }

    public final boolean yxejkub() {
        return (this.eszJ2B0a & 32) != 0;
    }

    public final void z3luKc(boolean z10) {
        if (z10) {
            this.eszJ2B0a |= 16;
        } else {
            this.eszJ2B0a &= -17;
        }
    }

    public final boolean zPJpxWz() {
        return this.zDWsfFRp != null;
    }
}
