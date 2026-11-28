package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd extends androidx.compose.runtime.snapshots.Qq2TyU2J implements I1KGSb0S {
    public final KeEzd6Yp gmzPK;
    public final Function0 vo5p9AUA;
    public MY3jR zYD7SXW6 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.runtime.internal.LNd998w $calculationLevelRef;
        final /* synthetic */ int $nestedCalculationLevel;
        final /* synthetic */ androidx.collection.Qq2TyU2J $newDependencies;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.internal.LNd998w lNd998w, androidx.collection.Qq2TyU2J qq2TyU2J, int i10) {
            super(1);
            this.$calculationLevelRef = lNd998w;
            this.$newDependencies = qq2TyU2J;
            this.$nestedCalculationLevel = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m180invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m180invoke(Object obj) {
            if (obj == RNKsLmd.this) {
                throw new IllegalStateException("A derived state calculation cannot read itself");
            }
            if (obj instanceof androidx.compose.runtime.snapshots.EY5bX) {
                int iEszJ2B0a = this.$calculationLevelRef.eszJ2B0a();
                androidx.collection.Qq2TyU2J qq2TyU2J = this.$newDependencies;
                qq2TyU2J.jAM6dcNA(obj, Math.min(iEszJ2B0a - this.$nestedCalculationLevel, qq2TyU2J.zDWsfFRp(obj, IntCompanionObject.MAX_VALUE)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.runtime.snapshots.AfGFIA implements I1KGSb0S.MY3jR {
        public static final C0494MY3jR oZ7qYn = new C0494MY3jR(null);
        public static final int rjljd6i = 8;
        public static final Object zPJpxWz = new Object();
        public int dUI84;
        public int eLbhX59K;
        public androidx.collection.UvR31Td ivfTYNl = androidx.collection.O0DWnU.eszJ2B0a();
        public Object osx7Pl0E = zPJpxWz;
        public int zDWsfFRp;

        /* JADX INFO: renamed from: androidx.compose.runtime.RNKsLmd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0494MY3jR {
            public /* synthetic */ C0494MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Object eszJ2B0a() {
                return MY3jR.zPJpxWz;
            }

            public C0494MY3jR() {
            }
        }

        @Override // androidx.compose.runtime.I1KGSb0S.MY3jR
        public androidx.collection.UvR31Td aXYSYCVY() {
            return this.ivfTYNl;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public void eLbhX59K(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
            Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            MY3jR mY3jR = (MY3jR) afGFIA;
            uTIfLNK0(mY3jR.aXYSYCVY());
            this.osx7Pl0E = mY3jR.osx7Pl0E;
            this.dUI84 = mY3jR.dUI84;
        }

        @Override // androidx.compose.runtime.I1KGSb0S.MY3jR
        public Object eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public final void mTWLV(int i10) {
            this.eLbhX59K = i10;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
        public final int q1ORKN(I1KGSb0S i1KGSb0S, androidx.compose.runtime.snapshots.Lx1jI lx1jI) {
            androidx.collection.UvR31Td uvR31TdAXYSYCVY;
            int iELbhX59K;
            int iBsO5Vo;
            Object[] objArrOyaOvpOs;
            int i10;
            int i11;
            synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                uvR31TdAXYSYCVY = aXYSYCVY();
            }
            int i12 = 7;
            if (!uvR31TdAXYSYCVY.dUI84()) {
                return 7;
            }
            androidx.compose.runtime.collection.AAnYcst aAnYcstELbhX59K = SvaBAkIt.eLbhX59K();
            int iBsO5Vo2 = aAnYcstELbhX59K.bsO5Vo();
            if (iBsO5Vo2 > 0) {
                Object[] objArrOyaOvpOs2 = aAnYcstELbhX59K.oyaOvpOs();
                int i13 = 0;
                do {
                    ((UjGBKKw) objArrOyaOvpOs2[i13]).aXYSYCVY(i1KGSb0S);
                    i13++;
                } while (i13 < iBsO5Vo2);
            }
            try {
                Object[] objArr = uvR31TdAXYSYCVY.aXYSYCVY;
                int[] iArr = uvR31TdAXYSYCVY.eLbhX59K;
                long[] jArr = uvR31TdAXYSYCVY.eszJ2B0a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iELbhX59K = 7;
                    int i14 = 0;
                    while (true) {
                        long j10 = jArr[i14];
                        if ((((~j10) << i12) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8;
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j10 & 255) < 128) {
                                    int i18 = (i14 << 3) + i17;
                                    Object obj = objArr[i18];
                                    int i19 = iArr[i18];
                                    i11 = i15;
                                    androidx.compose.runtime.snapshots.EY5bX eY5bX = (androidx.compose.runtime.snapshots.EY5bX) obj;
                                    if (i19 == 1) {
                                        androidx.compose.runtime.snapshots.AfGFIA afGFIAFk0tr = eY5bX instanceof RNKsLmd ? ((RNKsLmd) eY5bX).fk0tr(lx1jI) : androidx.compose.runtime.snapshots.VI3TfJlk.z3luKc(eY5bX.sMxPLer(), lx1jI);
                                        iELbhX59K = (((iELbhX59K * 31) + RFQ3AA8.eLbhX59K(afGFIAFk0tr)) * 31) + afGFIAFk0tr.osx7Pl0E();
                                    }
                                } else {
                                    i11 = i15;
                                }
                                j10 >>= i11;
                                i17++;
                                i15 = i11;
                            }
                            if (i16 != i15) {
                                break;
                            }
                        }
                        if (i14 != length) {
                            i14++;
                            i12 = i12;
                        } else {
                            i12 = iELbhX59K;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    iBsO5Vo = aAnYcstELbhX59K.bsO5Vo();
                    if (iBsO5Vo > 0) {
                        objArrOyaOvpOs = aAnYcstELbhX59K.oyaOvpOs();
                        i10 = 0;
                        do {
                            ((UjGBKKw) objArrOyaOvpOs[i10]).eszJ2B0a(i1KGSb0S);
                            i10++;
                        } while (i10 < iBsO5Vo);
                    }
                    return iELbhX59K;
                }
                iELbhX59K = i12;
                Unit unit2 = Unit.INSTANCE;
                iBsO5Vo = aAnYcstELbhX59K.bsO5Vo();
                if (iBsO5Vo > 0) {
                    objArrOyaOvpOs = aAnYcstELbhX59K.oyaOvpOs();
                    i10 = 0;
                    do {
                        ((UjGBKKw) objArrOyaOvpOs[i10]).eszJ2B0a(i1KGSb0S);
                        i10++;
                    } while (i10 < iBsO5Vo);
                }
                return iELbhX59K;
            } catch (Throwable th2) {
                int iBsO5Vo3 = aAnYcstELbhX59K.bsO5Vo();
                if (iBsO5Vo3 > 0) {
                    Object[] objArrOyaOvpOs3 = aAnYcstELbhX59K.oyaOvpOs();
                    int i20 = 0;
                    do {
                        ((UjGBKKw) objArrOyaOvpOs3[i20]).eszJ2B0a(i1KGSb0S);
                        i20++;
                    } while (i20 < iBsO5Vo3);
                }
                throw th2;
            }
        }

        public final boolean qLLw0g(I1KGSb0S i1KGSb0S, androidx.compose.runtime.snapshots.Lx1jI lx1jI) {
            boolean z10;
            boolean z11;
            synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                z10 = true;
                z11 = (this.eLbhX59K == lx1jI.osx7Pl0E() && this.zDWsfFRp == lx1jI.zPJpxWz()) ? false : true;
            }
            if (this.osx7Pl0E == zPJpxWz || (z11 && this.dUI84 != q1ORKN(i1KGSb0S, lx1jI))) {
                z10 = false;
            }
            if (!z10 || !z11) {
                return z10;
            }
            synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                this.eLbhX59K = lx1jI.osx7Pl0E();
                this.zDWsfFRp = lx1jI.zPJpxWz();
                Unit unit = Unit.INSTANCE;
            }
            return z10;
        }

        public final void rJCQt16(int i10) {
            this.zDWsfFRp = i10;
        }

        public void uTIfLNK0(androidx.collection.UvR31Td uvR31Td) {
            this.ivfTYNl = uvR31Td;
        }

        public final void uYRSwDm(Object obj) {
            this.osx7Pl0E = obj;
        }

        public final void yxejkub(int i10) {
            this.dUI84 = i10;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public androidx.compose.runtime.snapshots.AfGFIA zDWsfFRp() {
            return new MY3jR();
        }

        public final Object zPJpxWz() {
            return this.osx7Pl0E;
        }
    }

    public RNKsLmd(Function0 function0, KeEzd6Yp keEzd6Yp) {
        this.vo5p9AUA = function0;
        this.gmzPK = keEzd6Yp;
    }

    @Override // androidx.compose.runtime.I1KGSb0S
    public KeEzd6Yp eLbhX59K() {
        return this.gmzPK;
    }

    public final String egsKh() {
        MY3jR mY3jR = (MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(this.zYD7SXW6);
        return mY3jR.qLLw0g(this, androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.eLbhX59K()) ? String.valueOf(mY3jR.zPJpxWz()) : "<Not calculated>";
    }

    public final androidx.compose.runtime.snapshots.AfGFIA fk0tr(androidx.compose.runtime.snapshots.Lx1jI lx1jI) {
        return z3luKc((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.z3luKc(this.zYD7SXW6, lx1jI), lx1jI, false, this.vo5p9AUA);
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    public Object getValue() {
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
        Function1 function1OZ7qYn = mY3jR.eLbhX59K().oZ7qYn();
        if (function1OZ7qYn != null) {
            function1OZ7qYn.invoke(this);
        }
        androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K = mY3jR.eLbhX59K();
        return z3luKc((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.z3luKc(this.zYD7SXW6, lx1jIELbhX59K), lx1jIELbhX59K, true, this.vo5p9AUA).zPJpxWz();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public void q1ORKN(androidx.compose.runtime.snapshots.AfGFIA afGFIA) {
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.zYD7SXW6 = (MY3jR) afGFIA;
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public androidx.compose.runtime.snapshots.AfGFIA sMxPLer() {
        return this.zYD7SXW6;
    }

    public String toString() {
        return "DerivedState(value=" + egsKh() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.I1KGSb0S
    public I1KGSb0S.MY3jR wtGiK9b() {
        androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.eLbhX59K();
        return z3luKc((MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.z3luKc(this.zYD7SXW6, lx1jIELbhX59K), lx1jIELbhX59K, false, this.vo5p9AUA);
    }

    public final MY3jR z3luKc(MY3jR mY3jR, androidx.compose.runtime.snapshots.Lx1jI lx1jI, boolean z10, Function0 function0) throws Throwable {
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR2;
        KeEzd6Yp keEzd6YpELbhX59K;
        int i10;
        MY3jR mY3jR3 = mY3jR;
        boolean z11 = true;
        if (!mY3jR3.qLLw0g(this, lx1jI)) {
            int i11 = 0;
            androidx.collection.Qq2TyU2J qq2TyU2J = new androidx.collection.Qq2TyU2J(0, 1, null);
            androidx.compose.runtime.internal.LNd998w lNd998w = (androidx.compose.runtime.internal.LNd998w) JnxaAci.eszJ2B0a.eszJ2B0a();
            if (lNd998w == null) {
                lNd998w = new androidx.compose.runtime.internal.LNd998w(0);
                JnxaAci.eszJ2B0a.aXYSYCVY(lNd998w);
            }
            int iEszJ2B0a = lNd998w.eszJ2B0a();
            androidx.compose.runtime.collection.AAnYcst aAnYcstELbhX59K = SvaBAkIt.eLbhX59K();
            int iBsO5Vo = aAnYcstELbhX59K.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcstELbhX59K.oyaOvpOs();
                int i12 = 0;
                do {
                    ((UjGBKKw) objArrOyaOvpOs[i12]).aXYSYCVY(this);
                    i12++;
                } while (i12 < iBsO5Vo);
            }
            try {
                lNd998w.aXYSYCVY(iEszJ2B0a + 1);
                Object objOZ7qYn = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl.oZ7qYn(new AAnYcst(lNd998w, qq2TyU2J, iEszJ2B0a), null, function0);
                lNd998w.aXYSYCVY(iEszJ2B0a);
                int iBsO5Vo2 = aAnYcstELbhX59K.bsO5Vo();
                if (iBsO5Vo2 > 0) {
                    Object[] objArrOyaOvpOs2 = aAnYcstELbhX59K.oyaOvpOs();
                    do {
                        ((UjGBKKw) objArrOyaOvpOs2[i11]).eszJ2B0a(this);
                        i11++;
                    } while (i11 < iBsO5Vo2);
                }
                synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                    try {
                        mY3jR2 = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                        androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K = mY3jR2.eLbhX59K();
                        if (mY3jR3.zPJpxWz() == MY3jR.oZ7qYn.eszJ2B0a() || (keEzd6YpELbhX59K = eLbhX59K()) == null || !keEzd6YpELbhX59K.eszJ2B0a(objOZ7qYn, mY3jR3.zPJpxWz())) {
                            mY3jR3 = (MY3jR) androidx.compose.runtime.snapshots.VI3TfJlk.aNB31q(this.zYD7SXW6, this, lx1jIELbhX59K);
                            mY3jR3.uTIfLNK0(qq2TyU2J);
                            mY3jR3.yxejkub(mY3jR3.q1ORKN(this, lx1jIELbhX59K));
                            mY3jR3.uYRSwDm(objOZ7qYn);
                        } else {
                            mY3jR3.uTIfLNK0(qq2TyU2J);
                            mY3jR3.yxejkub(mY3jR3.q1ORKN(this, lx1jIELbhX59K));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                androidx.compose.runtime.internal.LNd998w lNd998w2 = (androidx.compose.runtime.internal.LNd998w) JnxaAci.eszJ2B0a.eszJ2B0a();
                if (lNd998w2 == null || lNd998w2.eszJ2B0a() != 0) {
                    return mY3jR3;
                }
                mY3jR2.dUI84();
                synchronized (androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()) {
                    androidx.compose.runtime.snapshots.Lx1jI lx1jIELbhX59K2 = mY3jR2.eLbhX59K();
                    mY3jR3.mTWLV(lx1jIELbhX59K2.osx7Pl0E());
                    mY3jR3.rJCQt16(lx1jIELbhX59K2.zPJpxWz());
                    Unit unit = Unit.INSTANCE;
                }
                return mY3jR3;
            } catch (Throwable th3) {
                int iBsO5Vo3 = aAnYcstELbhX59K.bsO5Vo();
                if (iBsO5Vo3 > 0) {
                    Object[] objArrOyaOvpOs3 = aAnYcstELbhX59K.oyaOvpOs();
                    int i13 = 0;
                    do {
                        ((UjGBKKw) objArrOyaOvpOs3[i13]).eszJ2B0a(this);
                        i13++;
                    } while (i13 < iBsO5Vo3);
                }
                throw th3;
            }
        }
        if (z10) {
            androidx.compose.runtime.collection.AAnYcst aAnYcstELbhX59K2 = SvaBAkIt.eLbhX59K();
            int iBsO5Vo4 = aAnYcstELbhX59K2.bsO5Vo();
            if (iBsO5Vo4 > 0) {
                Object[] objArrOyaOvpOs4 = aAnYcstELbhX59K2.oyaOvpOs();
                int i14 = 0;
                do {
                    ((UjGBKKw) objArrOyaOvpOs4[i14]).aXYSYCVY(this);
                    i14++;
                } while (i14 < iBsO5Vo4);
            }
            try {
                androidx.collection.UvR31Td uvR31TdAXYSYCVY = mY3jR3.aXYSYCVY();
                androidx.compose.runtime.internal.LNd998w lNd998w3 = (androidx.compose.runtime.internal.LNd998w) JnxaAci.eszJ2B0a.eszJ2B0a();
                if (lNd998w3 == null) {
                    lNd998w3 = new androidx.compose.runtime.internal.LNd998w(0);
                    JnxaAci.eszJ2B0a.aXYSYCVY(lNd998w3);
                }
                int iEszJ2B0a2 = lNd998w3.eszJ2B0a();
                Object[] objArr = uvR31TdAXYSYCVY.aXYSYCVY;
                int[] iArr = uvR31TdAXYSYCVY.eLbhX59K;
                long[] jArr = uvR31TdAXYSYCVY.eszJ2B0a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j10 = jArr[i15];
                        boolean z12 = z11;
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8;
                            int i17 = 8 - ((~(i15 - length)) >>> 31);
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j10 & 255) < 128) {
                                    int i19 = (i15 << 3) + i18;
                                    try {
                                        i10 = i16;
                                        androidx.compose.runtime.snapshots.EY5bX eY5bX = (androidx.compose.runtime.snapshots.EY5bX) objArr[i19];
                                        lNd998w3.aXYSYCVY(iEszJ2B0a2 + iArr[i19]);
                                        Function1 function1OZ7qYn = lx1jI.oZ7qYn();
                                        if (function1OZ7qYn != null) {
                                            function1OZ7qYn.invoke(eY5bX);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        int iBsO5Vo5 = aAnYcstELbhX59K2.bsO5Vo();
                                        if (iBsO5Vo5 > 0) {
                                            Object[] objArrOyaOvpOs5 = aAnYcstELbhX59K2.oyaOvpOs();
                                            int i20 = 0;
                                            do {
                                                ((UjGBKKw) objArrOyaOvpOs5[i20]).eszJ2B0a(this);
                                                i20++;
                                            } while (i20 < iBsO5Vo5);
                                        }
                                        throw th;
                                    }
                                } else {
                                    i10 = i16;
                                }
                                j10 >>= i10;
                                i18++;
                                i16 = i10;
                            }
                            if (i17 != i16) {
                                break;
                            }
                        }
                        if (i15 == length) {
                            break;
                        }
                        i15++;
                        z11 = z12;
                    }
                }
                lNd998w3.aXYSYCVY(iEszJ2B0a2);
                Unit unit2 = Unit.INSTANCE;
                int iBsO5Vo6 = aAnYcstELbhX59K2.bsO5Vo();
                if (iBsO5Vo6 > 0) {
                    Object[] objArrOyaOvpOs6 = aAnYcstELbhX59K2.oyaOvpOs();
                    int i21 = 0;
                    do {
                        ((UjGBKKw) objArrOyaOvpOs6[i21]).eszJ2B0a(this);
                        i21++;
                    } while (i21 < iBsO5Vo6);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        return mY3jR3;
    }
}
