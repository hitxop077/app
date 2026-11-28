package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements EY5bX, Wl27nX2, C7hy1o {
    public Function2 aunfN;
    public final androidx.compose.runtime.collection.XbU7b bBHqyf;
    public boolean cOkM2;
    public final pmm4c.MY3jR ca3iT;
    public final androidx.collection.UjGBKKw dNE3s;
    public final Xad7syi fdmP9GD;
    public final AtomicReference gmzPK;
    public boolean gzG2nSGx;
    public final androidx.compose.runtime.collection.XbU7b i2VlO;
    public final CoroutineContext kEFka3;
    public final PGzD6265 lw3QOa;
    public final boolean nhkrxQ;
    public final O5Z56VT6 njNibPNp;
    public final androidx.collection.UjGBKKw pz7TsV;
    public final U080F qLTwSRg;
    public JmXmcSi sRtu3PUY;
    public final XbU7b vo5p9AUA;
    public final androidx.compose.runtime.collection.XbU7b vskcqLTQ;
    public final Set xINpNt2d;
    public androidx.compose.runtime.collection.XbU7b xnFvJEz;
    public int ytgMq;
    public final Object zYD7SXW6;
    public final pmm4c.MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements MkXy0K3 {
        public final Set eszJ2B0a;
        public androidx.collection.UjGBKKw ivfTYNl;
        public final List aXYSYCVY = new ArrayList();
        public final List eLbhX59K = new ArrayList();
        public final List zDWsfFRp = new ArrayList();
        public final List osx7Pl0E = new ArrayList();
        public final androidx.collection.PGzD6265 dUI84 = new androidx.collection.PGzD6265(0, 1, null);
        public final androidx.collection.PGzD6265 oZ7qYn = new androidx.collection.PGzD6265(0, 1, null);

        public MY3jR(Set set) {
            this.eszJ2B0a = set;
        }

        @Override // androidx.compose.runtime.MkXy0K3
        public void aXYSYCVY(Bv3FS bv3FS, int i10, int i11, int i12) {
            zPJpxWz(bv3FS, i10, i11, i12);
        }

        public final void dUI84() {
            rjljd6i(Integer.MIN_VALUE);
            if (!this.eLbhX59K.isEmpty()) {
                Object objEszJ2B0a = Uax1Qkb.eszJ2B0a.eszJ2B0a("Compose:onForgotten");
                try {
                    androidx.collection.UjGBKKw ujGBKKw = this.ivfTYNl;
                    for (int size = this.eLbhX59K.size() - 1; -1 < size; size--) {
                        Object obj = this.eLbhX59K.get(size);
                        if (obj instanceof B7jyquGm) {
                            this.eszJ2B0a.remove(obj);
                            ((B7jyquGm) obj).onForgotten();
                        }
                        if (obj instanceof Bv3FS) {
                            if (ujGBKKw == null || !ujGBKKw.eszJ2B0a(obj)) {
                                ((Bv3FS) obj).ivfTYNl();
                            } else {
                                ((Bv3FS) obj).eszJ2B0a();
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
                } catch (Throwable th2) {
                    Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
                    throw th2;
                }
            }
            if (this.aXYSYCVY.isEmpty()) {
                return;
            }
            Object objEszJ2B0a2 = Uax1Qkb.eszJ2B0a.eszJ2B0a("Compose:onRemembered");
            try {
                List list = this.aXYSYCVY;
                int size2 = list.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    B7jyquGm b7jyquGm = (B7jyquGm) list.get(i10);
                    this.eszJ2B0a.remove(b7jyquGm);
                    b7jyquGm.onRemembered();
                }
                Unit unit2 = Unit.INSTANCE;
            } finally {
                Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
            }
        }

        @Override // androidx.compose.runtime.MkXy0K3
        public void eLbhX59K(B7jyquGm b7jyquGm, int i10, int i11, int i12) {
            zPJpxWz(b7jyquGm, i10, i11, i12);
        }

        @Override // androidx.compose.runtime.MkXy0K3
        public void eszJ2B0a(Function0 function0) {
            this.zDWsfFRp.add(function0);
        }

        @Override // androidx.compose.runtime.MkXy0K3
        public void ivfTYNl(B7jyquGm b7jyquGm) {
            this.aXYSYCVY.add(b7jyquGm);
        }

        public final void oZ7qYn() {
            if (this.zDWsfFRp.isEmpty()) {
                return;
            }
            Object objEszJ2B0a = Uax1Qkb.eszJ2B0a.eszJ2B0a("Compose:sideeffects");
            try {
                List list = this.zDWsfFRp;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Function0) list.get(i10)).invoke();
                }
                this.zDWsfFRp.clear();
                Unit unit = Unit.INSTANCE;
            } finally {
                Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
            }
        }

        public final void osx7Pl0E() {
            if (this.eszJ2B0a.isEmpty()) {
                return;
            }
            Object objEszJ2B0a = Uax1Qkb.eszJ2B0a.eszJ2B0a("Compose:abandons");
            try {
                Iterator it2 = this.eszJ2B0a.iterator();
                while (it2.hasNext()) {
                    B7jyquGm b7jyquGm = (B7jyquGm) it2.next();
                    it2.remove();
                    b7jyquGm.onAbandoned();
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
            }
        }

        public final void rjljd6i(int i10) {
            if (this.osx7Pl0E.isEmpty()) {
                return;
            }
            int i11 = 0;
            int i12 = 0;
            List listMutableListOf = null;
            androidx.collection.PGzD6265 pGzD6265 = null;
            androidx.collection.PGzD6265 pGzD6266 = null;
            while (i12 < this.oZ7qYn.aXYSYCVY()) {
                if (i10 <= this.oZ7qYn.eszJ2B0a(i12)) {
                    Object objRemove = this.osx7Pl0E.remove(i12);
                    int iQ1ORKN = this.oZ7qYn.q1ORKN(i12);
                    int iQ1ORKN2 = this.dUI84.q1ORKN(i12);
                    if (listMutableListOf == null) {
                        listMutableListOf = CollectionsKt.mutableListOf(objRemove);
                        pGzD6266 = new androidx.collection.PGzD6265(0, 1, null);
                        pGzD6266.oZ7qYn(iQ1ORKN);
                        pGzD6265 = new androidx.collection.PGzD6265(0, 1, null);
                        pGzD6265.oZ7qYn(iQ1ORKN2);
                    } else {
                        Intrinsics.checkNotNull(pGzD6265, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        Intrinsics.checkNotNull(pGzD6266, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        listMutableListOf.add(objRemove);
                        pGzD6266.oZ7qYn(iQ1ORKN);
                        pGzD6265.oZ7qYn(iQ1ORKN2);
                    }
                } else {
                    i12++;
                }
            }
            if (listMutableListOf != null) {
                Intrinsics.checkNotNull(pGzD6265, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                Intrinsics.checkNotNull(pGzD6266, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = listMutableListOf.size() - 1;
                while (i11 < size) {
                    int i13 = i11 + 1;
                    int size2 = listMutableListOf.size();
                    for (int i14 = i13; i14 < size2; i14++) {
                        int iEszJ2B0a = pGzD6266.eszJ2B0a(i11);
                        int iEszJ2B0a2 = pGzD6266.eszJ2B0a(i14);
                        if (iEszJ2B0a < iEszJ2B0a2 || (iEszJ2B0a2 == iEszJ2B0a && pGzD6265.eszJ2B0a(i11) < pGzD6265.eszJ2B0a(i14))) {
                            Jg4Z0Io9.dUI84(listMutableListOf, i11, i14);
                            Jg4Z0Io9.osx7Pl0E(pGzD6265, i11, i14);
                            Jg4Z0Io9.osx7Pl0E(pGzD6266, i11, i14);
                        }
                    }
                    i11 = i13;
                }
                this.eLbhX59K.addAll(listMutableListOf);
            }
        }

        @Override // androidx.compose.runtime.MkXy0K3
        public void zDWsfFRp(Bv3FS bv3FS, int i10, int i11, int i12) {
            androidx.collection.UjGBKKw ujGBKKwEszJ2B0a = this.ivfTYNl;
            if (ujGBKKwEszJ2B0a == null) {
                ujGBKKwEszJ2B0a = androidx.collection.ZTkvew3.eszJ2B0a();
                this.ivfTYNl = ujGBKKwEszJ2B0a;
            }
            ujGBKKwEszJ2B0a.sMxPLer(bv3FS);
            zPJpxWz(bv3FS, i10, i11, i12);
        }

        public final void zPJpxWz(Object obj, int i10, int i11, int i12) {
            rjljd6i(i10);
            if (i12 < 0 || i12 >= i10) {
                this.eLbhX59K.add(obj);
                return;
            }
            this.osx7Pl0E.add(obj);
            this.dUI84.oZ7qYn(i11);
            this.oZ7qYn.oZ7qYn(i12);
        }
    }

    public JmXmcSi(O5Z56VT6 o5z56vt6, XbU7b xbU7b, CoroutineContext coroutineContext) {
        this.njNibPNp = o5z56vt6;
        this.vo5p9AUA = xbU7b;
        this.gmzPK = new AtomicReference(null);
        this.zYD7SXW6 = new Object();
        Set setQ1ORKN = new androidx.collection.UjGBKKw(0, 1, null).q1ORKN();
        this.xINpNt2d = setQ1ORKN;
        Xad7syi xad7syi = new Xad7syi();
        if (o5z56vt6.eLbhX59K()) {
            xad7syi.sMxPLer();
        }
        if (o5z56vt6.ivfTYNl()) {
            xad7syi.c1pvtY();
        }
        this.fdmP9GD = xad7syi;
        this.vskcqLTQ = new androidx.compose.runtime.collection.XbU7b();
        this.pz7TsV = new androidx.collection.UjGBKKw(0, 1, null);
        this.dNE3s = new androidx.collection.UjGBKKw(0, 1, null);
        this.i2VlO = new androidx.compose.runtime.collection.XbU7b();
        pmm4c.MY3jR mY3jR = new pmm4c.MY3jR();
        this.zigsCJW = mY3jR;
        pmm4c.MY3jR mY3jR2 = new pmm4c.MY3jR();
        this.ca3iT = mY3jR2;
        this.bBHqyf = new androidx.compose.runtime.collection.XbU7b();
        this.xnFvJEz = new androidx.compose.runtime.collection.XbU7b();
        this.lw3QOa = new PGzD6265(null, false, 3, null);
        U080F u080f = new U080F(xbU7b, o5z56vt6, xad7syi, setQ1ORKN, mY3jR, mY3jR2, this);
        o5z56vt6.uYRSwDm(u080f);
        this.qLTwSRg = u080f;
        this.kEFka3 = coroutineContext;
        this.nhkrxQ = o5z56vt6 instanceof MNBnd;
        this.aunfN = JQAVH.eszJ2B0a.eszJ2B0a();
    }

    @Override // androidx.compose.runtime.NUIvmoc
    public void aXYSYCVY(Function2 function2) {
        eTQUrp(function2);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0240 A[LOOP:6: B:91:0x01ec->B:108:0x0240, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x0353 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0355 A[LOOP:10: B:150:0x0308->B:168:0x0355, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x00c7 A[EDGE_INSN: B:191:0x00c7->B:37:0x00c7 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00b7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x024d A[EDGE_INSN: B:199:0x024d->B:110:0x024d BREAK  A[LOOP:6: B:91:0x01ec->B:108:0x0240], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x035c A[EDGE_INSN: B:205:0x035c->B:170:0x035c BREAK  A[LOOP:10: B:150:0x0308->B:168:0x0355], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0117 A[EDGE_INSN: B:219:0x0117->B:214:0x0117 BREAK  A[LOOP:13: B:60:0x014c->B:71:0x0180], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[LOOP:2: B:24:0x007b->B:35:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0180 A[LOOP:13: B:60:0x014c->B:71:0x0180, LOOP_END] */
    public final void c1pvtY(Set set, boolean z10) {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        String str;
        long j13;
        boolean zEszJ2B0a;
        long j14;
        long[] jArr2;
        int i10;
        long[] jArr3;
        int i11;
        int i12;
        long j15;
        boolean zZDWsfFRp;
        int i13;
        long j16;
        long j17;
        char c11;
        long j18;
        int i14;
        int i15;
        Object obj = null;
        char c12 = 7;
        long j19 = -9187201950435737472L;
        int i16 = 8;
        if (set instanceof androidx.compose.runtime.collection.LNd998w) {
            androidx.collection.ECK8f eCK8fELbhX59K = ((androidx.compose.runtime.collection.LNd998w) set).eLbhX59K();
            Object[] objArr = eCK8fELbhX59K.aXYSYCVY;
            long[] jArr4 = eCK8fELbhX59K.eszJ2B0a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i17 = 0;
                j11 = 128;
                while (true) {
                    long j20 = jArr4[i17];
                    j12 = 255;
                    if ((((~j20) << c12) & j20 & j19) != j19) {
                        int i18 = 8 - ((~(i17 - length)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j20 & 255) < 128) {
                                c11 = c12;
                                Object obj2 = objArr[(i17 << 3) + i19];
                                j18 = j19;
                                if (obj2 instanceof EfnyevO) {
                                    ((EfnyevO) obj2).rtsRj(obj);
                                } else {
                                    sMxPLer(obj2, z10);
                                    Object objELbhX59K = this.i2VlO.zDWsfFRp().eLbhX59K(obj2);
                                    if (objELbhX59K != null) {
                                        if (objELbhX59K instanceof androidx.collection.UjGBKKw) {
                                            androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) objELbhX59K;
                                            Object[] objArr2 = ujGBKKw.aXYSYCVY;
                                            long[] jArr5 = ujGBKKw.eszJ2B0a;
                                            int length2 = jArr5.length - 2;
                                            if (length2 >= 0) {
                                                j17 = j20;
                                                int i20 = 0;
                                                while (true) {
                                                    long j21 = jArr5[i20];
                                                    int i21 = i16;
                                                    i14 = length;
                                                    if ((((~j21) << c11) & j21 & j18) != j18) {
                                                        int i22 = 8 - ((~(i20 - length2)) >>> 31);
                                                        int i23 = 0;
                                                        while (i23 < i22) {
                                                            if ((j21 & 255) < 128) {
                                                                sMxPLer((I1KGSb0S) objArr2[(i20 << 3) + i23], z10);
                                                            }
                                                            j21 >>= i21;
                                                            i23++;
                                                            i21 = i21;
                                                        }
                                                        if (i22 != i21) {
                                                            break;
                                                        }
                                                        if (i20 != length2) {
                                                            break;
                                                        }
                                                        i20++;
                                                        length = i14;
                                                        i16 = 8;
                                                    } else if (i20 != length2) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i20++;
                                                        length = i14;
                                                        i16 = 8;
                                                    }
                                                }
                                            }
                                        } else {
                                            j17 = j20;
                                            i14 = length;
                                            sMxPLer((I1KGSb0S) objELbhX59K, z10);
                                        }
                                    }
                                    i15 = 8;
                                }
                                j17 = j20;
                                i14 = length;
                                i15 = 8;
                            } else {
                                j17 = j20;
                                c11 = c12;
                                j18 = j19;
                                i14 = length;
                                i15 = i16;
                            }
                            i19++;
                            length = i14;
                            i16 = i15;
                            c12 = c11;
                            j19 = j18;
                            j20 = j17 >> i15;
                            obj = null;
                        }
                        c10 = c12;
                        j10 = j19;
                        int i24 = length;
                        if (i18 != i16) {
                            break;
                        } else {
                            length = i24;
                        }
                    } else {
                        c10 = c12;
                        j10 = j19;
                    }
                    if (i17 == length) {
                        break;
                    }
                    i17++;
                    c12 = c10;
                    j19 = j10;
                    obj = null;
                    i16 = 8;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            for (Object obj3 : set) {
                if (obj3 instanceof EfnyevO) {
                    ((EfnyevO) obj3).rtsRj(null);
                } else {
                    sMxPLer(obj3, z10);
                    Object objELbhX59K2 = this.i2VlO.zDWsfFRp().eLbhX59K(obj3);
                    if (objELbhX59K2 != null) {
                        if (objELbhX59K2 instanceof androidx.collection.UjGBKKw) {
                            androidx.collection.UjGBKKw ujGBKKw2 = (androidx.collection.UjGBKKw) objELbhX59K2;
                            Object[] objArr3 = ujGBKKw2.aXYSYCVY;
                            long[] jArr6 = ujGBKKw2.eszJ2B0a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j22 = jArr6[i25];
                                    if ((((~j22) << 7) & j22 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i25 != length3) {
                                            break;
                                            break;
                                        }
                                        i25++;
                                    } else {
                                        int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                        for (int i27 = 0; i27 < i26; i27++) {
                                            if ((j22 & 255) < 128) {
                                                sMxPLer((I1KGSb0S) objArr3[(i25 << 3) + i27], z10);
                                            }
                                            j22 >>= 8;
                                        }
                                        if (i26 != 8) {
                                            break;
                                        } else if (i25 != length3) {
                                            break;
                                        } else {
                                            i25++;
                                        }
                                    }
                                }
                            }
                        } else {
                            sMxPLer((I1KGSb0S) objELbhX59K2, z10);
                        }
                    }
                }
            }
        }
        androidx.collection.UjGBKKw ujGBKKw3 = this.dNE3s;
        androidx.collection.UjGBKKw ujGBKKw4 = this.pz7TsV;
        String str2 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (!z10 || !ujGBKKw3.ivfTYNl()) {
            if (ujGBKKw4.ivfTYNl()) {
                androidx.collection.I1KGSb0S i1KGSb0SZDWsfFRp = this.vskcqLTQ.zDWsfFRp();
                long[] jArr7 = i1KGSb0SZDWsfFRp.eszJ2B0a;
                int length4 = jArr7.length - 2;
                if (length4 >= 0) {
                    int i28 = 0;
                    while (true) {
                        long j23 = jArr7[i28];
                        if ((((~j23) << c10) & j23 & j10) != j10) {
                            int i29 = 8 - ((~(i28 - length4)) >>> 31);
                            int i30 = 0;
                            while (i30 < i29) {
                                if ((j23 & j12) < j11) {
                                    int i31 = (i28 << 3) + i30;
                                    Object obj4 = i1KGSb0SZDWsfFRp.aXYSYCVY[i31];
                                    Object obj5 = i1KGSb0SZDWsfFRp.eLbhX59K[i31];
                                    if (obj5 instanceof androidx.collection.UjGBKKw) {
                                        Intrinsics.checkNotNull(obj5, str2);
                                        androidx.collection.UjGBKKw ujGBKKw5 = (androidx.collection.UjGBKKw) obj5;
                                        Object[] objArr4 = ujGBKKw5.aXYSYCVY;
                                        long[] jArr8 = ujGBKKw5.eszJ2B0a;
                                        int length5 = jArr8.length - 2;
                                        if (length5 >= 0) {
                                            int i32 = 0;
                                            while (true) {
                                                long j24 = jArr8[i32];
                                                j13 = j23;
                                                if ((((~j24) << c10) & j24 & j10) != j10) {
                                                    int i33 = 8 - ((~(i32 - length5)) >>> 31);
                                                    int i34 = 0;
                                                    while (i34 < i33) {
                                                        if ((j24 & j12) < j11) {
                                                            j14 = j24;
                                                            int i35 = (i32 << 3) + i34;
                                                            if (ujGBKKw4.eszJ2B0a((EfnyevO) objArr4[i35])) {
                                                                ujGBKKw5.eImdmIyv(i35);
                                                            }
                                                        } else {
                                                            j14 = j24;
                                                        }
                                                        i34++;
                                                        j24 = j14 >> 8;
                                                    }
                                                    if (i33 != 8) {
                                                        break;
                                                    }
                                                    if (i32 != length5) {
                                                        break;
                                                    }
                                                    i32++;
                                                    j23 = j13;
                                                } else if (i32 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i32++;
                                                    j23 = j13;
                                                }
                                            }
                                        } else {
                                            j13 = j23;
                                        }
                                        zEszJ2B0a = ujGBKKw5.zDWsfFRp();
                                    } else {
                                        j13 = j23;
                                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        zEszJ2B0a = ujGBKKw4.eszJ2B0a((EfnyevO) obj5);
                                    }
                                    if (zEszJ2B0a) {
                                        i1KGSb0SZDWsfFRp.rJCQt16(i31);
                                    }
                                } else {
                                    jArr7 = jArr7;
                                    str2 = str2;
                                    j13 = j23;
                                }
                                j23 = j13 >> 8;
                                i30++;
                                jArr7 = jArr7;
                                str2 = str2;
                            }
                            jArr = jArr7;
                            str = str2;
                            if (i29 != 8) {
                                break;
                            }
                        } else {
                            jArr = jArr7;
                            str = str2;
                        }
                        if (i28 == length4) {
                            break;
                        }
                        i28++;
                        jArr7 = jArr;
                        str2 = str;
                    }
                }
                mK94T();
                ujGBKKw4.uTIfLNK0();
                return;
            }
            return;
        }
        androidx.collection.I1KGSb0S i1KGSb0SZDWsfFRp2 = this.vskcqLTQ.zDWsfFRp();
        long[] jArr9 = i1KGSb0SZDWsfFRp2.eszJ2B0a;
        int length6 = jArr9.length - 2;
        if (length6 >= 0) {
            int i36 = 0;
            while (true) {
                long j25 = jArr9[i36];
                if ((((~j25) << c10) & j25 & j10) != j10) {
                    int i37 = 8 - ((~(i36 - length6)) >>> 31);
                    int i38 = 0;
                    while (i38 < i37) {
                        if ((j25 & j12) < j11) {
                            int i39 = (i36 << 3) + i38;
                            Object obj6 = i1KGSb0SZDWsfFRp2.aXYSYCVY[i39];
                            Object obj7 = i1KGSb0SZDWsfFRp2.eLbhX59K[i39];
                            if (obj7 instanceof androidx.collection.UjGBKKw) {
                                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                androidx.collection.UjGBKKw ujGBKKw6 = (androidx.collection.UjGBKKw) obj7;
                                Object[] objArr5 = ujGBKKw6.aXYSYCVY;
                                long[] jArr10 = ujGBKKw6.eszJ2B0a;
                                jArr3 = jArr9;
                                int length7 = jArr10.length - 2;
                                if (length7 >= 0) {
                                    j15 = j25;
                                    int i40 = 0;
                                    while (true) {
                                        long j26 = jArr10[i40];
                                        i11 = length6;
                                        i12 = i36;
                                        if ((((~j26) << c10) & j26 & j10) != j10) {
                                            int i41 = 8 - ((~(i40 - length7)) >>> 31);
                                            for (int i42 = 0; i42 < i41; i42 = i13 + 1) {
                                                if ((j26 & j12) < j11) {
                                                    i13 = i42;
                                                    int i43 = (i40 << 3) + i13;
                                                    j16 = j26;
                                                    EfnyevO efnyevO = (EfnyevO) objArr5[i43];
                                                    if (ujGBKKw3.eszJ2B0a(efnyevO) || ujGBKKw4.eszJ2B0a(efnyevO)) {
                                                        ujGBKKw6.eImdmIyv(i43);
                                                    }
                                                } else {
                                                    i13 = i42;
                                                    j16 = j26;
                                                }
                                                j26 = j16 >> 8;
                                            }
                                            if (i41 != 8) {
                                                break;
                                            }
                                            if (i40 != length7) {
                                                break;
                                            }
                                            i40++;
                                            length6 = i11;
                                            i36 = i12;
                                        } else if (i40 != length7) {
                                            break;
                                            break;
                                        } else {
                                            i40++;
                                            length6 = i11;
                                            i36 = i12;
                                        }
                                    }
                                } else {
                                    i11 = length6;
                                    i12 = i36;
                                    j15 = j25;
                                }
                                zZDWsfFRp = ujGBKKw6.zDWsfFRp();
                            } else {
                                jArr3 = jArr9;
                                i11 = length6;
                                i12 = i36;
                                j15 = j25;
                                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                EfnyevO efnyevO2 = (EfnyevO) obj7;
                                zZDWsfFRp = ujGBKKw3.eszJ2B0a(efnyevO2) || ujGBKKw4.eszJ2B0a(efnyevO2);
                            }
                            if (zZDWsfFRp) {
                                i1KGSb0SZDWsfFRp2.rJCQt16(i39);
                            }
                        } else {
                            jArr3 = jArr9;
                            i11 = length6;
                            i12 = i36;
                            j15 = j25;
                        }
                        j25 = j15 >> 8;
                        i38++;
                        length6 = i11;
                        jArr9 = jArr3;
                        i36 = i12;
                    }
                    jArr2 = jArr9;
                    int i44 = length6;
                    int i45 = i36;
                    if (i37 != 8) {
                        break;
                    }
                    length6 = i44;
                    i10 = i45;
                } else {
                    jArr2 = jArr9;
                    i10 = i36;
                }
                if (i10 == length6) {
                    break;
                }
                i36 = i10 + 1;
                jArr9 = jArr2;
            }
        }
        ujGBKKw3.uTIfLNK0();
        mK94T();
    }

    public final void ceTXybVl(I1KGSb0S i1KGSb0S) {
        if (this.vskcqLTQ.eLbhX59K(i1KGSb0S)) {
            return;
        }
        this.i2VlO.dUI84(i1KGSb0S);
    }

    public final void d3penA(Object obj, EfnyevO efnyevO) {
        this.vskcqLTQ.osx7Pl0E(obj, efnyevO);
    }

    @Override // androidx.compose.runtime.Wl27nX2
    public void dUI84(Function2 function2) {
        this.qLTwSRg.tF6en9aP();
        eTQUrp(function2);
        this.qLTwSRg.cNOKsX();
    }

    @Override // androidx.compose.runtime.Wl27nX2
    public void deactivate() {
        synchronized (this.zYD7SXW6) {
            try {
                boolean z10 = this.fdmP9GD.ceTXybVl() > 0;
                if (z10 || !this.xINpNt2d.isEmpty()) {
                    Uax1Qkb uax1Qkb = Uax1Qkb.eszJ2B0a;
                    Object objEszJ2B0a = uax1Qkb.eszJ2B0a("Compose:deactivate");
                    try {
                        MY3jR mY3jR = new MY3jR(this.xINpNt2d);
                        if (z10) {
                            this.vo5p9AUA.zDWsfFRp();
                            ArqY6z arqY6zHOK23P5 = this.fdmP9GD.hOK23P5();
                            try {
                                Gyx10a.n84TFkA9(arqY6zHOK23P5, mY3jR);
                                Unit unit = Unit.INSTANCE;
                                arqY6zHOK23P5.myMyVU(true);
                                this.vo5p9AUA.eLbhX59K();
                                mY3jR.dUI84();
                            } catch (Throwable th2) {
                                arqY6zHOK23P5.myMyVU(false);
                                throw th2;
                            }
                        }
                        mY3jR.osx7Pl0E();
                        Unit unit2 = Unit.INSTANCE;
                        uax1Qkb.aXYSYCVY(objEszJ2B0a);
                    } catch (Throwable th3) {
                        Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
                        throw th3;
                    }
                }
                this.vskcqLTQ.aXYSYCVY();
                this.i2VlO.aXYSYCVY();
                this.xnFvJEz.aXYSYCVY();
                this.zigsCJW.eszJ2B0a();
                this.ca3iT.eszJ2B0a();
                this.qLTwSRg.pGHyP();
                Unit unit3 = Unit.INSTANCE;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // androidx.compose.runtime.NUIvmoc
    public void dispose() {
        synchronized (this.zYD7SXW6) {
            try {
                if (this.qLTwSRg.h50zL1N()) {
                    CpUzy.aXYSYCVY("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.gzG2nSGx) {
                    this.gzG2nSGx = true;
                    this.aunfN = JQAVH.eszJ2B0a.aXYSYCVY();
                    pmm4c.MY3jR mY3jRR5PETn = this.qLTwSRg.r5PETn();
                    if (mY3jRR5PETn != null) {
                        eImdmIyv(mY3jRR5PETn);
                    }
                    boolean z10 = this.fdmP9GD.ceTXybVl() > 0;
                    if (z10 || !this.xINpNt2d.isEmpty()) {
                        MY3jR mY3jR = new MY3jR(this.xINpNt2d);
                        if (z10) {
                            this.vo5p9AUA.zDWsfFRp();
                            ArqY6z arqY6zHOK23P5 = this.fdmP9GD.hOK23P5();
                            try {
                                Gyx10a.sgXstV(arqY6zHOK23P5, mY3jR);
                                Unit unit = Unit.INSTANCE;
                                arqY6zHOK23P5.myMyVU(true);
                                this.vo5p9AUA.clear();
                                this.vo5p9AUA.eLbhX59K();
                                mY3jR.dUI84();
                            } catch (Throwable th2) {
                                arqY6zHOK23P5.myMyVU(false);
                                throw th2;
                            }
                        }
                        mY3jR.osx7Pl0E();
                    }
                    this.qLTwSRg.zgyCN88q();
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.njNibPNp.jAM6dcNA(this);
    }

    public final void eImdmIyv(pmm4c.MY3jR mY3jR) throws Throwable {
        MY3jR mY3jR2;
        boolean z10;
        long[] jArr;
        int i10;
        MY3jR mY3jR3;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i11;
        boolean zZDWsfFRp;
        MY3jR mY3jR4;
        boolean z11 = true;
        MY3jR mY3jR5 = new MY3jR(this.xINpNt2d);
        try {
            if (mY3jR.eLbhX59K()) {
                if (this.ca3iT.eLbhX59K()) {
                    mY3jR5.osx7Pl0E();
                    return;
                }
                return;
            }
            try {
                Uax1Qkb uax1Qkb = Uax1Qkb.eszJ2B0a;
                Object objEszJ2B0a = uax1Qkb.eszJ2B0a("Compose:applyChanges");
                try {
                    this.vo5p9AUA.zDWsfFRp();
                    ArqY6z arqY6zHOK23P5 = this.fdmP9GD.hOK23P5();
                    int i12 = 0;
                    try {
                        mY3jR.aXYSYCVY(this.vo5p9AUA, arqY6zHOK23P5, mY3jR5);
                        Unit unit = Unit.INSTANCE;
                        arqY6zHOK23P5.myMyVU(true);
                        this.vo5p9AUA.eLbhX59K();
                        uax1Qkb.aXYSYCVY(objEszJ2B0a);
                        mY3jR5.dUI84();
                        mY3jR5.oZ7qYn();
                        if (this.cOkM2) {
                            Object objEszJ2B0a2 = uax1Qkb.eszJ2B0a("Compose:unobserve");
                            try {
                                this.cOkM2 = false;
                                androidx.collection.I1KGSb0S i1KGSb0SZDWsfFRp = this.vskcqLTQ.zDWsfFRp();
                                long[] jArr3 = i1KGSb0SZDWsfFRp.eszJ2B0a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i13 = 0;
                                    while (true) {
                                        long j12 = jArr3[i13];
                                        char c11 = 7;
                                        long j13 = -9187201950435737472L;
                                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8;
                                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                                            z10 = z11;
                                            int i16 = i12;
                                            while (i16 < i15) {
                                                if ((j12 & 255) < 128) {
                                                    c10 = c11;
                                                    int i17 = (i13 << 3) + i16;
                                                    j11 = j13;
                                                    Object obj = i1KGSb0SZDWsfFRp.aXYSYCVY[i17];
                                                    Object obj2 = i1KGSb0SZDWsfFRp.eLbhX59K[i17];
                                                    if (obj2 instanceof androidx.collection.UjGBKKw) {
                                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) obj2;
                                                        Object[] objArr = ujGBKKw.aXYSYCVY;
                                                        long[] jArr4 = ujGBKKw.eszJ2B0a;
                                                        int i18 = i14;
                                                        int length2 = jArr4.length - 2;
                                                        i10 = i16;
                                                        if (length2 >= 0) {
                                                            jArr2 = jArr3;
                                                            int i19 = 0;
                                                            while (true) {
                                                                long j14 = jArr4[i19];
                                                                j10 = j12;
                                                                if ((((~j14) << c10) & j14 & j11) != j11) {
                                                                    int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                                    int i21 = 0;
                                                                    while (i21 < i20) {
                                                                        if ((j14 & 255) < 128) {
                                                                            mY3jR4 = mY3jR5;
                                                                            int i22 = (i19 << 3) + i21;
                                                                            try {
                                                                                if (!((EfnyevO) objArr[i22]).jAM6dcNA()) {
                                                                                    ujGBKKw.eImdmIyv(i22);
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            mY3jR4 = mY3jR5;
                                                                        }
                                                                        j14 >>= i18;
                                                                        i21++;
                                                                        mY3jR5 = mY3jR4;
                                                                    }
                                                                    mY3jR3 = mY3jR5;
                                                                    if (i20 != i18) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    mY3jR3 = mY3jR5;
                                                                }
                                                                if (i19 == length2) {
                                                                    break;
                                                                }
                                                                i19++;
                                                                j12 = j10;
                                                                mY3jR5 = mY3jR3;
                                                                i18 = 8;
                                                            }
                                                        } else {
                                                            mY3jR3 = mY3jR5;
                                                            jArr2 = jArr3;
                                                            j10 = j12;
                                                        }
                                                        zZDWsfFRp = ujGBKKw.zDWsfFRp();
                                                    } else {
                                                        i10 = i16;
                                                        mY3jR3 = mY3jR5;
                                                        jArr2 = jArr3;
                                                        j10 = j12;
                                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zZDWsfFRp = !((EfnyevO) obj2).jAM6dcNA() ? z10 : false;
                                                    }
                                                    if (zZDWsfFRp) {
                                                        i1KGSb0SZDWsfFRp.rJCQt16(i17);
                                                    }
                                                    i11 = 8;
                                                } else {
                                                    i10 = i16;
                                                    mY3jR3 = mY3jR5;
                                                    jArr2 = jArr3;
                                                    j10 = j12;
                                                    c10 = c11;
                                                    j11 = j13;
                                                    i11 = i14;
                                                }
                                                j12 = j10 >> i11;
                                                i16 = i10 + 1;
                                                c11 = c10;
                                                i14 = i11;
                                                j13 = j11;
                                                jArr3 = jArr2;
                                                mY3jR5 = mY3jR3;
                                            }
                                            mY3jR2 = mY3jR5;
                                            jArr = jArr3;
                                            if (i15 != i14) {
                                                break;
                                            }
                                        } else {
                                            z10 = z11;
                                            mY3jR2 = mY3jR5;
                                            jArr = jArr3;
                                        }
                                        if (i13 == length) {
                                            break;
                                        }
                                        i13++;
                                        z11 = z10;
                                        jArr3 = jArr;
                                        mY3jR5 = mY3jR2;
                                        i12 = 0;
                                    }
                                } else {
                                    mY3jR2 = mY3jR5;
                                }
                                mK94T();
                                Unit unit2 = Unit.INSTANCE;
                                Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a2);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            mY3jR2 = mY3jR5;
                        }
                        if (this.ca3iT.eLbhX59K()) {
                            mY3jR2.osx7Pl0E();
                            return;
                        }
                        return;
                    } catch (Throwable th4) {
                        try {
                            arqY6zHOK23P5.myMyVU(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
        }
        if (this.ca3iT.eLbhX59K()) {
            mY3jR5.osx7Pl0E();
        }
        throw th;
    }

    @Override // androidx.compose.runtime.EY5bX
    public void eLbhX59K(VaiTyLF vaiTyLF) {
        MY3jR mY3jR = new MY3jR(this.xINpNt2d);
        ArqY6z arqY6zHOK23P5 = vaiTyLF.eszJ2B0a().hOK23P5();
        try {
            Gyx10a.sgXstV(arqY6zHOK23P5, mY3jR);
            Unit unit = Unit.INSTANCE;
            arqY6zHOK23P5.myMyVU(true);
            mY3jR.dUI84();
        } catch (Throwable th2) {
            arqY6zHOK23P5.myMyVU(false);
            throw th2;
        }
    }

    public final void eTQUrp(Function2 function2) {
        if (this.gzG2nSGx) {
            CpUzy.aXYSYCVY("The composition is disposed");
        }
        this.aunfN = function2;
        this.njNibPNp.eszJ2B0a(this, function2);
    }

    public final ejcerpj.RFQ3AA8 egsKh() {
        PGzD6265 pGzD6265 = this.lw3QOa;
        if (pGzD6265.aXYSYCVY()) {
            pGzD6265.eszJ2B0a();
            return null;
        }
        PGzD6265 pGzD6265Rjljd6i = this.njNibPNp.rjljd6i();
        if (pGzD6265Rjljd6i != null) {
            pGzD6265Rjljd6i.eszJ2B0a();
        }
        pGzD6265.eszJ2B0a();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            pGzD6265.eLbhX59K(null);
        }
        return null;
    }

    @Override // androidx.compose.runtime.EY5bX, androidx.compose.runtime.C7hy1o
    public void eszJ2B0a(Object obj) {
        EfnyevO efnyevOJwHWK;
        int i10;
        int i11;
        if (jdF33N() || (efnyevOJwHWK = this.qLTwSRg.jwHWK()) == null) {
            return;
        }
        int i12 = 1;
        efnyevOJwHWK.egsKh(true);
        if (efnyevOJwHWK.sMxPLer(obj)) {
            return;
        }
        if (obj instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) {
            ((androidx.compose.runtime.snapshots.Qq2TyU2J) obj).gA0EO(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(1));
        }
        this.vskcqLTQ.eszJ2B0a(obj, efnyevOJwHWK);
        if (obj instanceof I1KGSb0S) {
            I1KGSb0S i1KGSb0S = (I1KGSb0S) obj;
            I1KGSb0S.MY3jR mY3jRWtGiK9b = i1KGSb0S.wtGiK9b();
            this.i2VlO.dUI84(obj);
            androidx.collection.UvR31Td uvR31TdAXYSYCVY = mY3jRWtGiK9b.aXYSYCVY();
            Object[] objArr = uvR31TdAXYSYCVY.aXYSYCVY;
            long[] jArr = uvR31TdAXYSYCVY.eszJ2B0a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j10 = jArr[i13];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8;
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j10 & 255) < 128) {
                                i11 = i12;
                                androidx.compose.runtime.snapshots.EY5bX eY5bX = (androidx.compose.runtime.snapshots.EY5bX) objArr[(i13 << 3) + i16];
                                if (eY5bX instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) {
                                    ((androidx.compose.runtime.snapshots.Qq2TyU2J) eY5bX).gA0EO(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(i11));
                                }
                                this.i2VlO.eszJ2B0a(eY5bX, obj);
                            } else {
                                i11 = i12;
                                i14 = i14;
                            }
                            j10 >>= i14;
                            i16++;
                            i12 = i11;
                            i14 = i14;
                        }
                        i10 = i12;
                        if (i15 != i14) {
                            break;
                        }
                    } else {
                        i10 = i12;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    i12 = i10;
                }
            }
            efnyevOJwHWK.bsO5Vo(i1KGSb0S, mY3jRWtGiK9b.eszJ2B0a());
        }
    }

    public final androidx.compose.runtime.collection.XbU7b f4bPf() {
        androidx.compose.runtime.collection.XbU7b xbU7b = this.xnFvJEz;
        this.xnFvJEz = new androidx.compose.runtime.collection.XbU7b();
        return xbU7b;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[Catch: all -> 0x001e, LOOP:0: B:32:0x0064->B:46:0x00a5, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0032, B:22:0x003b, B:24:0x003f, B:25:0x0048, B:27:0x0054, B:29:0x0058, B:32:0x0064, B:34:0x0074, B:36:0x0080, B:38:0x008a, B:42:0x0099, B:46:0x00a5, B:47:0x00a8, B:50:0x00ad), top: B:63:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad A[Catch: all -> 0x001e, EDGE_INSN: B:50:0x00ad->B:51:0x00b2 BREAK  A[LOOP:0: B:32:0x0064->B:46:0x00a5], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0032, B:22:0x003b, B:24:0x003f, B:25:0x0048, B:27:0x0054, B:29:0x0058, B:32:0x0064, B:34:0x0074, B:36:0x0080, B:38:0x008a, B:42:0x0099, B:46:0x00a5, B:47:0x00a8, B:50:0x00ad), top: B:63:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad A[SYNTHETIC] */
    public final ZnYtB8l fk0tr(EfnyevO efnyevO, LNd998w lNd998w, Object obj) {
        synchronized (this.zYD7SXW6) {
            try {
                JmXmcSi jmXmcSi = this.sRtu3PUY;
                JmXmcSi jmXmcSi2 = null;
                if (jmXmcSi != null) {
                    if (!this.fdmP9GD.fIz14cTt(this.ytgMq, lNd998w)) {
                        jmXmcSi = null;
                    }
                    jmXmcSi2 = jmXmcSi;
                }
                if (jmXmcSi2 == null) {
                    if (myMyVU(efnyevO, obj)) {
                        return ZnYtB8l.IMMINENT;
                    }
                    egsKh();
                    if (obj != null && (obj instanceof I1KGSb0S)) {
                        Object objELbhX59K = this.xnFvJEz.zDWsfFRp().eLbhX59K(efnyevO);
                        if (objELbhX59K != null) {
                            if (!(objELbhX59K instanceof androidx.collection.UjGBKKw)) {
                                if (objELbhX59K != UhFXwfhx.eszJ2B0a) {
                                    this.xnFvJEz.eszJ2B0a(efnyevO, obj);
                                    break;
                                }
                            } else {
                                androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) objELbhX59K;
                                Object[] objArr = ujGBKKw.aXYSYCVY;
                                long[] jArr = ujGBKKw.eszJ2B0a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    this.xnFvJEz.eszJ2B0a(efnyevO, obj);
                                    break;
                                }
                                int i10 = 0;
                                loop0: while (true) {
                                    long j10 = jArr[i10];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i10 == length) {
                                            this.xnFvJEz.eszJ2B0a(efnyevO, obj);
                                            break;
                                        }
                                        i10++;
                                    } else {
                                        int i11 = 8;
                                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j10 & 255) < 128 && objArr[(i10 << 3) + i13] == UhFXwfhx.eszJ2B0a) {
                                                break loop0;
                                            }
                                            j10 >>= i11;
                                            i13++;
                                            i11 = i11;
                                        }
                                        if (i12 == i11) {
                                            if (i10 == length) {
                                                i10++;
                                            }
                                        }
                                        this.xnFvJEz.eszJ2B0a(efnyevO, obj);
                                        break;
                                    }
                                }
                            }
                        } else {
                            this.xnFvJEz.eszJ2B0a(efnyevO, obj);
                            break;
                        }
                    } else {
                        this.xnFvJEz.oZ7qYn(efnyevO, UhFXwfhx.eszJ2B0a);
                    }
                }
                if (jmXmcSi2 != null) {
                    return jmXmcSi2.fk0tr(efnyevO, lNd998w, obj);
                }
                this.njNibPNp.qLLw0g(this);
                return rJCQt16() ? ZnYtB8l.DEFERRED : ZnYtB8l.SCHEDULED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final PGzD6265 gA0EO() {
        return this.lw3QOa;
    }

    @Override // androidx.compose.runtime.NUIvmoc
    public boolean isDisposed() {
        return this.gzG2nSGx;
    }

    @Override // androidx.compose.runtime.C7hy1o
    public ZnYtB8l ivfTYNl(EfnyevO efnyevO, Object obj) {
        JmXmcSi jmXmcSi;
        if (efnyevO.qLLw0g()) {
            efnyevO.wtGiK9b(true);
        }
        LNd998w lNd998wRjljd6i = efnyevO.rjljd6i();
        if (lNd998wRjljd6i == null || !lNd998wRjljd6i.aXYSYCVY()) {
            return ZnYtB8l.IGNORED;
        }
        if (this.fdmP9GD.yiLiUsMh(lNd998wRjljd6i)) {
            return !efnyevO.zPJpxWz() ? ZnYtB8l.IGNORED : fk0tr(efnyevO, lNd998wRjljd6i, obj);
        }
        synchronized (this.zYD7SXW6) {
            jmXmcSi = this.sRtu3PUY;
        }
        return (jmXmcSi == null || !jmXmcSi.myMyVU(efnyevO, obj)) ? ZnYtB8l.IGNORED : ZnYtB8l.IMMINENT;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060, B:25:0x0065), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065 A[EDGE_INSN: B:33:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    @Override // androidx.compose.runtime.EY5bX
    public void jAM6dcNA(Object obj) {
        synchronized (this.zYD7SXW6) {
            try {
                z3luKc(obj);
                Object objELbhX59K = this.i2VlO.zDWsfFRp().eLbhX59K(obj);
                if (objELbhX59K != null) {
                    if (objELbhX59K instanceof androidx.collection.UjGBKKw) {
                        androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) objELbhX59K;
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
                                            z3luKc((I1KGSb0S) objArr[(i10 << 3) + i12]);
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
                    } else {
                        z3luKc((I1KGSb0S) objELbhX59K);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean jdF33N() {
        return this.qLTwSRg.oG3PNj();
    }

    public final void mK94T() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i10;
        char c11;
        long j14;
        long j15;
        int i11;
        boolean zZDWsfFRp;
        long[] jArr3;
        int i12;
        int i13;
        androidx.collection.I1KGSb0S i1KGSb0SZDWsfFRp = this.i2VlO.zDWsfFRp();
        long[] jArr4 = i1KGSb0SZDWsfFRp.eszJ2B0a;
        int length = jArr4.length - 2;
        char c12 = 7;
        long j16 = -9187201950435737472L;
        int i14 = 8;
        if (length >= 0) {
            int i15 = 0;
            long j17 = 128;
            while (true) {
                long j18 = jArr4[i15];
                j11 = 255;
                if ((((~j18) << c12) & j18 & j16) != j16) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j18 & 255) < j17) {
                            c11 = c12;
                            int i18 = (i15 << 3) + i17;
                            j14 = j16;
                            Object obj = i1KGSb0SZDWsfFRp.aXYSYCVY[i18];
                            Object obj2 = i1KGSb0SZDWsfFRp.eLbhX59K[i18];
                            if (obj2 instanceof androidx.collection.UjGBKKw) {
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) obj2;
                                Object[] objArr = ujGBKKw.aXYSYCVY;
                                long[] jArr5 = ujGBKKw.eszJ2B0a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j15 = j17;
                                    int i19 = 0;
                                    int i20 = i14;
                                    while (true) {
                                        int i21 = length2;
                                        long j19 = jArr5[i19];
                                        j13 = j18;
                                        if ((((~j19) << c11) & j19 & j14) != j14) {
                                            int i22 = 8 - ((~(i19 - i21)) >>> 31);
                                            int i23 = 0;
                                            while (i23 < i22) {
                                                if ((j19 & 255) < j15) {
                                                    jArr3 = jArr4;
                                                    int i24 = (i19 << 3) + i23;
                                                    i12 = i23;
                                                    i13 = i17;
                                                    if (!this.vskcqLTQ.eLbhX59K((I1KGSb0S) objArr[i24])) {
                                                        ujGBKKw.eImdmIyv(i24);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i12 = i23;
                                                    i13 = i17;
                                                }
                                                j19 >>= i20;
                                                i23 = i12 + 1;
                                                i17 = i13;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i10 = i17;
                                            if (i22 != i20) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i10 = i17;
                                        }
                                        length2 = i21;
                                        if (i19 == length2) {
                                            break;
                                        }
                                        i19++;
                                        j18 = j13;
                                        i17 = i10;
                                        jArr4 = jArr2;
                                        i20 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j13 = j18;
                                    i10 = i17;
                                    j15 = j17;
                                }
                                zZDWsfFRp = ujGBKKw.zDWsfFRp();
                            } else {
                                jArr2 = jArr4;
                                j13 = j18;
                                i10 = i17;
                                j15 = j17;
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zZDWsfFRp = !this.vskcqLTQ.eLbhX59K((I1KGSb0S) obj2);
                            }
                            if (zZDWsfFRp) {
                                i1KGSb0SZDWsfFRp.rJCQt16(i18);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr4;
                            j13 = j18;
                            i10 = i17;
                            c11 = c12;
                            j14 = j16;
                            j15 = j17;
                            i11 = i14;
                        }
                        j18 = j13 >> i11;
                        i17 = i10 + 1;
                        i14 = i11;
                        c12 = c11;
                        j16 = j14;
                        j17 = j15;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c10 = c12;
                    j10 = j16;
                    j12 = j17;
                    if (i16 != i14) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c10 = c12;
                    j10 = j16;
                    j12 = j17;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                c12 = c10;
                j16 = j10;
                j17 = j12;
                jArr4 = jArr;
                i14 = 8;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        if (!this.dNE3s.ivfTYNl()) {
            return;
        }
        androidx.collection.UjGBKKw ujGBKKw2 = this.dNE3s;
        Object[] objArr2 = ujGBKKw2.aXYSYCVY;
        long[] jArr6 = ujGBKKw2.eszJ2B0a;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i25 = 0;
        while (true) {
            long j20 = jArr6[i25];
            if ((((~j20) << c10) & j20 & j10) != j10) {
                int i26 = 8 - ((~(i25 - length3)) >>> 31);
                for (int i27 = 0; i27 < i26; i27++) {
                    if ((j20 & j11) < j12) {
                        int i28 = (i25 << 3) + i27;
                        if (!((EfnyevO) objArr2[i28]).oyaOvpOs()) {
                            ujGBKKw2.eImdmIyv(i28);
                        }
                    }
                    j20 >>= 8;
                }
                if (i26 != 8) {
                    return;
                }
            }
            if (i25 == length3) {
                return;
            } else {
                i25++;
            }
        }
    }

    @Override // androidx.compose.runtime.EY5bX
    public void mTWLV() {
        synchronized (this.zYD7SXW6) {
            try {
                eImdmIyv(this.zigsCJW);
                wtGiK9b();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.xINpNt2d.isEmpty()) {
                            new MY3jR(this.xINpNt2d).osx7Pl0E();
                        }
                        throw th2;
                    } catch (Exception e10) {
                        oyaOvpOs();
                        throw e10;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final boolean myMyVU(EfnyevO efnyevO, Object obj) {
        return rJCQt16() && this.qLTwSRg.qTUhfZ(efnyevO, obj);
    }

    @Override // androidx.compose.runtime.EY5bX
    public void n84TFkA9() {
        synchronized (this.zYD7SXW6) {
            try {
                for (Object obj : this.fdmP9GD.d3penA()) {
                    EfnyevO efnyevO = obj instanceof EfnyevO ? (EfnyevO) obj : null;
                    if (efnyevO != null) {
                        efnyevO.invalidate();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void nyeBEo() {
        Object andSet = this.gmzPK.getAndSet(Jg4Z0Io9.eszJ2B0a);
        if (andSet != null) {
            if (Intrinsics.areEqual(andSet, Jg4Z0Io9.eszJ2B0a)) {
                Gyx10a.oyaOvpOs("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                c1pvtY((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                Gyx10a.oyaOvpOs("corrupt pendingModifications drain: " + this.gmzPK);
                throw new KotlinNothingValueException();
            }
            for (Set set : (Set[]) andSet) {
                c1pvtY(set, true);
            }
        }
    }

    @Override // androidx.compose.runtime.EY5bX
    public void oZ7qYn() {
        synchronized (this.zYD7SXW6) {
            try {
                this.qLTwSRg.supclA();
                if (!this.xINpNt2d.isEmpty()) {
                    new MY3jR(this.xINpNt2d).osx7Pl0E();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.xINpNt2d.isEmpty()) {
                            new MY3jR(this.xINpNt2d).osx7Pl0E();
                        }
                        throw th2;
                    } catch (Exception e10) {
                        oyaOvpOs();
                        throw e10;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[LOOP:0: B:7:0x0016->B:21:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[SYNTHETIC] */
    @Override // androidx.compose.runtime.EY5bX
    public boolean osx7Pl0E(Set set) {
        if (set instanceof androidx.compose.runtime.collection.LNd998w) {
            androidx.collection.ECK8f eCK8fELbhX59K = ((androidx.compose.runtime.collection.LNd998w) set).eLbhX59K();
            Object[] objArr = eCK8fELbhX59K.aXYSYCVY;
            long[] jArr = eCK8fELbhX59K.eszJ2B0a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj = objArr[(i10 << 3) + i12];
                                if (this.vskcqLTQ.eLbhX59K(obj) || this.i2VlO.eLbhX59K(obj)) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 == 8) {
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    } else if (i10 != length) {
                        i10++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (this.vskcqLTQ.eLbhX59K(obj2) || this.i2VlO.eLbhX59K(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.EY5bX
    public void oyaOvpOs() {
        this.gmzPK.set(null);
        this.zigsCJW.eszJ2B0a();
        this.ca3iT.eszJ2B0a();
        if (this.xINpNt2d.isEmpty()) {
            return;
        }
        new MY3jR(this.xINpNt2d).osx7Pl0E();
    }

    @Override // androidx.compose.runtime.EY5bX
    public Object q1ORKN(EY5bX eY5bX, int i10, Function0 function0) {
        if (eY5bX == null || Intrinsics.areEqual(eY5bX, this) || i10 < 0) {
            return function0.invoke();
        }
        this.sRtu3PUY = (JmXmcSi) eY5bX;
        this.ytgMq = i10;
        try {
            return function0.invoke();
        } finally {
            this.sRtu3PUY = null;
            this.ytgMq = 0;
        }
    }

    @Override // androidx.compose.runtime.EY5bX
    public void qLLw0g(List list) throws Exception {
        boolean z10 = true;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!Intrinsics.areEqual(((ROakya) ((Pair) list.get(i10)).getFirst()).aXYSYCVY(), this)) {
                z10 = false;
                break;
            }
        }
        Gyx10a.sVizei(z10);
        try {
            this.qLTwSRg.oZuW0(list);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th2) {
            try {
                if (!this.xINpNt2d.isEmpty()) {
                    new MY3jR(this.xINpNt2d).osx7Pl0E();
                }
                throw th2;
            } catch (Exception e10) {
                oyaOvpOs();
                throw e10;
            }
        }
    }

    @Override // androidx.compose.runtime.EY5bX
    public boolean rJCQt16() {
        return this.qLTwSRg.h50zL1N();
    }

    @Override // androidx.compose.runtime.EY5bX
    public void rjljd6i(Function2 function2) throws Exception {
        try {
            synchronized (this.zYD7SXW6) {
                nyeBEo();
                androidx.compose.runtime.collection.XbU7b xbU7bF4bPf = f4bPf();
                try {
                    egsKh();
                    this.qLTwSRg.e13FQ6(xbU7bF4bPf, function2);
                } catch (Exception e10) {
                    this.xnFvJEz = xbU7bF4bPf;
                    throw e10;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.xINpNt2d.isEmpty()) {
                    new MY3jR(this.xINpNt2d).osx7Pl0E();
                }
                throw th2;
            } catch (Exception e11) {
                oyaOvpOs();
                throw e11;
            }
        }
    }

    @Override // androidx.compose.runtime.NUIvmoc
    public boolean rtsRj() {
        boolean z10;
        synchronized (this.zYD7SXW6) {
            z10 = this.xnFvJEz.ivfTYNl() > 0;
        }
        return z10;
    }

    public final void sMxPLer(Object obj, boolean z10) {
        Object objELbhX59K = this.vskcqLTQ.zDWsfFRp().eLbhX59K(obj);
        if (objELbhX59K == null) {
            return;
        }
        if (!(objELbhX59K instanceof androidx.collection.UjGBKKw)) {
            EfnyevO efnyevO = (EfnyevO) objELbhX59K;
            if (this.bBHqyf.osx7Pl0E(obj, efnyevO) || efnyevO.rtsRj(obj) == ZnYtB8l.IGNORED) {
                return;
            }
            if (!efnyevO.oyaOvpOs() || z10) {
                this.pz7TsV.oZ7qYn(efnyevO);
                return;
            } else {
                this.dNE3s.oZ7qYn(efnyevO);
                return;
            }
        }
        androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) objELbhX59K;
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
                    if ((255 & j10) < 128) {
                        EfnyevO efnyevO2 = (EfnyevO) objArr[(i10 << 3) + i12];
                        if (!this.bBHqyf.osx7Pl0E(obj, efnyevO2) && efnyevO2.rtsRj(obj) != ZnYtB8l.IGNORED) {
                            if (!efnyevO2.oyaOvpOs() || z10) {
                                this.pz7TsV.oZ7qYn(efnyevO2);
                            } else {
                                this.dNE3s.oZ7qYn(efnyevO2);
                            }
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

    @Override // androidx.compose.runtime.EY5bX
    public boolean uTIfLNK0() {
        boolean zJQ1un5PA;
        synchronized (this.zYD7SXW6) {
            try {
                nyeBEo();
                try {
                    androidx.compose.runtime.collection.XbU7b xbU7bF4bPf = f4bPf();
                    try {
                        egsKh();
                        zJQ1un5PA = this.qLTwSRg.jQ1un5PA(xbU7bF4bPf);
                        if (!zJQ1un5PA) {
                            wtGiK9b();
                        }
                    } catch (Exception e10) {
                        this.xnFvJEz = xbU7bF4bPf;
                        throw e10;
                    }
                } catch (Throwable th2) {
                    try {
                        if (!this.xINpNt2d.isEmpty()) {
                            new MY3jR(this.xINpNt2d).osx7Pl0E();
                        }
                        throw th2;
                    } catch (Exception e11) {
                        oyaOvpOs();
                        throw e11;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zJQ1un5PA;
    }

    @Override // androidx.compose.runtime.EY5bX
    public void uYRSwDm(Function0 function0) {
        this.qLTwSRg.elpzZmY(function0);
    }

    public final void wtGiK9b() {
        Object andSet = this.gmzPK.getAndSet(null);
        if (Intrinsics.areEqual(andSet, Jg4Z0Io9.eszJ2B0a)) {
            return;
        }
        if (andSet instanceof Set) {
            c1pvtY((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c1pvtY(set, false);
            }
            return;
        }
        if (andSet == null) {
            Gyx10a.oyaOvpOs("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        Gyx10a.oyaOvpOs("corrupt pendingModifications drain: " + this.gmzPK);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.EY5bX
    public void yxejkub(Set set) {
        Object obj;
        Object objPlus;
        do {
            obj = this.gmzPK.get();
            if (obj == null ? true : Intrinsics.areEqual(obj, Jg4Z0Io9.eszJ2B0a)) {
                objPlus = set;
            } else if (obj instanceof Set) {
                objPlus = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.gmzPK).toString());
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objPlus = ArraysKt.plus((Set[]) obj, set);
            }
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(this.gmzPK, obj, objPlus));
        if (obj == null) {
            synchronized (this.zYD7SXW6) {
                wtGiK9b();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void z3luKc(Object obj) {
        Object objELbhX59K = this.vskcqLTQ.zDWsfFRp().eLbhX59K(obj);
        if (objELbhX59K == null) {
            return;
        }
        if (!(objELbhX59K instanceof androidx.collection.UjGBKKw)) {
            EfnyevO efnyevO = (EfnyevO) objELbhX59K;
            if (efnyevO.rtsRj(obj) == ZnYtB8l.IMMINENT) {
                this.bBHqyf.eszJ2B0a(obj, efnyevO);
                return;
            }
            return;
        }
        androidx.collection.UjGBKKw ujGBKKw = (androidx.collection.UjGBKKw) objELbhX59K;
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
                    if ((255 & j10) < 128) {
                        EfnyevO efnyevO2 = (EfnyevO) objArr[(i10 << 3) + i12];
                        if (efnyevO2.rtsRj(obj) == ZnYtB8l.IMMINENT) {
                            this.bBHqyf.eszJ2B0a(obj, efnyevO2);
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

    @Override // androidx.compose.runtime.C7hy1o
    public void zDWsfFRp(EfnyevO efnyevO) {
        this.cOkM2 = true;
    }

    @Override // androidx.compose.runtime.EY5bX
    public void zPJpxWz() {
        synchronized (this.zYD7SXW6) {
            try {
                if (this.ca3iT.zDWsfFRp()) {
                    eImdmIyv(this.ca3iT);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.xINpNt2d.isEmpty()) {
                            new MY3jR(this.xINpNt2d).osx7Pl0E();
                        }
                        throw th2;
                    } catch (Exception e10) {
                        oyaOvpOs();
                        throw e10;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public /* synthetic */ JmXmcSi(O5Z56VT6 o5z56vt6, XbU7b xbU7b, CoroutineContext coroutineContext, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o5z56vt6, xbU7b, (i10 & 4) != 0 ? null : coroutineContext);
    }
}
