package androidx.compose.runtime.snapshots;

import androidx.collection.ECK8f;
import androidx.collection.UvR31Td;
import androidx.compose.runtime.CpUzy;
import androidx.compose.runtime.KeEzd6Yp;
import androidx.compose.runtime.SvaBAkIt;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public static final int qLLw0g = 8;
    public XbU7b dUI84;
    public boolean eLbhX59K;
    public final Function1 eszJ2B0a;
    public boolean oZ7qYn;
    public MY3jR rjljd6i;
    public final AtomicReference aXYSYCVY = new AtomicReference(null);
    public final Function2 zDWsfFRp = new AAnYcst();
    public final Function1 ivfTYNl = new RFQ3AA8();
    public final androidx.compose.runtime.collection.AAnYcst osx7Pl0E = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);
    public long zPJpxWz = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Set<? extends Object>) obj, (Lx1jI) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<? extends Object> set, Lx1jI lx1jI) {
            RkdvoZ.this.rjljd6i(set);
            if (RkdvoZ.this.uTIfLNK0()) {
                RkdvoZ.this.jAM6dcNA();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m185invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m185invoke() {
            do {
                androidx.compose.runtime.collection.AAnYcst aAnYcst = RkdvoZ.this.osx7Pl0E;
                RkdvoZ rkdvoZ = RkdvoZ.this;
                synchronized (aAnYcst) {
                    try {
                        if (!rkdvoZ.eLbhX59K) {
                            rkdvoZ.eLbhX59K = true;
                            try {
                                androidx.compose.runtime.collection.AAnYcst aAnYcst2 = rkdvoZ.osx7Pl0E;
                                int iBsO5Vo = aAnYcst2.bsO5Vo();
                                if (iBsO5Vo > 0) {
                                    Object[] objArrOyaOvpOs = aAnYcst2.oyaOvpOs();
                                    int i10 = 0;
                                    do {
                                        ((MY3jR) objArrOyaOvpOs[i10]).oZ7qYn();
                                        i10++;
                                    } while (i10 < iBsO5Vo);
                                }
                                rkdvoZ.eLbhX59K = false;
                            } catch (Throwable th2) {
                                rkdvoZ.eLbhX59K = false;
                                throw th2;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } while (RkdvoZ.this.uTIfLNK0());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Object aXYSYCVY;
        public androidx.collection.Qq2TyU2J eLbhX59K;
        public final Function1 eszJ2B0a;
        public int zPJpxWz;
        public int zDWsfFRp = -1;
        public final androidx.compose.runtime.collection.XbU7b ivfTYNl = new androidx.compose.runtime.collection.XbU7b();
        public final androidx.collection.I1KGSb0S osx7Pl0E = new androidx.collection.I1KGSb0S(0, 1, null);
        public final androidx.collection.UjGBKKw dUI84 = new androidx.collection.UjGBKKw(0, 1, null);
        public final androidx.compose.runtime.collection.AAnYcst oZ7qYn = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.runtime.I1KGSb0S[16], 0);
        public final androidx.compose.runtime.UjGBKKw rjljd6i = new C0502MY3jR();
        public final androidx.compose.runtime.collection.XbU7b qLLw0g = new androidx.compose.runtime.collection.XbU7b();
        public final HashMap q1ORKN = new HashMap();

        /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.RkdvoZ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0502MY3jR implements androidx.compose.runtime.UjGBKKw {
            public C0502MY3jR() {
            }

            @Override // androidx.compose.runtime.UjGBKKw
            public void aXYSYCVY(androidx.compose.runtime.I1KGSb0S i1KGSb0S) {
                MY3jR.this.zPJpxWz++;
            }

            @Override // androidx.compose.runtime.UjGBKKw
            public void eszJ2B0a(androidx.compose.runtime.I1KGSb0S i1KGSb0S) {
                MY3jR.this.zPJpxWz--;
            }
        }

        public MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        public final boolean dUI84() {
            return this.osx7Pl0E.dUI84();
        }

        public final void eLbhX59K() {
            this.ivfTYNl.aXYSYCVY();
            this.osx7Pl0E.rjljd6i();
            this.qLLw0g.aXYSYCVY();
            this.q1ORKN.clear();
        }

        public final void ivfTYNl(Object obj) {
            androidx.collection.Qq2TyU2J qq2TyU2J = (androidx.collection.Qq2TyU2J) this.osx7Pl0E.mTWLV(obj);
            if (qq2TyU2J == null) {
                return;
            }
            Object[] objArr = qq2TyU2J.aXYSYCVY;
            int[] iArr = qq2TyU2J.eLbhX59K;
            long[] jArr = qq2TyU2J.eszJ2B0a;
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
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj2 = objArr[i13];
                            int i14 = iArr[i13];
                            uTIfLNK0(obj, obj2);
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

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0046 A[LOOP:0: B:5:0x0011->B:15:0x0046, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:19:0x0049 A[EDGE_INSN: B:19:0x0049->B:16:0x0049 BREAK  A[LOOP:0: B:5:0x0011->B:15:0x0046], SYNTHETIC] */
        public final void oZ7qYn() {
            androidx.collection.UjGBKKw ujGBKKw = this.dUI84;
            Function1 function1 = this.eszJ2B0a;
            Object[] objArr = ujGBKKw.aXYSYCVY;
            long[] jArr = ujGBKKw.eszJ2B0a;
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
                                function1.invoke(objArr[(i10 << 3) + i12]);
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
            ujGBKKw.uTIfLNK0();
        }

        public final Function1 osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public final void q1ORKN(Object obj, int i10, Object obj2, androidx.collection.Qq2TyU2J qq2TyU2J) {
            int i11;
            int i12;
            int i13;
            if (this.zPJpxWz > 0) {
                return;
            }
            int iYxejkub = qq2TyU2J.yxejkub(obj, i10, -1);
            int i14 = 2;
            if (!(obj instanceof androidx.compose.runtime.I1KGSb0S) || iYxejkub == i10) {
                i11 = 2;
                i12 = -1;
            } else {
                androidx.compose.runtime.I1KGSb0S.MY3jR mY3jRWtGiK9b = ((androidx.compose.runtime.I1KGSb0S) obj).wtGiK9b();
                this.q1ORKN.put(obj, mY3jRWtGiK9b.eszJ2B0a());
                UvR31Td uvR31TdAXYSYCVY = mY3jRWtGiK9b.aXYSYCVY();
                androidx.compose.runtime.collection.XbU7b xbU7b = this.qLLw0g;
                xbU7b.dUI84(obj);
                Object[] objArr = uvR31TdAXYSYCVY.aXYSYCVY;
                long[] jArr = uvR31TdAXYSYCVY.eszJ2B0a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j10 = jArr[i15];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j10 & 255) < 128) {
                                    i13 = i14;
                                    EY5bX eY5bX = (EY5bX) objArr[(i15 << 3) + i17];
                                    if (eY5bX instanceof Qq2TyU2J) {
                                        ((Qq2TyU2J) eY5bX).gA0EO(W7Cnq5.eszJ2B0a(i13));
                                    }
                                    xbU7b.eszJ2B0a(eY5bX, obj);
                                } else {
                                    i13 = i14;
                                }
                                j10 >>= 8;
                                i17++;
                                i14 = i13;
                            }
                            i11 = i14;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            i11 = i14;
                        }
                        if (i15 == length) {
                            break;
                        }
                        i15++;
                        i14 = i11;
                    }
                } else {
                    i11 = 2;
                }
                i12 = -1;
            }
            if (iYxejkub == i12) {
                if (obj instanceof Qq2TyU2J) {
                    ((Qq2TyU2J) obj).gA0EO(W7Cnq5.eszJ2B0a(i11));
                }
                this.ivfTYNl.eszJ2B0a(obj, obj2);
            }
        }

        public final void qLLw0g(Object obj) {
            Object obj2 = this.aXYSYCVY;
            Intrinsics.checkNotNull(obj2);
            int i10 = this.zDWsfFRp;
            androidx.collection.Qq2TyU2J qq2TyU2J = this.eLbhX59K;
            if (qq2TyU2J == null) {
                qq2TyU2J = new androidx.collection.Qq2TyU2J(0, 1, null);
                this.eLbhX59K = qq2TyU2J;
                this.osx7Pl0E.rtsRj(obj2, qq2TyU2J);
                Unit unit = Unit.INSTANCE;
            }
            q1ORKN(obj, i10, obj2, qq2TyU2J);
        }

        public final void rjljd6i(Object obj, Function1 function1, Function0 function0) {
            Object obj2 = this.aXYSYCVY;
            androidx.collection.Qq2TyU2J qq2TyU2J = this.eLbhX59K;
            int i10 = this.zDWsfFRp;
            this.aXYSYCVY = obj;
            this.eLbhX59K = (androidx.collection.Qq2TyU2J) this.osx7Pl0E.eLbhX59K(obj);
            if (this.zDWsfFRp == -1) {
                this.zDWsfFRp = VI3TfJlk.egsKh().osx7Pl0E();
            }
            androidx.compose.runtime.UjGBKKw ujGBKKw = this.rjljd6i;
            androidx.compose.runtime.collection.AAnYcst aAnYcstELbhX59K = SvaBAkIt.eLbhX59K();
            try {
                aAnYcstELbhX59K.eLbhX59K(ujGBKKw);
                Lx1jI.ivfTYNl.oZ7qYn(function1, null, function0);
                aAnYcstELbhX59K.jdF33N(aAnYcstELbhX59K.bsO5Vo() - 1);
                Object obj3 = this.aXYSYCVY;
                Intrinsics.checkNotNull(obj3);
                zDWsfFRp(obj3);
                this.aXYSYCVY = obj2;
                this.eLbhX59K = qq2TyU2J;
                this.zDWsfFRp = i10;
            } catch (Throwable th2) {
                aAnYcstELbhX59K.jdF33N(aAnYcstELbhX59K.bsO5Vo() - 1);
                throw th2;
            }
        }

        public final void uTIfLNK0(Object obj, Object obj2) {
            this.ivfTYNl.osx7Pl0E(obj2, obj);
            if (!(obj2 instanceof androidx.compose.runtime.I1KGSb0S) || this.ivfTYNl.eLbhX59K(obj2)) {
                return;
            }
            this.qLLw0g.dUI84(obj2);
            this.q1ORKN.remove(obj2);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        public final void uYRSwDm(Function1 function1) {
            long[] jArr;
            long[] jArr2;
            long j10;
            char c10;
            long j11;
            int i10;
            androidx.collection.I1KGSb0S i1KGSb0S = this.osx7Pl0E;
            long[] jArr3 = i1KGSb0S.eszJ2B0a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j12 = jArr3[i11];
                char c11 = 7;
                long j13 = -9187201950435737472L;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j12 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            c10 = c11;
                            Object obj = i1KGSb0S.aXYSYCVY[i15];
                            j11 = j13;
                            androidx.collection.Qq2TyU2J qq2TyU2J = (androidx.collection.Qq2TyU2J) i1KGSb0S.eLbhX59K[i15];
                            Boolean bool = (Boolean) function1.invoke(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = qq2TyU2J.aXYSYCVY;
                                int[] iArr = qq2TyU2J.eLbhX59K;
                                long[] jArr4 = qq2TyU2J.eszJ2B0a;
                                int i16 = i12;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                    int i17 = 0;
                                    while (true) {
                                        long j14 = jArr4[i17];
                                        long[] jArr5 = jArr4;
                                        if ((((~j14) << c10) & j14 & j11) != j11) {
                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                            for (int i19 = 0; i19 < i18; i19++) {
                                                if ((j14 & 255) < 128) {
                                                    int i20 = (i17 << 3) + i19;
                                                    Object obj2 = objArr[i20];
                                                    int i21 = iArr[i20];
                                                    uTIfLNK0(obj, obj2);
                                                }
                                                j14 >>= i16;
                                            }
                                            if (i18 != i16) {
                                                break;
                                            }
                                            if (i17 != length2) {
                                                break;
                                            }
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        } else if (i17 != length2) {
                                            break;
                                            break;
                                        } else {
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                }
                            } else {
                                jArr2 = jArr3;
                                j10 = j12;
                            }
                            if (bool.booleanValue()) {
                                i1KGSb0S.rJCQt16(i15);
                            }
                            i10 = 8;
                        } else {
                            jArr2 = jArr3;
                            j10 = j12;
                            c10 = c11;
                            j11 = j13;
                            i10 = i12;
                        }
                        i14++;
                        i12 = i10;
                        j12 = j10 >> i10;
                        c11 = c10;
                        j13 = j11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i13 != i12) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i11 == length) {
                    return;
                }
                i11++;
                jArr3 = jArr;
            }
        }

        public final void yxejkub(androidx.compose.runtime.I1KGSb0S i1KGSb0S) {
            long[] jArr;
            androidx.collection.Qq2TyU2J qq2TyU2J;
            androidx.collection.I1KGSb0S i1KGSb0S2 = this.osx7Pl0E;
            int iOsx7Pl0E = VI3TfJlk.egsKh().osx7Pl0E();
            Object objELbhX59K = this.ivfTYNl.zDWsfFRp().eLbhX59K(i1KGSb0S);
            if (objELbhX59K == null) {
                return;
            }
            if (!(objELbhX59K instanceof androidx.collection.UjGBKKw)) {
                androidx.collection.Qq2TyU2J qq2TyU2J2 = (androidx.collection.Qq2TyU2J) i1KGSb0S2.eLbhX59K(objELbhX59K);
                if (qq2TyU2J2 == null) {
                    qq2TyU2J2 = new androidx.collection.Qq2TyU2J(0, 1, null);
                    i1KGSb0S2.rtsRj(objELbhX59K, qq2TyU2J2);
                    Unit unit = Unit.INSTANCE;
                }
                q1ORKN(i1KGSb0S, iOsx7Pl0E, objELbhX59K, qq2TyU2J2);
                return;
            }
            androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) objELbhX59K;
            Object[] objArr = ujGBKKw.aXYSYCVY;
            long[] jArr2 = ujGBKKw.eszJ2B0a;
            int length = jArr2.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8;
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j10 & 255) < 128) {
                            Object obj = objArr[(i10 << 3) + i13];
                            androidx.collection.Qq2TyU2J qq2TyU2J3 = (androidx.collection.Qq2TyU2J) i1KGSb0S2.eLbhX59K(obj);
                            if (qq2TyU2J3 == null) {
                                qq2TyU2J = new androidx.collection.Qq2TyU2J(0, 1, null);
                                i1KGSb0S2.rtsRj(obj, qq2TyU2J);
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                qq2TyU2J = qq2TyU2J3;
                            }
                            q1ORKN(i1KGSb0S, iOsx7Pl0E, obj, qq2TyU2J);
                        }
                        j10 >>= i11;
                        i13++;
                        i11 = i11;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i12 != i11) {
                        return;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i10 == length) {
                    return;
                }
                i10++;
                jArr2 = jArr;
            }
        }

        public final void zDWsfFRp(Object obj) {
            int i10 = this.zDWsfFRp;
            androidx.collection.Qq2TyU2J qq2TyU2J = this.eLbhX59K;
            if (qq2TyU2J == null) {
                return;
            }
            long[] jArr = qq2TyU2J.eszJ2B0a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj2 = qq2TyU2J.aXYSYCVY[i14];
                            boolean z10 = qq2TyU2J.eLbhX59K[i14] != i10;
                            if (z10) {
                                uTIfLNK0(obj, obj2);
                            }
                            if (z10) {
                                qq2TyU2J.mTWLV(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        return;
                    }
                }
                if (i11 == length) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0243  */
        /* JADX WARN: Code duplicated, block: B:118:0x029d A[DONT_INVERT, PHI: r11
  0x029d: PHI (r11v42 boolean) = (r11v41 boolean), (r11v43 boolean) binds: [B:109:0x0274, B:117:0x029b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:119:0x029f A[LOOP:6: B:108:0x026a->B:119:0x029f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:177:0x040a A[DONT_INVERT, PHI: r13
  0x040a: PHI (r13v5 boolean) = (r13v4 boolean), (r13v7 boolean) binds: [B:168:0x03dd, B:176:0x0408] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:178:0x040c A[LOOP:14: B:167:0x03cf->B:178:0x040c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:214:0x04c9 A[DONT_INVERT, PHI: r11
  0x04c9: PHI (r11v14 boolean) = (r11v13 boolean), (r11v15 boolean) binds: [B:205:0x04a0, B:213:0x04c7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:215:0x04cb A[LOOP:18: B:204:0x0496->B:215:0x04cb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:218:0x04da  */
        /* JADX WARN: Code duplicated, block: B:262:0x015f A[EDGE_INSN: B:262:0x015f->B:59:0x015f BREAK  A[LOOP:4: B:46:0x011a->B:58:0x0156], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:267:0x02a7 A[EDGE_INSN: B:267:0x02a7->B:121:0x02a7 BREAK  A[LOOP:6: B:108:0x026a->B:119:0x029f], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:271:0x024f A[EDGE_INSN: B:271:0x024f->B:101:0x024f BREAK  A[LOOP:8: B:86:0x01ff->B:97:0x0234], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:286:0x0413 A[EDGE_INSN: B:286:0x0413->B:179:0x0413 BREAK  A[LOOP:14: B:167:0x03cf->B:178:0x040c], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:294:0x04de A[EDGE_INSN: B:294:0x04de->B:219:0x04de BREAK  A[LOOP:18: B:204:0x0496->B:215:0x04cb], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0154 A[DONT_INVERT, PHI: r39
  0x0154: PHI (r39v2 boolean) = (r39v1 boolean), (r39v4 boolean) binds: [B:47:0x0128, B:56:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x0156 A[LOOP:4: B:46:0x011a->B:58:0x0156, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:96:0x0232 A[DONT_INVERT, PHI: r11
  0x0232: PHI (r11v51 boolean) = (r11v50 boolean), (r11v52 boolean) binds: [B:87:0x0209, B:95:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:97:0x0234 A[LOOP:8: B:86:0x01ff->B:97:0x0234, LOOP_END] */
        public final boolean zPJpxWz(Set set) {
            boolean z10;
            Iterator it2;
            androidx.compose.runtime.collection.XbU7b xbU7b;
            Object objELbhX59K;
            long[] jArr;
            Iterator it3;
            androidx.compose.runtime.collection.XbU7b xbU7b2;
            long[] jArr2;
            long[] jArr3;
            androidx.compose.runtime.collection.XbU7b xbU7b3;
            Object[] objArr;
            String str;
            int i10;
            androidx.compose.runtime.collection.XbU7b xbU7b4;
            Object[] objArr2;
            String str2;
            int i11;
            int i12;
            long j10;
            int i13;
            int i14;
            Object objELbhX59K2;
            Object[] objArr3;
            int i15;
            long j11;
            androidx.compose.runtime.collection.XbU7b xbU7b5 = this.qLLw0g;
            HashMap map = this.q1ORKN;
            androidx.compose.runtime.collection.XbU7b xbU7b6 = this.ivfTYNl;
            androidx.collection.UjGBKKw ujGBKKw = this.dUI84;
            String str3 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            int i16 = 8;
            int i17 = 0;
            if (set instanceof androidx.compose.runtime.collection.LNd998w) {
                ECK8f eCK8fELbhX59K = ((androidx.compose.runtime.collection.LNd998w) set).eLbhX59K();
                Object[] objArr4 = eCK8fELbhX59K.aXYSYCVY;
                long[] jArr4 = eCK8fELbhX59K.eszJ2B0a;
                int length = jArr4.length - 2;
                if (length >= 0) {
                    int i18 = 0;
                    z10 = false;
                    while (true) {
                        long j12 = jArr4[i18];
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8 - ((~(i18 - length)) >>> 31);
                            int i20 = 0;
                            while (i20 < i19) {
                                if ((j12 & 255) < 128) {
                                    int i21 = i16;
                                    Object obj = objArr4[(i18 << 3) + i20];
                                    if (obj instanceof Qq2TyU2J) {
                                        xbU7b4 = xbU7b6;
                                        if (!((Qq2TyU2J) obj).jdF33N(W7Cnq5.eszJ2B0a(2))) {
                                            objArr2 = objArr4;
                                            str2 = str3;
                                            i11 = length;
                                            i12 = i18;
                                            j10 = j12;
                                            i13 = i19;
                                        }
                                        i14 = 8;
                                    } else {
                                        xbU7b4 = xbU7b6;
                                    }
                                    if (!xbU7b5.eLbhX59K(obj) || (objELbhX59K2 = xbU7b5.zDWsfFRp().eLbhX59K(obj)) == null) {
                                        objArr2 = objArr4;
                                        str2 = str3;
                                        i11 = length;
                                        i12 = i18;
                                        j10 = j12;
                                        i13 = i19;
                                    } else if (objELbhX59K2 instanceof androidx.collection.UjGBKKw) {
                                        androidx.collection.UjGBKKw ujGBKKw2 = (androidx.collection.UjGBKKw) objELbhX59K2;
                                        Object[] objArr5 = ujGBKKw2.aXYSYCVY;
                                        long[] jArr5 = ujGBKKw2.eszJ2B0a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            j10 = j12;
                                            int i22 = 0;
                                            boolean z11 = z10;
                                            while (true) {
                                                long j13 = jArr5[i22];
                                                i11 = length;
                                                i12 = i18;
                                                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i23 = 8 - ((~(i22 - length2)) >>> 31);
                                                    int i24 = 0;
                                                    while (i24 < i23) {
                                                        if ((j13 & 255) < 128) {
                                                            objArr3 = objArr4;
                                                            androidx.compose.runtime.I1KGSb0S i1KGSb0S = (androidx.compose.runtime.I1KGSb0S) objArr5[(i22 << 3) + i24];
                                                            Intrinsics.checkNotNull(i1KGSb0S, str3);
                                                            i15 = i24;
                                                            Object obj2 = map.get(i1KGSb0S);
                                                            KeEzd6Yp keEzd6YpELbhX59K = i1KGSb0S.eLbhX59K();
                                                            if (keEzd6YpELbhX59K == null) {
                                                                keEzd6YpELbhX59K = SvaBAkIt.oyaOvpOs();
                                                            }
                                                            j11 = j13;
                                                            if (keEzd6YpELbhX59K.eszJ2B0a(i1KGSb0S.wtGiK9b().eszJ2B0a(), obj2)) {
                                                                str3 = str3;
                                                                this.oZ7qYn.eLbhX59K(i1KGSb0S);
                                                            } else {
                                                                Object objELbhX59K3 = xbU7b4.zDWsfFRp().eLbhX59K(i1KGSb0S);
                                                                if (objELbhX59K3 != null) {
                                                                    if (objELbhX59K3 instanceof androidx.collection.UjGBKKw) {
                                                                        androidx.collection.UjGBKKw ujGBKKw3 = (androidx.collection.UjGBKKw) objELbhX59K3;
                                                                        Object[] objArr6 = ujGBKKw3.aXYSYCVY;
                                                                        long[] jArr6 = ujGBKKw3.eszJ2B0a;
                                                                        int length3 = jArr6.length - 2;
                                                                        if (length3 >= 0) {
                                                                            boolean z12 = z11;
                                                                            int i25 = 0;
                                                                            while (true) {
                                                                                long j14 = jArr6[i25];
                                                                                long[] jArr7 = jArr6;
                                                                                str3 = str3;
                                                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                                    if (i25 != length3) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i25++;
                                                                                    str3 = str3;
                                                                                    jArr6 = jArr7;
                                                                                    i21 = 8;
                                                                                } else {
                                                                                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                                                                    for (int i27 = 0; i27 < i26; i27++) {
                                                                                        if ((j14 & 255) < 128) {
                                                                                            ujGBKKw.oZ7qYn(objArr6[(i25 << 3) + i27]);
                                                                                            z12 = true;
                                                                                        }
                                                                                        j14 >>= i21;
                                                                                    }
                                                                                    if (i26 != i21) {
                                                                                        break;
                                                                                    }
                                                                                    if (i25 != length3) {
                                                                                        break;
                                                                                    }
                                                                                    i25++;
                                                                                    str3 = str3;
                                                                                    jArr6 = jArr7;
                                                                                    i21 = 8;
                                                                                }
                                                                            }
                                                                            z11 = z12;
                                                                        }
                                                                    } else {
                                                                        str3 = str3;
                                                                        ujGBKKw.oZ7qYn(objELbhX59K3);
                                                                        z11 = true;
                                                                    }
                                                                }
                                                            }
                                                            j13 = j11 >> 8;
                                                            i24 = i15 + 1;
                                                            i21 = 8;
                                                            objArr4 = objArr3;
                                                            i19 = i19;
                                                            str3 = str3;
                                                        } else {
                                                            objArr3 = objArr4;
                                                            i15 = i24;
                                                            j11 = j13;
                                                        }
                                                        j13 = j11 >> 8;
                                                        i24 = i15 + 1;
                                                        i21 = 8;
                                                        objArr4 = objArr3;
                                                        i19 = i19;
                                                        str3 = str3;
                                                    }
                                                    objArr2 = objArr4;
                                                    str2 = str3;
                                                    i13 = i19;
                                                    if (i23 != i21) {
                                                        break;
                                                    }
                                                } else {
                                                    objArr2 = objArr4;
                                                    str2 = str3;
                                                    i13 = i19;
                                                }
                                                if (i22 == length2) {
                                                    break;
                                                }
                                                i22++;
                                                length = i11;
                                                i18 = i12;
                                                objArr4 = objArr2;
                                                i19 = i13;
                                                str3 = str2;
                                                i21 = 8;
                                            }
                                            z10 = z11;
                                        } else {
                                            objArr2 = objArr4;
                                            str2 = str3;
                                            i11 = length;
                                            i12 = i18;
                                            j10 = j12;
                                            i13 = i19;
                                        }
                                    } else {
                                        objArr2 = objArr4;
                                        str2 = str3;
                                        i11 = length;
                                        i12 = i18;
                                        j10 = j12;
                                        i13 = i19;
                                        androidx.compose.runtime.I1KGSb0S i1KGSb0S2 = (androidx.compose.runtime.I1KGSb0S) objELbhX59K2;
                                        Object obj3 = map.get(i1KGSb0S2);
                                        KeEzd6Yp keEzd6YpELbhX59K2 = i1KGSb0S2.eLbhX59K();
                                        if (keEzd6YpELbhX59K2 == null) {
                                            keEzd6YpELbhX59K2 = SvaBAkIt.oyaOvpOs();
                                        }
                                        if (keEzd6YpELbhX59K2.eszJ2B0a(i1KGSb0S2.wtGiK9b().eszJ2B0a(), obj3)) {
                                            this.oZ7qYn.eLbhX59K(i1KGSb0S2);
                                        } else {
                                            Object objELbhX59K4 = xbU7b4.zDWsfFRp().eLbhX59K(i1KGSb0S2);
                                            if (objELbhX59K4 != null) {
                                                if (objELbhX59K4 instanceof androidx.collection.UjGBKKw) {
                                                    androidx.collection.UjGBKKw ujGBKKw4 = (androidx.collection.UjGBKKw) objELbhX59K4;
                                                    Object[] objArr7 = ujGBKKw4.aXYSYCVY;
                                                    long[] jArr8 = ujGBKKw4.eszJ2B0a;
                                                    int length4 = jArr8.length - 2;
                                                    if (length4 >= 0) {
                                                        int i28 = 0;
                                                        while (true) {
                                                            long j15 = jArr8[i28];
                                                            if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                if (i28 != length4) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i28++;
                                                            } else {
                                                                int i29 = 8 - ((~(i28 - length4)) >>> 31);
                                                                for (int i30 = 0; i30 < i29; i30++) {
                                                                    if ((j15 & 255) < 128) {
                                                                        ujGBKKw.oZ7qYn(objArr7[(i28 << 3) + i30]);
                                                                        z10 = true;
                                                                    }
                                                                    j15 >>= 8;
                                                                }
                                                                if (i29 != 8) {
                                                                    break;
                                                                }
                                                                if (i28 != length4) {
                                                                    break;
                                                                }
                                                                i28++;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    ujGBKKw.oZ7qYn(objELbhX59K4);
                                                    z10 = true;
                                                }
                                            }
                                        }
                                    }
                                    Object objELbhX59K5 = xbU7b4.zDWsfFRp().eLbhX59K(obj);
                                    if (objELbhX59K5 != null) {
                                        if (objELbhX59K5 instanceof androidx.collection.UjGBKKw) {
                                            androidx.collection.UjGBKKw ujGBKKw5 = (androidx.collection.UjGBKKw) objELbhX59K5;
                                            Object[] objArr8 = ujGBKKw5.aXYSYCVY;
                                            long[] jArr9 = ujGBKKw5.eszJ2B0a;
                                            int length5 = jArr9.length - 2;
                                            if (length5 >= 0) {
                                                int i31 = 0;
                                                while (true) {
                                                    long j16 = jArr9[i31];
                                                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i31 != length5) {
                                                            break;
                                                            break;
                                                        }
                                                        i31++;
                                                    } else {
                                                        int i32 = 8 - ((~(i31 - length5)) >>> 31);
                                                        for (int i33 = 0; i33 < i32; i33++) {
                                                            if ((j16 & 255) < 128) {
                                                                ujGBKKw.oZ7qYn(objArr8[(i31 << 3) + i33]);
                                                                z10 = true;
                                                            }
                                                            j16 >>= 8;
                                                        }
                                                        if (i32 != 8) {
                                                            break;
                                                        }
                                                        if (i31 != length5) {
                                                            break;
                                                        }
                                                        i31++;
                                                    }
                                                }
                                            }
                                        } else {
                                            ujGBKKw.oZ7qYn(objELbhX59K5);
                                            z10 = true;
                                        }
                                    }
                                    i14 = 8;
                                } else {
                                    xbU7b4 = xbU7b6;
                                    objArr2 = objArr4;
                                    str2 = str3;
                                    i11 = length;
                                    i12 = i18;
                                    j10 = j12;
                                    i13 = i19;
                                    i14 = i16;
                                }
                                j12 = j10 >> i14;
                                i20++;
                                i16 = i14;
                                jArr4 = jArr4;
                                xbU7b6 = xbU7b4;
                                length = i11;
                                i18 = i12;
                                objArr4 = objArr2;
                                i19 = i13;
                                str3 = str2;
                            }
                            jArr3 = jArr4;
                            xbU7b3 = xbU7b6;
                            objArr = objArr4;
                            str = str3;
                            int i34 = length;
                            int i35 = i18;
                            if (i19 != i16) {
                                break;
                            }
                            length = i34;
                            i10 = i35;
                        } else {
                            jArr3 = jArr4;
                            xbU7b3 = xbU7b6;
                            objArr = objArr4;
                            str = str3;
                            i10 = i18;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i18 = i10 + 1;
                        jArr4 = jArr3;
                        xbU7b6 = xbU7b3;
                        objArr4 = objArr;
                        str3 = str;
                        i16 = 8;
                    }
                } else {
                    z10 = false;
                }
            } else {
                Iterator it4 = set.iterator();
                z10 = false;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    if (!(next instanceof Qq2TyU2J) || ((Qq2TyU2J) next).jdF33N(W7Cnq5.eszJ2B0a(2))) {
                        if (!xbU7b5.eLbhX59K(next) || (objELbhX59K = xbU7b5.zDWsfFRp().eLbhX59K(next)) == null) {
                            it2 = it4;
                            xbU7b = xbU7b5;
                        } else if (objELbhX59K instanceof androidx.collection.UjGBKKw) {
                            androidx.collection.UjGBKKw ujGBKKw6 = (androidx.collection.UjGBKKw) objELbhX59K;
                            Object[] objArr9 = ujGBKKw6.aXYSYCVY;
                            long[] jArr10 = ujGBKKw6.eszJ2B0a;
                            int length6 = jArr10.length - 2;
                            if (length6 >= 0) {
                                int i36 = 0;
                                while (true) {
                                    long j17 = jArr10[i36];
                                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i37 = 8 - ((~(i36 - length6)) >>> 31);
                                        int i38 = 0;
                                        while (i38 < i37) {
                                            if ((j17 & 255) < 128) {
                                                androidx.compose.runtime.I1KGSb0S i1KGSb0S3 = (androidx.compose.runtime.I1KGSb0S) objArr9[(i36 << 3) + i38];
                                                it3 = it4;
                                                Intrinsics.checkNotNull(i1KGSb0S3, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                Object obj4 = map.get(i1KGSb0S3);
                                                KeEzd6Yp keEzd6YpELbhX59K3 = i1KGSb0S3.eLbhX59K();
                                                if (keEzd6YpELbhX59K3 == null) {
                                                    keEzd6YpELbhX59K3 = SvaBAkIt.oyaOvpOs();
                                                }
                                                xbU7b2 = xbU7b5;
                                                jArr2 = jArr10;
                                                if (keEzd6YpELbhX59K3.eszJ2B0a(i1KGSb0S3.wtGiK9b().eszJ2B0a(), obj4)) {
                                                    this.oZ7qYn.eLbhX59K(i1KGSb0S3);
                                                } else {
                                                    Object objELbhX59K6 = xbU7b6.zDWsfFRp().eLbhX59K(i1KGSb0S3);
                                                    if (objELbhX59K6 != null) {
                                                        if (objELbhX59K6 instanceof androidx.collection.UjGBKKw) {
                                                            androidx.collection.UjGBKKw ujGBKKw7 = (androidx.collection.UjGBKKw) objELbhX59K6;
                                                            Object[] objArr10 = ujGBKKw7.aXYSYCVY;
                                                            long[] jArr11 = ujGBKKw7.eszJ2B0a;
                                                            int length7 = jArr11.length - 2;
                                                            if (length7 >= 0) {
                                                                int i39 = 0;
                                                                boolean z13 = z10;
                                                                while (true) {
                                                                    long j18 = jArr11[i39];
                                                                    long[] jArr12 = jArr11;
                                                                    Object[] objArr11 = objArr10;
                                                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                        if (i39 != length7) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i39++;
                                                                        objArr10 = objArr11;
                                                                        jArr11 = jArr12;
                                                                    } else {
                                                                        int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                                                        for (int i41 = 0; i41 < i40; i41++) {
                                                                            if ((j18 & 255) < 128) {
                                                                                ujGBKKw.oZ7qYn(objArr11[(i39 << 3) + i41]);
                                                                                z13 = true;
                                                                            }
                                                                            j18 >>= 8;
                                                                        }
                                                                        if (i40 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i39 != length7) {
                                                                            break;
                                                                        }
                                                                        i39++;
                                                                        objArr10 = objArr11;
                                                                        jArr11 = jArr12;
                                                                    }
                                                                }
                                                                z10 = z13;
                                                            }
                                                        } else {
                                                            ujGBKKw.oZ7qYn(objELbhX59K6);
                                                            z10 = true;
                                                        }
                                                    }
                                                }
                                                j17 >>= 8;
                                                i38++;
                                                it4 = it3;
                                                xbU7b5 = xbU7b2;
                                                jArr10 = jArr2;
                                            } else {
                                                it3 = it4;
                                                xbU7b2 = xbU7b5;
                                                jArr2 = jArr10;
                                            }
                                            j17 >>= 8;
                                            i38++;
                                            it4 = it3;
                                            xbU7b5 = xbU7b2;
                                            jArr10 = jArr2;
                                        }
                                        it2 = it4;
                                        xbU7b = xbU7b5;
                                        jArr = jArr10;
                                        if (i37 != 8) {
                                            break;
                                        }
                                    } else {
                                        it2 = it4;
                                        xbU7b = xbU7b5;
                                        jArr = jArr10;
                                    }
                                    if (i36 == length6) {
                                        break;
                                    }
                                    i36++;
                                    it4 = it2;
                                    xbU7b5 = xbU7b;
                                    jArr10 = jArr;
                                }
                            } else {
                                it2 = it4;
                                xbU7b = xbU7b5;
                            }
                        } else {
                            it2 = it4;
                            xbU7b = xbU7b5;
                            androidx.compose.runtime.I1KGSb0S i1KGSb0S4 = (androidx.compose.runtime.I1KGSb0S) objELbhX59K;
                            Object obj5 = map.get(i1KGSb0S4);
                            KeEzd6Yp keEzd6YpELbhX59K4 = i1KGSb0S4.eLbhX59K();
                            if (keEzd6YpELbhX59K4 == null) {
                                keEzd6YpELbhX59K4 = SvaBAkIt.oyaOvpOs();
                            }
                            if (keEzd6YpELbhX59K4.eszJ2B0a(i1KGSb0S4.wtGiK9b().eszJ2B0a(), obj5)) {
                                this.oZ7qYn.eLbhX59K(i1KGSb0S4);
                            } else {
                                Object objELbhX59K7 = xbU7b6.zDWsfFRp().eLbhX59K(i1KGSb0S4);
                                if (objELbhX59K7 != null) {
                                    if (objELbhX59K7 instanceof androidx.collection.UjGBKKw) {
                                        androidx.collection.UjGBKKw ujGBKKw8 = (androidx.collection.UjGBKKw) objELbhX59K7;
                                        Object[] objArr12 = ujGBKKw8.aXYSYCVY;
                                        long[] jArr13 = ujGBKKw8.eszJ2B0a;
                                        int length8 = jArr13.length - 2;
                                        if (length8 >= 0) {
                                            int i42 = 0;
                                            while (true) {
                                                long j19 = jArr13[i42];
                                                if ((((~j19) << 7) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i42 != length8) {
                                                        break;
                                                        break;
                                                    }
                                                    i42++;
                                                } else {
                                                    int i43 = 8 - ((~(i42 - length8)) >>> 31);
                                                    for (int i44 = 0; i44 < i43; i44++) {
                                                        if ((j19 & 255) < 128) {
                                                            ujGBKKw.oZ7qYn(objArr12[(i42 << 3) + i44]);
                                                            z10 = true;
                                                        }
                                                        j19 >>= 8;
                                                    }
                                                    if (i43 != 8) {
                                                        break;
                                                    }
                                                    if (i42 != length8) {
                                                        break;
                                                    }
                                                    i42++;
                                                }
                                            }
                                        }
                                    } else {
                                        ujGBKKw.oZ7qYn(objELbhX59K7);
                                        z10 = true;
                                    }
                                }
                            }
                        }
                        Object objELbhX59K8 = xbU7b6.zDWsfFRp().eLbhX59K(next);
                        if (objELbhX59K8 != null) {
                            if (objELbhX59K8 instanceof androidx.collection.UjGBKKw) {
                                androidx.collection.UjGBKKw ujGBKKw9 = (androidx.collection.UjGBKKw) objELbhX59K8;
                                Object[] objArr13 = ujGBKKw9.aXYSYCVY;
                                long[] jArr14 = ujGBKKw9.eszJ2B0a;
                                int length9 = jArr14.length - 2;
                                if (length9 >= 0) {
                                    int i45 = 0;
                                    while (true) {
                                        long j20 = jArr14[i45];
                                        if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i46 = 8 - ((~(i45 - length9)) >>> 31);
                                            for (int i47 = 0; i47 < i46; i47++) {
                                                if ((j20 & 255) < 128) {
                                                    ujGBKKw.oZ7qYn(objArr13[(i45 << 3) + i47]);
                                                    z10 = true;
                                                }
                                                j20 >>= 8;
                                            }
                                            if (i46 != 8) {
                                                break;
                                            }
                                        }
                                        if (i45 == length9) {
                                            break;
                                        }
                                        i45++;
                                    }
                                }
                            } else {
                                ujGBKKw.oZ7qYn(objELbhX59K8);
                                z10 = true;
                            }
                        }
                        it4 = it2;
                        xbU7b5 = xbU7b;
                    } else {
                        it2 = it4;
                        xbU7b = xbU7b5;
                    }
                    it4 = it2;
                    xbU7b5 = xbU7b;
                }
            }
            if (this.oZ7qYn.eImdmIyv()) {
                androidx.compose.runtime.collection.AAnYcst aAnYcst = this.oZ7qYn;
                int iBsO5Vo = aAnYcst.bsO5Vo();
                if (iBsO5Vo > 0) {
                    Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                    while (true) {
                        yxejkub((androidx.compose.runtime.I1KGSb0S) objArrOyaOvpOs[i17]);
                        int i48 = i17 + 1;
                        if (i48 >= iBsO5Vo) {
                            break;
                        }
                        i17 = i48;
                    }
                }
                this.oZ7qYn.q1ORKN();
            }
            return z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m186invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m186invoke(Object obj) {
            if (RkdvoZ.this.oZ7qYn) {
                return;
            }
            androidx.compose.runtime.collection.AAnYcst aAnYcst = RkdvoZ.this.osx7Pl0E;
            RkdvoZ rkdvoZ = RkdvoZ.this;
            synchronized (aAnYcst) {
                MY3jR mY3jR = rkdvoZ.rjljd6i;
                Intrinsics.checkNotNull(mY3jR);
                mY3jR.qLLw0g(obj);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public RkdvoZ(Function1 function1) {
        this.eszJ2B0a = function1;
    }

    public final void jAM6dcNA() {
        this.eszJ2B0a.invoke(new LNd998w());
    }

    public final Set mTWLV() {
        Object obj;
        Object objSubList;
        Set set;
        do {
            obj = this.aXYSYCVY.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    rJCQt16();
                    throw new KotlinNothingValueException();
                }
                List list = (List) obj;
                Set set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(this.aXYSYCVY, obj, objSubList));
        return set;
    }

    public final void oyaOvpOs() {
        XbU7b xbU7b = this.dUI84;
        if (xbU7b != null) {
            xbU7b.dispose();
        }
    }

    public final void q1ORKN(Function1 function1) {
        synchronized (this.osx7Pl0E) {
            try {
                androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
                int iBsO5Vo = aAnYcst.bsO5Vo();
                int i10 = 0;
                for (int i11 = 0; i11 < iBsO5Vo; i11++) {
                    MY3jR mY3jR = (MY3jR) aAnYcst.oyaOvpOs()[i11];
                    mY3jR.uYRSwDm(function1);
                    if (!mY3jR.dUI84()) {
                        i10++;
                    } else if (i10 > 0) {
                        aAnYcst.oyaOvpOs()[i11 - i10] = aAnYcst.oyaOvpOs()[i11];
                    }
                }
                int i12 = iBsO5Vo - i10;
                ArraysKt.fill(aAnYcst.oyaOvpOs(), (Object) null, i12, iBsO5Vo);
                aAnYcst.egsKh(i12);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void qLLw0g(Object obj) {
        synchronized (this.osx7Pl0E) {
            try {
                androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
                int iBsO5Vo = aAnYcst.bsO5Vo();
                int i10 = 0;
                for (int i11 = 0; i11 < iBsO5Vo; i11++) {
                    MY3jR mY3jR = (MY3jR) aAnYcst.oyaOvpOs()[i11];
                    mY3jR.ivfTYNl(obj);
                    if (!mY3jR.dUI84()) {
                        i10++;
                    } else if (i10 > 0) {
                        aAnYcst.oyaOvpOs()[i11 - i10] = aAnYcst.oyaOvpOs()[i11];
                    }
                }
                int i12 = iBsO5Vo - i10;
                ArraysKt.fill(aAnYcst.oyaOvpOs(), (Object) null, i12, iBsO5Vo);
                aAnYcst.egsKh(i12);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Void rJCQt16() {
        androidx.compose.runtime.Gyx10a.oyaOvpOs("Unexpected notification");
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void rjljd6i(Set set) {
        Object obj;
        List listPlus;
        do {
            obj = this.aXYSYCVY.get();
            if (obj == null) {
                listPlus = set;
            } else if (obj instanceof Set) {
                listPlus = CollectionsKt.listOf((Object[]) new Set[]{obj, set});
            } else {
                if (!(obj instanceof List)) {
                    rJCQt16();
                    throw new KotlinNothingValueException();
                }
                listPlus = CollectionsKt.plus((Collection) obj, (Iterable) CollectionsKt.listOf(set));
            }
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(this.aXYSYCVY, obj, listPlus));
    }

    public final void rtsRj() {
        this.dUI84 = Lx1jI.ivfTYNl.rjljd6i(this.zDWsfFRp);
    }

    public final boolean uTIfLNK0() {
        boolean z10;
        synchronized (this.osx7Pl0E) {
            z10 = this.eLbhX59K;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            Set setMTWLV = mTWLV();
            if (setMTWLV == null) {
                return z11;
            }
            synchronized (this.osx7Pl0E) {
                try {
                    androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
                    int iBsO5Vo = aAnYcst.bsO5Vo();
                    if (iBsO5Vo > 0) {
                        Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                        int i10 = 0;
                        do {
                            z11 = ((MY3jR) objArrOyaOvpOs[i10]).zPJpxWz(setMTWLV) || z11;
                            i10++;
                        } while (i10 < iBsO5Vo);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final MY3jR uYRSwDm(Function1 function1) {
        Object obj;
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo <= 0) {
            obj = null;
            break;
        }
        Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
        int i10 = 0;
        while (true) {
            obj = objArrOyaOvpOs[i10];
            if (((MY3jR) obj).osx7Pl0E() == function1) {
                break;
            }
            i10++;
            if (i10 >= iBsO5Vo) {
                obj = null;
                break;
            }
        }
        MY3jR mY3jR = (MY3jR) obj;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        MY3jR mY3jR2 = new MY3jR((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1));
        this.osx7Pl0E.eLbhX59K(mY3jR2);
        return mY3jR2;
    }

    public final void yxejkub(Object obj, Function1 function1, Function0 function0) {
        MY3jR mY3jRUYRSwDm;
        synchronized (this.osx7Pl0E) {
            mY3jRUYRSwDm = uYRSwDm(function1);
        }
        boolean z10 = this.oZ7qYn;
        MY3jR mY3jR = this.rjljd6i;
        long j10 = this.zPJpxWz;
        if (j10 != -1) {
            if (!(j10 == androidx.compose.runtime.RFQ3AA8.eszJ2B0a())) {
                CpUzy.eszJ2B0a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j10 + "), currentThread={id=" + androidx.compose.runtime.RFQ3AA8.eszJ2B0a() + ", name=" + androidx.compose.runtime.RFQ3AA8.aXYSYCVY() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.oZ7qYn = false;
            this.rjljd6i = mY3jRUYRSwDm;
            this.zPJpxWz = androidx.compose.runtime.RFQ3AA8.eszJ2B0a();
            mY3jRUYRSwDm.rjljd6i(obj, this.ivfTYNl, function0);
        } finally {
            this.rjljd6i = mY3jR;
            this.oZ7qYn = z10;
            this.zPJpxWz = j10;
        }
    }

    public final void zPJpxWz() {
        synchronized (this.osx7Pl0E) {
            try {
                androidx.compose.runtime.collection.AAnYcst aAnYcst = this.osx7Pl0E;
                int iBsO5Vo = aAnYcst.bsO5Vo();
                if (iBsO5Vo > 0) {
                    Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                    int i10 = 0;
                    do {
                        ((MY3jR) objArrOyaOvpOs[i10]).eLbhX59K();
                        i10++;
                    } while (i10 < iBsO5Vo);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
