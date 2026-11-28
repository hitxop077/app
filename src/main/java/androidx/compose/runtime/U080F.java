package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F implements SFMiYa {
    public final pmm4c.AAnYcst aNB31q;
    public final androidx.compose.runtime.XbU7b aXYSYCVY;
    public boolean c1pvtY;
    public S104V ceTXybVl;
    public Xad7syi d3penA;
    public pmm4c.MY3jR dUI84;
    public final O5Z56VT6 eLbhX59K;
    public boolean egsKh;
    public ArqY6z f4bPf;
    public androidx.compose.runtime.LNd998w fIz14cTt;
    public final Kb9URZ fk0tr;
    public final RFQ3AA8 gA0EO;
    public final Set ivfTYNl;
    public boolean jAM6dcNA;
    public boolean jdF33N;
    public boolean m7KrVcu;
    public boolean mK94T;
    public androidx.collection.IMpOqqn mTWLV;
    public boolean myMyVU;
    public int nyeBEo;
    public final EY5bX oZ7qYn;
    public pmm4c.MY3jR osx7Pl0E;
    public int q1ORKN;
    public int qLLw0g;
    public boolean rJCQt16;
    public int rrOpSI;
    public boolean rtsRj;
    public androidx.compose.runtime.collection.MY3jR sMxPLer;
    public pmm4c.RFQ3AA8 sVizei;
    public ANa7XE sgXstV;
    public int uTIfLNK0;
    public int wtGiK9b;
    public pmm4c.MY3jR ydGaB1bU;
    public int[] yxejkub;
    public boolean z3luKc;
    public final Xad7syi zDWsfFRp;
    public LzHtV zPJpxWz;
    public final Kb9URZ rjljd6i = new Kb9URZ();
    public final ZQB7k uYRSwDm = new ZQB7k();
    public final List oyaOvpOs = new ArrayList();
    public final ZQB7k n84TFkA9 = new ZQB7k();
    public ANa7XE bsO5Vo = androidx.compose.runtime.internal.XbU7b.eszJ2B0a();
    public final ZQB7k eImdmIyv = new ZQB7k();
    public int eTQUrp = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends O5Z56VT6 {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;
        public Set ivfTYNl;
        public final PGzD6265 zDWsfFRp;
        public final Set osx7Pl0E = new LinkedHashSet();
        public final FjjWA4N dUI84 = SvaBAkIt.rjljd6i(androidx.compose.runtime.internal.XbU7b.eszJ2B0a(), SvaBAkIt.rJCQt16());

        public AAnYcst(int i10, boolean z10, boolean z11, PGzD6265 pGzD6265) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
            this.zDWsfFRp = pGzD6265;
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void aXYSYCVY() {
            U080F.this.nyeBEo--;
        }

        public final void bsO5Vo(ANa7XE aNa7XE) {
            this.dUI84.setValue(aNa7XE);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public int dUI84() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public boolean eLbhX59K() {
            return U080F.this.eLbhX59K.eLbhX59K();
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void eszJ2B0a(EY5bX eY5bX, Function2 function2) {
            U080F.this.eLbhX59K.eszJ2B0a(eY5bX, function2);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public boolean ivfTYNl() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void jAM6dcNA(EY5bX eY5bX) {
            U080F.this.eLbhX59K.jAM6dcNA(eY5bX);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void mTWLV() {
            U080F.this.nyeBEo++;
        }

        public final ANa7XE n84TFkA9() {
            return (ANa7XE) this.dUI84.getValue();
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public CoroutineContext oZ7qYn() {
            return U080F.this.eLbhX59K.oZ7qYn();
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public ANa7XE osx7Pl0E() {
            return n84TFkA9();
        }

        public final Set oyaOvpOs() {
            return this.osx7Pl0E;
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public VaiTyLF q1ORKN(ROakya rOakya) {
            return U080F.this.eLbhX59K.q1ORKN(rOakya);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void qLLw0g(EY5bX eY5bX) {
            U080F.this.eLbhX59K.qLLw0g(U080F.this.gGesuy64());
            U080F.this.eLbhX59K.qLLw0g(eY5bX);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void rJCQt16(SFMiYa sFMiYa) {
            Set<Set> set = this.ivfTYNl;
            if (set != null) {
                for (Set set2 : set) {
                    Intrinsics.checkNotNull(sFMiYa, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((U080F) sFMiYa).zDWsfFRp);
                }
            }
            TypeIntrinsics.asMutableCollection(this.osx7Pl0E).remove(sFMiYa);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public PGzD6265 rjljd6i() {
            return this.zDWsfFRp;
        }

        public final void rtsRj() {
            if (this.osx7Pl0E.isEmpty()) {
                return;
            }
            Set set = this.ivfTYNl;
            if (set != null) {
                for (U080F u080f : this.osx7Pl0E) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        ((Set) it2.next()).remove(u080f.zDWsfFRp);
                    }
                }
            }
            this.osx7Pl0E.clear();
        }

        public final void sMxPLer(ANa7XE aNa7XE) {
            bsO5Vo(aNa7XE);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void uTIfLNK0(Set set) {
            Set hashSet = this.ivfTYNl;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.ivfTYNl = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void uYRSwDm(SFMiYa sFMiYa) {
            Intrinsics.checkNotNull(sFMiYa, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.uYRSwDm((U080F) sFMiYa);
            this.osx7Pl0E.add(sFMiYa);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void yxejkub(EY5bX eY5bX) {
            U080F.this.eLbhX59K.yxejkub(eY5bX);
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public boolean zDWsfFRp() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.runtime.O5Z56VT6
        public void zPJpxWz(ROakya rOakya) {
            U080F.this.eLbhX59K.zPJpxWz(rOakya);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ pmm4c.MY3jR $offsetChanges;
        final /* synthetic */ S104V $reader;
        final /* synthetic */ ROakya $to;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(pmm4c.MY3jR mY3jR, S104V s104v, ROakya rOakya) {
            super(0);
            this.$offsetChanges = mY3jR;
            this.$reader = s104v;
            this.$to = rOakya;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m181invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m181invoke() {
            pmm4c.AAnYcst aAnYcst = U080F.this.aNB31q;
            pmm4c.MY3jR mY3jR = this.$offsetChanges;
            U080F u080f = U080F.this;
            S104V s104v = this.$reader;
            ROakya rOakya = this.$to;
            pmm4c.MY3jR mY3jRUYRSwDm = aAnYcst.uYRSwDm();
            try {
                aAnYcst.m7KrVcu(mY3jR);
                S104V s104vO2Yc6s8 = u080f.o2Yc6s8();
                int[] iArr = u080f.yxejkub;
                androidx.compose.runtime.collection.MY3jR mY3jR2 = u080f.sMxPLer;
                u080f.yxejkub = null;
                u080f.sMxPLer = null;
                try {
                    u080f.xtDvlagA(s104v);
                    pmm4c.AAnYcst aAnYcst2 = u080f.aNB31q;
                    boolean zYxejkub = aAnYcst2.yxejkub();
                    try {
                        aAnYcst2.rrOpSI(false);
                        rOakya.eLbhX59K();
                        u080f.pwNLHN6(null, rOakya.ivfTYNl(), rOakya.osx7Pl0E(), true);
                        aAnYcst2.rrOpSI(zYxejkub);
                        Unit unit = Unit.INSTANCE;
                        u080f.xtDvlagA(s104vO2Yc6s8);
                        u080f.yxejkub = iArr;
                        u080f.sMxPLer = mY3jR2;
                        aAnYcst.m7KrVcu(mY3jRUYRSwDm);
                    } catch (Throwable th2) {
                        aAnYcst2.rrOpSI(zYxejkub);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    u080f.xtDvlagA(s104vO2Yc6s8);
                    u080f.yxejkub = iArr;
                    u080f.sMxPLer = mY3jR2;
                    throw th3;
                }
            } catch (Throwable th4) {
                aAnYcst.m7KrVcu(mY3jRUYRSwDm);
                throw th4;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ ROakya $to;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ROakya rOakya) {
            super(0);
            this.$to = rOakya;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m182invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m182invoke() {
            U080F u080f = U080F.this;
            this.$to.eLbhX59K();
            u080f.pwNLHN6(null, this.$to.ivfTYNl(), this.$to.osx7Pl0E(), true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements UjGBKKw {
        public RFQ3AA8() {
        }

        @Override // androidx.compose.runtime.UjGBKKw
        public void aXYSYCVY(I1KGSb0S i1KGSb0S) {
            U080F.this.nyeBEo++;
        }

        @Override // androidx.compose.runtime.UjGBKKw
        public void eszJ2B0a(I1KGSb0S i1KGSb0S) {
            U080F.this.nyeBEo--;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ PNhZ1c $content;
        final /* synthetic */ Object $parameter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(PNhZ1c pNhZ1c, Object obj) {
            super(2);
            this.$parameter = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
            } else {
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(316014703, i10, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3293)");
                }
                throw null;
            }
        }
    }

    public U080F(androidx.compose.runtime.XbU7b xbU7b, O5Z56VT6 o5z56vt6, Xad7syi xad7syi, Set set, pmm4c.MY3jR mY3jR, pmm4c.MY3jR mY3jR2, EY5bX eY5bX) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = o5z56vt6;
        this.zDWsfFRp = xad7syi;
        this.ivfTYNl = set;
        this.osx7Pl0E = mY3jR;
        this.dUI84 = mY3jR2;
        this.oZ7qYn = eY5bX;
        this.jdF33N = o5z56vt6.ivfTYNl() || o5z56vt6.eLbhX59K();
        this.gA0EO = new RFQ3AA8();
        this.fk0tr = new Kb9URZ();
        S104V s104vSVizei = xad7syi.sVizei();
        s104vSVizei.zDWsfFRp();
        this.ceTXybVl = s104vSVizei;
        Xad7syi xad7syi2 = new Xad7syi();
        if (o5z56vt6.ivfTYNl()) {
            xad7syi2.c1pvtY();
        }
        if (o5z56vt6.eLbhX59K()) {
            xad7syi2.sMxPLer();
        }
        this.d3penA = xad7syi2;
        ArqY6z arqY6zHOK23P5 = xad7syi2.hOK23P5();
        arqY6zHOK23P5.myMyVU(true);
        this.f4bPf = arqY6zHOK23P5;
        this.aNB31q = new pmm4c.AAnYcst(this, this.osx7Pl0E);
        S104V s104vSVizei2 = this.d3penA.sVizei();
        try {
            androidx.compose.runtime.LNd998w lNd998wEszJ2B0a = s104vSVizei2.eszJ2B0a(0);
            s104vSVizei2.zDWsfFRp();
            this.fIz14cTt = lNd998wEszJ2B0a;
            this.sVizei = new pmm4c.RFQ3AA8();
        } catch (Throwable th2) {
            s104vSVizei2.zDWsfFRp();
            throw th2;
        }
    }

    public static final int fJF5ikJ(U080F u080f, int i10, boolean z10, int i11) {
        S104V s104v = u080f.ceTXybVl;
        if (s104v.fk0tr(i10)) {
            int iWtGiK9b = s104v.wtGiK9b(i10);
            Object objJdF33N = s104v.jdF33N(i10);
            if (iWtGiK9b != 206 || !Intrinsics.areEqual(objJdF33N, Gyx10a.fk0tr())) {
                if (s104v.d3penA(i10)) {
                    return 1;
                }
                return s104v.ydGaB1bU(i10);
            }
            Object objNyeBEo = s104v.nyeBEo(i10, 0);
            MY3jR mY3jR = objNyeBEo instanceof MY3jR ? (MY3jR) objNyeBEo : null;
            if (mY3jR != null) {
                for (U080F u080f2 : mY3jR.eszJ2B0a().oyaOvpOs()) {
                    u080f2.fDw2PHn();
                    u080f.eLbhX59K.yxejkub(u080f2.gGesuy64());
                }
            }
            return s104v.ydGaB1bU(i10);
        }
        if (!s104v.ivfTYNl(i10)) {
            if (s104v.d3penA(i10)) {
                return 1;
            }
            return s104v.ydGaB1bU(i10);
        }
        int iGA0EO = s104v.gA0EO(i10) + i10;
        int iFJF5ikJ = 0;
        for (int iGA0EO2 = i10 + 1; iGA0EO2 < iGA0EO; iGA0EO2 += s104v.gA0EO(iGA0EO2)) {
            boolean zD3penA = s104v.d3penA(iGA0EO2);
            if (zD3penA) {
                u080f.aNB31q.rjljd6i();
                u080f.aNB31q.bsO5Vo(s104v.myMyVU(iGA0EO2));
            }
            iFJF5ikJ += fJF5ikJ(u080f, iGA0EO2, zD3penA || z10, zD3penA ? 0 : i11 + iFJF5ikJ);
            if (zD3penA) {
                u080f.aNB31q.rjljd6i();
                u080f.aNB31q.mK94T();
            }
        }
        if (s104v.d3penA(i10)) {
            return 1;
        }
        return iFJF5ikJ;
    }

    public static /* synthetic */ Object pjLCAo(U080F u080f, EY5bX eY5bX, EY5bX eY5bX2, Integer num, List list, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eY5bX = null;
        }
        if ((i10 & 2) != 0) {
            eY5bX2 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return u080f.k85yoboL(eY5bX, eY5bX2, num, list, function0);
    }

    public final void aB0u11() {
        if (this.f4bPf.wZvYQ()) {
            ArqY6z arqY6zHOK23P5 = this.d3penA.hOK23P5();
            this.f4bPf = arqY6zHOK23P5;
            arqY6zHOK23P5.jQ1un5PA();
            this.myMyVU = false;
            this.sgXstV = null;
        }
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean aNB31q(Object obj) {
        if (xAepMXB() == obj) {
            return false;
        }
        jAMNa31d(obj);
        return true;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean aXYSYCVY() {
        EfnyevO efnyevOJwHWK;
        return (eImdmIyv() || this.mK94T || this.c1pvtY || (efnyevOJwHWK = jwHWK()) == null || efnyevOJwHWK.uYRSwDm() || this.jAM6dcNA) ? false : true;
    }

    public final int ajI4U(int i10, int i11, int i12, int i13) {
        if (i10 == i12) {
            return i13;
        }
        int iCSo0B = cSo0B(this.ceTXybVl, i10);
        if (iCSo0B == 126665345) {
            return iCSo0B;
        }
        int iFIz14cTt = this.ceTXybVl.fIz14cTt(i10);
        if (iFIz14cTt != i12) {
            i13 = ajI4U(iFIz14cTt, rxiMtKDl(iFIz14cTt), i12, i13);
        }
        if (this.ceTXybVl.z3luKc(i10)) {
            i11 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i13, 3) ^ iCSo0B, 3) ^ i11;
    }

    public final void asrpyB(int i10, int i11) {
        if (i10 <= 0 || i10 == i11) {
            return;
        }
        asrpyB(this.ceTXybVl.fIz14cTt(i10), i11);
        if (this.ceTXybVl.d3penA(i10)) {
            this.aNB31q.bsO5Vo(sxIF4R1(this.ceTXybVl, i10));
        }
    }

    public final void ax4dV(androidx.compose.runtime.collection.XbU7b xbU7b, Function2 function2) {
        boolean z10;
        if (this.z3luKc) {
            Gyx10a.rtsRj("Reentrant composition is not supported");
        }
        Object objEszJ2B0a = Uax1Qkb.eszJ2B0a.eszJ2B0a("Compose:recompose");
        try {
            this.wtGiK9b = androidx.compose.runtime.snapshots.VI3TfJlk.egsKh().osx7Pl0E();
            this.sMxPLer = null;
            androidx.collection.I1KGSb0S i1KGSb0SZDWsfFRp = xbU7b.zDWsfFRp();
            Object[] objArr = i1KGSb0SZDWsfFRp.aXYSYCVY;
            Object[] objArr2 = i1KGSb0SZDWsfFRp.eLbhX59K;
            long[] jArr = i1KGSb0SZDWsfFRp.eszJ2B0a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j10 & 255) < 128) {
                                int i14 = (i10 << 3) + i13;
                                Object obj = objArr[i14];
                                Object obj2 = objArr2[i14];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                androidx.compose.runtime.LNd998w lNd998wRjljd6i = ((EfnyevO) obj).rjljd6i();
                                if (lNd998wRjljd6i != null) {
                                    int iEszJ2B0a = lNd998wRjljd6i.eszJ2B0a();
                                    List list = this.oyaOvpOs;
                                    EfnyevO efnyevO = (EfnyevO) obj;
                                    if (obj2 == UhFXwfhx.eszJ2B0a) {
                                        obj2 = null;
                                    }
                                    list.add(new VX4rr(efnyevO, iEszJ2B0a, obj2));
                                }
                            }
                            j10 >>= i11;
                            i13++;
                            i11 = i11;
                        }
                        z10 = true;
                        if (i12 != i11) {
                            break;
                        }
                    } else {
                        z10 = true;
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            } else {
                z10 = true;
            }
            CollectionsKt.sortWith(this.oyaOvpOs, Gyx10a.dUI84);
            this.qLLw0g = 0;
            this.z3luKc = z10;
            try {
                leZeY();
                Object objXAepMXB = xAepMXB();
                if (objXAepMXB != function2 && function2 != null) {
                    jAMNa31d(function2);
                }
                RFQ3AA8 rfq3aa8 = this.gA0EO;
                androidx.compose.runtime.collection.AAnYcst aAnYcstELbhX59K = SvaBAkIt.eLbhX59K();
                try {
                    aAnYcstELbhX59K.eLbhX59K(rfq3aa8);
                    if (function2 != null) {
                        iqeJCB(200, Gyx10a.eTQUrp());
                        androidx.compose.runtime.RFQ3AA8.zDWsfFRp(this, function2);
                        pIeOLUO0();
                    } else if ((!this.jAM6dcNA && !this.c1pvtY) || objXAepMXB == null || Intrinsics.areEqual(objXAepMXB, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                        kuaYnerb();
                    } else {
                        iqeJCB(200, Gyx10a.eTQUrp());
                        androidx.compose.runtime.RFQ3AA8.zDWsfFRp(this, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(objXAepMXB, 2));
                        pIeOLUO0();
                    }
                    aAnYcstELbhX59K.jdF33N(aAnYcstELbhX59K.bsO5Vo() - 1);
                    u4hrVG5i();
                    this.z3luKc = false;
                    this.oyaOvpOs.clear();
                    yRhi0ouT();
                    Unit unit = Unit.INSTANCE;
                    Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
                } catch (Throwable th2) {
                    aAnYcstELbhX59K.jdF33N(aAnYcstELbhX59K.bsO5Vo() - 1);
                    throw th2;
                }
            } catch (Throwable th3) {
                this.z3luKc = false;
                this.oyaOvpOs.clear();
                jNLC3lHE();
                yRhi0ouT();
                throw th3;
            }
        } catch (Throwable th4) {
            Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
            throw th4;
        }
    }

    public final void bJd1xA(List list) throws Throwable {
        pmm4c.AAnYcst aAnYcst;
        pmm4c.AAnYcst aAnYcst2;
        S104V s104v;
        pmm4c.MY3jR mY3jR;
        S104V s104v2;
        int i10 = 1;
        pmm4c.AAnYcst aAnYcst3 = this.aNB31q;
        pmm4c.MY3jR mY3jR2 = this.dUI84;
        pmm4c.MY3jR mY3jRUYRSwDm = aAnYcst3.uYRSwDm();
        try {
            aAnYcst3.m7KrVcu(mY3jR2);
            this.aNB31q.fIz14cTt();
            int size = list.size();
            int i11 = 0;
            int i12 = 0;
            while (i12 < size) {
                try {
                    Pair pair = (Pair) list.get(i12);
                    ROakya rOakya = (ROakya) pair.component1();
                    ROakya rOakya2 = (ROakya) pair.component2();
                    androidx.compose.runtime.LNd998w lNd998wEszJ2B0a = rOakya.eszJ2B0a();
                    int iQ1ORKN = rOakya.dUI84().q1ORKN(lNd998wEszJ2B0a);
                    androidx.compose.runtime.internal.LNd998w lNd998w = new androidx.compose.runtime.internal.LNd998w(i11, i10, null);
                    this.aNB31q.ivfTYNl(lNd998w, lNd998wEszJ2B0a);
                    if (rOakya2 == null) {
                        if (Intrinsics.areEqual(rOakya.dUI84(), this.d3penA)) {
                            yRhi0ouT();
                        }
                        S104V s104vSVizei = rOakya.dUI84().sVizei();
                        try {
                            s104vSVizei.sVizei(iQ1ORKN);
                            this.aNB31q.eImdmIyv(iQ1ORKN);
                            pmm4c.MY3jR mY3jR3 = new pmm4c.MY3jR();
                            s104v2 = s104vSVizei;
                            try {
                                pjLCAo(this, null, null, null, null, new LNd998w(mY3jR3, s104vSVizei, rOakya), 15, null);
                                this.aNB31q.jAM6dcNA(mY3jR3, lNd998w);
                                Unit unit = Unit.INSTANCE;
                                s104v2.zDWsfFRp();
                                aAnYcst2 = aAnYcst3;
                            } catch (Throwable th2) {
                                th = th2;
                                s104v2.zDWsfFRp();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            s104v2 = s104vSVizei;
                        }
                    } else {
                        VaiTyLF vaiTyLFQ1ORKN = this.eLbhX59K.q1ORKN(rOakya2);
                        Xad7syi xad7syiDUI84 = rOakya2.dUI84();
                        androidx.compose.runtime.LNd998w lNd998wEszJ2B0a2 = rOakya2.eszJ2B0a();
                        List listRJCQt16 = Gyx10a.rJCQt16(xad7syiDUI84, lNd998wEszJ2B0a2);
                        if (!listRJCQt16.isEmpty()) {
                            this.aNB31q.aXYSYCVY(listRJCQt16, lNd998w);
                            if (Intrinsics.areEqual(rOakya.dUI84(), this.zDWsfFRp)) {
                                int iQ1ORKN2 = this.zDWsfFRp.q1ORKN(lNd998wEszJ2B0a);
                                pCNha(iQ1ORKN2, iH2Sq1o7(iQ1ORKN2) + listRJCQt16.size());
                            }
                        }
                        this.aNB31q.eLbhX59K(vaiTyLFQ1ORKN, this.eLbhX59K, rOakya2, rOakya);
                        S104V s104vSVizei2 = xad7syiDUI84.sVizei();
                        try {
                            S104V s104vO2Yc6s8 = o2Yc6s8();
                            int[] iArr = this.yxejkub;
                            androidx.compose.runtime.collection.MY3jR mY3jR4 = this.sMxPLer;
                            this.yxejkub = null;
                            this.sMxPLer = null;
                            try {
                                xtDvlagA(s104vSVizei2);
                                int iQ1ORKN3 = xad7syiDUI84.q1ORKN(lNd998wEszJ2B0a2);
                                s104vSVizei2.sVizei(iQ1ORKN3);
                                this.aNB31q.eImdmIyv(iQ1ORKN3);
                                pmm4c.MY3jR mY3jR5 = new pmm4c.MY3jR();
                                pmm4c.AAnYcst aAnYcst4 = this.aNB31q;
                                pmm4c.MY3jR mY3jRUYRSwDm2 = aAnYcst4.uYRSwDm();
                                try {
                                    aAnYcst4.m7KrVcu(mY3jR5);
                                    s104v = s104vSVizei2;
                                    try {
                                        pmm4c.AAnYcst aAnYcst5 = this.aNB31q;
                                        boolean zYxejkub = aAnYcst5.yxejkub();
                                        try {
                                            aAnYcst5.rrOpSI(false);
                                            EY5bX eY5bXAXYSYCVY = rOakya2.aXYSYCVY();
                                            EY5bX eY5bXAXYSYCVY2 = rOakya.aXYSYCVY();
                                            Integer numValueOf = Integer.valueOf(s104v.qLLw0g());
                                            List listZDWsfFRp = rOakya2.zDWsfFRp();
                                            try {
                                                N1vNRFSd n1vNRFSd = new N1vNRFSd(rOakya);
                                                pmm4c.AAnYcst aAnYcst6 = aAnYcst3;
                                                mY3jR = mY3jRUYRSwDm2;
                                                aAnYcst2 = aAnYcst6;
                                                mY3jR4 = mY3jR4;
                                                iArr = iArr;
                                                try {
                                                    k85yoboL(eY5bXAXYSYCVY, eY5bXAXYSYCVY2, numValueOf, listZDWsfFRp, n1vNRFSd);
                                                    try {
                                                        aAnYcst5.rrOpSI(zYxejkub);
                                                        try {
                                                            aAnYcst4.m7KrVcu(mY3jR);
                                                            this.aNB31q.jAM6dcNA(mY3jR5, lNd998w);
                                                            Unit unit2 = Unit.INSTANCE;
                                                            try {
                                                                xtDvlagA(s104vO2Yc6s8);
                                                                this.yxejkub = iArr;
                                                                this.sMxPLer = mY3jR4;
                                                                s104v.zDWsfFRp();
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                s104v.zDWsfFRp();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            xtDvlagA(s104vO2Yc6s8);
                                                            this.yxejkub = iArr;
                                                            this.sMxPLer = mY3jR4;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        aAnYcst4.m7KrVcu(mY3jR);
                                                        throw th;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    aAnYcst5.rrOpSI(zYxejkub);
                                                    throw th;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                mY3jR4 = mY3jR4;
                                                mY3jR = mY3jRUYRSwDm2;
                                                aAnYcst5.rrOpSI(zYxejkub);
                                                throw th;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            mY3jR4 = mY3jR4;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        mY3jR = mY3jRUYRSwDm2;
                                        aAnYcst4.m7KrVcu(mY3jR);
                                        throw th;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    s104v = s104vSVizei2;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                iArr = iArr;
                                mY3jR4 = mY3jR4;
                                s104v = s104vSVizei2;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            s104v = s104vSVizei2;
                        }
                    }
                    try {
                        this.aNB31q.yiLiUsMh();
                        i12++;
                        i10 = i10;
                        size = size;
                        aAnYcst3 = aAnYcst2;
                        i11 = 0;
                    } catch (Throwable th14) {
                        th = th14;
                        aAnYcst = aAnYcst2;
                        aAnYcst.m7KrVcu(mY3jRUYRSwDm);
                        throw th;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    aAnYcst2 = aAnYcst3;
                }
            }
            pmm4c.AAnYcst aAnYcst7 = aAnYcst3;
            this.aNB31q.oZ7qYn();
            this.aNB31q.eImdmIyv(0);
            aAnYcst7.m7KrVcu(mY3jRUYRSwDm);
        } catch (Throwable th16) {
            th = th16;
            aAnYcst = aAnYcst3;
        }
    }

    public final androidx.compose.runtime.LNd998w bYzRfh() {
        int i10;
        int i11;
        if (eImdmIyv()) {
            if (!Gyx10a.ceTXybVl(this.f4bPf)) {
                return null;
            }
            int iAkPTh9t = this.f4bPf.akPTh9t() - 1;
            int iOG3PNj = this.f4bPf.oG3PNj(iAkPTh9t);
            while (true) {
                int i12 = iOG3PNj;
                i11 = iAkPTh9t;
                iAkPTh9t = i12;
                if (iAkPTh9t == this.f4bPf.htsFy() || iAkPTh9t < 0) {
                    break;
                }
                iOG3PNj = this.f4bPf.oG3PNj(iAkPTh9t);
            }
            return this.f4bPf.gA0EO(i11);
        }
        if (!Gyx10a.egsKh(this.ceTXybVl)) {
            return null;
        }
        int iQLLw0g = this.ceTXybVl.qLLw0g() - 1;
        int iFIz14cTt = this.ceTXybVl.fIz14cTt(iQLLw0g);
        while (true) {
            int i13 = iFIz14cTt;
            i10 = iQLLw0g;
            iQLLw0g = i13;
            if (iQLLw0g == this.ceTXybVl.n84TFkA9() || iQLLw0g < 0) {
                break;
            }
            iFIz14cTt = this.ceTXybVl.fIz14cTt(iQLLw0g);
        }
        return this.ceTXybVl.eszJ2B0a(i10);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean bsO5Vo(long j10) {
        Object objXAepMXB = xAepMXB();
        if ((objXAepMXB instanceof Long) && j10 == ((Number) objXAepMXB).longValue()) {
            return false;
        }
        jAMNa31d(Long.valueOf(j10));
        return true;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void bzHsCEa() {
        pIeOLUO0();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean c1pvtY(double d10) {
        Object objXAepMXB = xAepMXB();
        if ((objXAepMXB instanceof Double) && d10 == ((Number) objXAepMXB).doubleValue()) {
            return false;
        }
        jAMNa31d(Double.valueOf(d10));
        return true;
    }

    public final void cNOKsX() {
        if (!(!this.z3luKc && this.eTQUrp == 100)) {
            CpUzy.eszJ2B0a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.eTQUrp = -1;
        this.mK94T = false;
    }

    public final int cSo0B(S104V s104v, int i10) {
        Object objMK94T;
        if (!s104v.z3luKc(i10)) {
            int iWtGiK9b = s104v.wtGiK9b(i10);
            return (iWtGiK9b != 207 || (objMK94T = s104v.mK94T(i10)) == null || Intrinsics.areEqual(objMK94T, SFMiYa.eszJ2B0a.eszJ2B0a())) ? iWtGiK9b : objMK94T.hashCode();
        }
        Object objJdF33N = s104v.jdF33N(i10);
        if (objJdF33N != null) {
            return objJdF33N instanceof Enum ? ((Enum) objJdF33N).ordinal() : objJdF33N.hashCode();
        }
        return 0;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void ceTXybVl() {
        this.rJCQt16 = true;
        this.jdF33N = true;
        this.zDWsfFRp.c1pvtY();
        this.d3penA.c1pvtY();
        this.f4bPf.tLvuDX9();
    }

    public final void cn2fu() {
        this.zPJpxWz = null;
        this.qLLw0g = 0;
        this.q1ORKN = 0;
        this.rrOpSI = 0;
        this.rtsRj = false;
        this.aNB31q.sVizei();
        this.fk0tr.eszJ2B0a();
        qCP0O();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public GJpNs6 d3penA() {
        return jwHWK();
    }

    public final ANa7XE dSqtT(ANa7XE aNa7XE, ANa7XE aNa7XE2) {
        ANa7XE.MY3jR mY3jRBuilder = aNa7XE.builder();
        mY3jRBuilder.putAll(aNa7XE2);
        ANa7XE aNa7XEBuild = mY3jRBuilder.build();
        iqeJCB(204, Gyx10a.gA0EO());
        owktvLvb(aNa7XEBuild);
        owktvLvb(aNa7XE2);
        pIeOLUO0();
        return aNa7XEBuild;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void dUI84() {
        k1RnCK1W(true);
    }

    public final void e0iijGfH(int i10) {
        fJF5ikJ(this, i10, false, 0);
        this.aNB31q.rjljd6i();
    }

    public final void e13FQ6(androidx.compose.runtime.collection.XbU7b xbU7b, Function2 function2) {
        if (!this.osx7Pl0E.eLbhX59K()) {
            Gyx10a.rtsRj("Expected applyChanges() to have been called");
        }
        ax4dV(xbU7b, function2);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean eImdmIyv() {
        return this.m7KrVcu;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void eLbhX59K(Object obj, Function2 function2) {
        if (eImdmIyv()) {
            this.sVizei.osx7Pl0E(obj, function2);
        } else {
            this.aNB31q.kOOHmYh(obj, function2);
        }
    }

    public final void eS7gMnr(Object obj) {
        if (obj instanceof B7jyquGm) {
            if (eImdmIyv()) {
                this.aNB31q.sgXstV((B7jyquGm) obj);
            }
            this.ivfTYNl.add(obj);
            obj = new IGWlX((B7jyquGm) obj, bYzRfh());
        }
        jAMNa31d(obj);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public androidx.compose.runtime.XbU7b eTQUrp() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void egsKh() {
        pIeOLUO0();
        EfnyevO efnyevOJwHWK = jwHWK();
        if (efnyevOJwHWK == null || !efnyevOJwHWK.rJCQt16()) {
            return;
        }
        efnyevOJwHWK.nyeBEo(true);
    }

    public final void elpzZmY(Function0 function0) {
        if (this.z3luKc) {
            Gyx10a.rtsRj("Preparing a composition while composing is not supported");
        }
        this.z3luKc = true;
        try {
            function0.invoke();
        } finally {
            this.z3luKc = false;
        }
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void eszJ2B0a(boolean z10) {
        if (!(this.q1ORKN == 0)) {
            Gyx10a.rtsRj("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (eImdmIyv()) {
            return;
        }
        if (!z10) {
            r1Qlf();
            return;
        }
        int iQLLw0g = this.ceTXybVl.qLLw0g();
        int iZPJpxWz = this.ceTXybVl.zPJpxWz();
        this.aNB31q.zDWsfFRp();
        Gyx10a.fIz14cTt(this.oyaOvpOs, iQLLw0g, iZPJpxWz);
        this.ceTXybVl.hOK23P5();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void f4bPf() {
        if (this.mK94T && this.ceTXybVl.n84TFkA9() == this.eTQUrp) {
            this.eTQUrp = -1;
            this.mK94T = false;
        }
        k1RnCK1W(false);
    }

    public final void fDw2PHn() {
        if (this.zDWsfFRp.eImdmIyv()) {
            pmm4c.MY3jR mY3jR = new pmm4c.MY3jR();
            this.ydGaB1bU = mY3jR;
            S104V s104vSVizei = this.zDWsfFRp.sVizei();
            try {
                this.ceTXybVl = s104vSVizei;
                pmm4c.AAnYcst aAnYcst = this.aNB31q;
                pmm4c.MY3jR mY3jRUYRSwDm = aAnYcst.uYRSwDm();
                try {
                    aAnYcst.m7KrVcu(mY3jR);
                    e0iijGfH(0);
                    this.aNB31q.myMyVU();
                    aAnYcst.m7KrVcu(mY3jRUYRSwDm);
                    Unit unit = Unit.INSTANCE;
                    s104vSVizei.zDWsfFRp();
                } catch (Throwable th2) {
                    aAnYcst.m7KrVcu(mY3jRUYRSwDm);
                    throw th2;
                }
            } catch (Throwable th3) {
                s104vSVizei.zDWsfFRp();
                throw th3;
            }
        }
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void fIz14cTt() {
        iQJlO(-127, null, ECK8f.eszJ2B0a.eszJ2B0a(), null);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public CoroutineContext fk0tr() {
        return this.eLbhX59K.oZ7qYn();
    }

    public final void g6RGH0(int i10, int i11, int i12) {
        S104V s104v = this.ceTXybVl;
        int iMyMyVU = Gyx10a.myMyVU(s104v, i10, i11, i12);
        while (i10 > 0 && i10 != iMyMyVU) {
            if (s104v.d3penA(i10)) {
                this.aNB31q.mK94T();
            }
            i10 = s104v.fIz14cTt(i10);
        }
        asrpyB(i11, iMyMyVU);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public Object gA0EO(XR9Xco xR9Xco) {
        return IMpOqqn.aXYSYCVY(iQPti(), xR9Xco);
    }

    public EY5bX gGesuy64() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void gOqrBax() {
        pIeOLUO0();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0069  */
    public final void gbFHS2() {
        EfnyevO efnyevO;
        boolean z10;
        if (eImdmIyv()) {
            EY5bX eY5bXGGesuy64 = gGesuy64();
            Intrinsics.checkNotNull(eY5bXGGesuy64, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            EfnyevO efnyevO2 = new EfnyevO((JmXmcSi) eY5bXGGesuy64);
            this.fk0tr.oZ7qYn(efnyevO2);
            jAMNa31d(efnyevO2);
            efnyevO2.ceTXybVl(this.wtGiK9b);
            return;
        }
        VX4rr vX4rrANB31q = Gyx10a.aNB31q(this.oyaOvpOs, this.ceTXybVl.n84TFkA9());
        Object objF4bPf = this.ceTXybVl.f4bPf();
        if (Intrinsics.areEqual(objF4bPf, SFMiYa.eszJ2B0a.eszJ2B0a())) {
            EY5bX eY5bXGGesuy65 = gGesuy64();
            Intrinsics.checkNotNull(eY5bXGGesuy65, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            efnyevO = new EfnyevO((JmXmcSi) eY5bXGGesuy65);
            jAMNa31d(efnyevO);
        } else {
            Intrinsics.checkNotNull(objF4bPf, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            efnyevO = (EfnyevO) objF4bPf;
        }
        if (vX4rrANB31q == null) {
            boolean zUTIfLNK0 = efnyevO.uTIfLNK0();
            if (zUTIfLNK0) {
                efnyevO.jdF33N(false);
            }
            z10 = zUTIfLNK0;
        }
        efnyevO.gA0EO(z10);
        this.fk0tr.oZ7qYn(efnyevO);
        efnyevO.ceTXybVl(this.wtGiK9b);
    }

    public final boolean h50zL1N() {
        return this.z3luKc;
    }

    public final int hFmLjv(int i10, int i11, int i12, int i13) {
        int iFIz14cTt = this.ceTXybVl.fIz14cTt(i11);
        while (iFIz14cTt != i12 && !this.ceTXybVl.d3penA(iFIz14cTt)) {
            iFIz14cTt = this.ceTXybVl.fIz14cTt(iFIz14cTt);
        }
        if (this.ceTXybVl.d3penA(iFIz14cTt)) {
            i13 = 0;
        }
        if (iFIz14cTt == i11) {
            return i13;
        }
        int iIH2Sq1o7 = (iH2Sq1o7(iFIz14cTt) - this.ceTXybVl.ydGaB1bU(i11)) + i13;
        loop1: while (i13 < iIH2Sq1o7 && iFIz14cTt != i10) {
            iFIz14cTt++;
            while (iFIz14cTt < i10) {
                int iGA0EO = this.ceTXybVl.gA0EO(iFIz14cTt) + iFIz14cTt;
                if (i10 >= iGA0EO) {
                    i13 += this.ceTXybVl.d3penA(iFIz14cTt) ? 1 : iH2Sq1o7(iFIz14cTt);
                    iFIz14cTt = iGA0EO;
                }
            }
            break loop1;
        }
        return i13;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void hOK23P5() {
        pIeOLUO0();
        pIeOLUO0();
        this.c1pvtY = Gyx10a.yxejkub(this.eImdmIyv.rjljd6i());
        this.sgXstV = null;
    }

    public final void hykDcAq() {
        if (!this.rtsRj) {
            Gyx10a.rtsRj("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.rtsRj = false;
    }

    public final int iH2Sq1o7(int i10) {
        int i11;
        if (i10 >= 0) {
            int[] iArr = this.yxejkub;
            return (iArr == null || (i11 = iArr[i10]) < 0) ? this.ceTXybVl.ydGaB1bU(i10) : i11;
        }
        androidx.collection.IMpOqqn iMpOqqn = this.mTWLV;
        if (iMpOqqn == null || !iMpOqqn.eszJ2B0a(i10)) {
            return 0;
        }
        return iMpOqqn.eLbhX59K(i10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0183  */
    /* JADX WARN: Code duplicated, block: B:74:0x0187  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0195  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0  */
    public final void iQJlO(int i10, Object obj, int i11, Object obj2) {
        int iRotateLeft;
        ECK8f.MY3jR mY3jR;
        boolean z10;
        LzHtV lzHtV;
        boolean z11;
        LzHtV lzHtV2;
        int iAkPTh9t;
        LzHtV lzHtV3;
        Object objEszJ2B0a = obj;
        ksKCnVS();
        int i12 = this.uTIfLNK0;
        if (objEszJ2B0a == null) {
            if (obj2 == null || i10 != 207 || Intrinsics.areEqual(obj2, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                iRotateLeft = i12 ^ Integer.rotateLeft(Integer.rotateLeft(yiLiUsMh(), 3) ^ i10, 3);
            } else {
                this.rrOpSI = i12 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(yiLiUsMh(), 3), 3);
            }
            if (objEszJ2B0a == null) {
                this.uTIfLNK0++;
            }
            mY3jR = ECK8f.eszJ2B0a;
            if (i11 != mY3jR.eszJ2B0a()) {
                z10 = true;
            } else {
                z10 = false;
            }
            lzHtV = null;
            if (eImdmIyv()) {
                this.ceTXybVl.eLbhX59K();
                iAkPTh9t = this.f4bPf.akPTh9t();
                if (z10) {
                    this.f4bPf.kuaYnerb(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
                } else if (obj2 != null) {
                    ArqY6z arqY6z = this.f4bPf;
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                    }
                    arqY6z.fDw2PHn(i10, objEszJ2B0a, obj2);
                } else {
                    ArqY6z arqY6z2 = this.f4bPf;
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                    }
                    arqY6z2.fJF5ikJ(i10, objEszJ2B0a);
                }
                lzHtV3 = this.zPJpxWz;
                if (lzHtV3 != null) {
                    B7egvu b7egvu = new B7egvu(i10, -1, rD35B(iAkPTh9t), -1, 0);
                    lzHtV3.rjljd6i(b7egvu, this.qLLw0g - lzHtV3.ivfTYNl());
                    lzHtV3.oZ7qYn(b7egvu);
                }
                sgCXktTD(z10, null);
                return;
            }
            if (i11 != mY3jR.aXYSYCVY() && this.mK94T) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.zPJpxWz == null) {
                int iUYRSwDm = this.ceTXybVl.uYRSwDm();
                if (z11 && iUYRSwDm == i10 && Intrinsics.areEqual(obj, this.ceTXybVl.yxejkub())) {
                    yRR2N(z10, obj2);
                } else {
                    this.zPJpxWz = new LzHtV(this.ceTXybVl.oZ7qYn(), this.qLLw0g);
                }
            }
            lzHtV2 = this.zPJpxWz;
            if (lzHtV2 != null) {
                B7egvu b7egvuZDWsfFRp = lzHtV2.zDWsfFRp(i10, obj);
                if (!z11 || b7egvuZDWsfFRp == null) {
                    this.ceTXybVl.eLbhX59K();
                    this.m7KrVcu = true;
                    this.sgXstV = null;
                    aB0u11();
                    this.f4bPf.ceTXybVl();
                    int iAkPTh9t2 = this.f4bPf.akPTh9t();
                    if (z10) {
                        this.f4bPf.kuaYnerb(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
                    } else if (obj2 != null) {
                        ArqY6z arqY6z3 = this.f4bPf;
                        if (objEszJ2B0a == null) {
                            objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                        }
                        arqY6z3.fDw2PHn(i10, objEszJ2B0a, obj2);
                    } else {
                        ArqY6z arqY6z4 = this.f4bPf;
                        if (objEszJ2B0a == null) {
                            objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                        }
                        arqY6z4.fJF5ikJ(i10, objEszJ2B0a);
                    }
                    this.fIz14cTt = this.f4bPf.gA0EO(iAkPTh9t2);
                    B7egvu b7egvu2 = new B7egvu(i10, -1, rD35B(iAkPTh9t2), -1, 0);
                    lzHtV2.rjljd6i(b7egvu2, this.qLLw0g - lzHtV2.ivfTYNl());
                    lzHtV2.oZ7qYn(b7egvu2);
                    lzHtV = new LzHtV(new ArrayList(), z10 ? 0 : this.qLLw0g);
                } else {
                    lzHtV2.oZ7qYn(b7egvuZDWsfFRp);
                    int iAXYSYCVY = b7egvuZDWsfFRp.aXYSYCVY();
                    this.qLLw0g = lzHtV2.dUI84(b7egvuZDWsfFRp) + lzHtV2.ivfTYNl();
                    int iUTIfLNK0 = lzHtV2.uTIfLNK0(b7egvuZDWsfFRp);
                    int iEszJ2B0a = iUTIfLNK0 - lzHtV2.eszJ2B0a();
                    lzHtV2.qLLw0g(iUTIfLNK0, lzHtV2.eszJ2B0a());
                    this.aNB31q.c1pvtY(iAXYSYCVY);
                    this.ceTXybVl.sVizei(iAXYSYCVY);
                    if (iEszJ2B0a > 0) {
                        this.aNB31q.n84TFkA9(iEszJ2B0a);
                    }
                    yRR2N(z10, obj2);
                }
            }
            sgCXktTD(z10, lzHtV);
        }
        iRotateLeft = Integer.rotateLeft((objEszJ2B0a instanceof Enum ? ((Enum) objEszJ2B0a).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(yiLiUsMh(), 3), 3);
        this.rrOpSI = iRotateLeft;
        if (objEszJ2B0a == null) {
            this.uTIfLNK0++;
        }
        mY3jR = ECK8f.eszJ2B0a;
        if (i11 != mY3jR.eszJ2B0a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        lzHtV = null;
        if (eImdmIyv()) {
            this.ceTXybVl.eLbhX59K();
            iAkPTh9t = this.f4bPf.akPTh9t();
            if (z10) {
                this.f4bPf.kuaYnerb(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
            } else if (obj2 != null) {
                ArqY6z arqY6z5 = this.f4bPf;
                if (objEszJ2B0a == null) {
                    objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                }
                arqY6z5.fDw2PHn(i10, objEszJ2B0a, obj2);
            } else {
                ArqY6z arqY6z6 = this.f4bPf;
                if (objEszJ2B0a == null) {
                    objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                }
                arqY6z6.fJF5ikJ(i10, objEszJ2B0a);
            }
            lzHtV3 = this.zPJpxWz;
            if (lzHtV3 != null) {
                B7egvu b7egvu3 = new B7egvu(i10, -1, rD35B(iAkPTh9t), -1, 0);
                lzHtV3.rjljd6i(b7egvu3, this.qLLw0g - lzHtV3.ivfTYNl());
                lzHtV3.oZ7qYn(b7egvu3);
            }
            sgCXktTD(z10, null);
            return;
        }
        if (i11 != mY3jR.aXYSYCVY()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (this.zPJpxWz == null) {
            int iUYRSwDm2 = this.ceTXybVl.uYRSwDm();
            if (z11) {
                this.zPJpxWz = new LzHtV(this.ceTXybVl.oZ7qYn(), this.qLLw0g);
            } else {
                this.zPJpxWz = new LzHtV(this.ceTXybVl.oZ7qYn(), this.qLLw0g);
            }
        }
        lzHtV2 = this.zPJpxWz;
        if (lzHtV2 != null) {
            B7egvu b7egvuZDWsfFRp2 = lzHtV2.zDWsfFRp(i10, obj);
            if (z11) {
                this.ceTXybVl.eLbhX59K();
                this.m7KrVcu = true;
                this.sgXstV = null;
                aB0u11();
                this.f4bPf.ceTXybVl();
                int iAkPTh9t3 = this.f4bPf.akPTh9t();
                if (z10) {
                    this.f4bPf.kuaYnerb(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
                } else if (obj2 != null) {
                    ArqY6z arqY6z7 = this.f4bPf;
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                    }
                    arqY6z7.fDw2PHn(i10, objEszJ2B0a, obj2);
                } else {
                    ArqY6z arqY6z8 = this.f4bPf;
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                    }
                    arqY6z8.fJF5ikJ(i10, objEszJ2B0a);
                }
                this.fIz14cTt = this.f4bPf.gA0EO(iAkPTh9t3);
                B7egvu b7egvu4 = new B7egvu(i10, -1, rD35B(iAkPTh9t3), -1, 0);
                lzHtV2.rjljd6i(b7egvu4, this.qLLw0g - lzHtV2.ivfTYNl());
                lzHtV2.oZ7qYn(b7egvu4);
                lzHtV = new LzHtV(new ArrayList(), z10 ? 0 : this.qLLw0g);
            } else {
                this.ceTXybVl.eLbhX59K();
                this.m7KrVcu = true;
                this.sgXstV = null;
                aB0u11();
                this.f4bPf.ceTXybVl();
                int iAkPTh9t4 = this.f4bPf.akPTh9t();
                if (z10) {
                    this.f4bPf.kuaYnerb(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
                } else if (obj2 != null) {
                    ArqY6z arqY6z9 = this.f4bPf;
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                    }
                    arqY6z9.fDw2PHn(i10, objEszJ2B0a, obj2);
                } else {
                    ArqY6z arqY6z10 = this.f4bPf;
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = SFMiYa.eszJ2B0a.eszJ2B0a();
                    }
                    arqY6z10.fJF5ikJ(i10, objEszJ2B0a);
                }
                this.fIz14cTt = this.f4bPf.gA0EO(iAkPTh9t4);
                B7egvu b7egvu5 = new B7egvu(i10, -1, rD35B(iAkPTh9t4), -1, 0);
                lzHtV2.rjljd6i(b7egvu5, this.qLLw0g - lzHtV2.ivfTYNl());
                lzHtV2.oZ7qYn(b7egvu5);
                lzHtV = new LzHtV(new ArrayList(), z10 ? 0 : this.qLLw0g);
            }
        }
        sgCXktTD(z10, lzHtV);
    }

    public final ANa7XE iQPti() {
        ANa7XE aNa7XE = this.sgXstV;
        return aNa7XE != null ? aNa7XE : rCZ0V(this.ceTXybVl.n84TFkA9());
    }

    public final void iqeJCB(int i10, Object obj) {
        iQJlO(i10, obj, ECK8f.eszJ2B0a.eszJ2B0a(), null);
    }

    public final void ixFdeR() {
        boolean z10 = this.z3luKc;
        this.z3luKc = true;
        int iN84TFkA9 = this.ceTXybVl.n84TFkA9();
        int iGA0EO = this.ceTXybVl.gA0EO(iN84TFkA9) + iN84TFkA9;
        int i10 = this.qLLw0g;
        int iYiLiUsMh = yiLiUsMh();
        int i11 = this.q1ORKN;
        int i12 = this.uTIfLNK0;
        VX4rr vX4rrEImdmIyv = Gyx10a.eImdmIyv(this.oyaOvpOs, this.ceTXybVl.qLLw0g(), iGA0EO);
        boolean z11 = false;
        int i13 = iN84TFkA9;
        while (vX4rrEImdmIyv != null) {
            int iAXYSYCVY = vX4rrEImdmIyv.aXYSYCVY();
            Gyx10a.aNB31q(this.oyaOvpOs, iAXYSYCVY);
            if (vX4rrEImdmIyv.zDWsfFRp()) {
                this.ceTXybVl.sVizei(iAXYSYCVY);
                int iQLLw0g = this.ceTXybVl.qLLw0g();
                g6RGH0(i13, iQLLw0g, iN84TFkA9);
                this.qLLw0g = hFmLjv(iAXYSYCVY, iQLLw0g, iN84TFkA9, i10);
                this.uTIfLNK0 = rxiMtKDl(iQLLw0g);
                int iFIz14cTt = this.ceTXybVl.fIz14cTt(iQLLw0g);
                this.rrOpSI = ajI4U(iFIz14cTt, rxiMtKDl(iFIz14cTt), iN84TFkA9, iYiLiUsMh);
                this.sgXstV = null;
                vX4rrEImdmIyv.eLbhX59K().dUI84(this);
                this.sgXstV = null;
                this.ceTXybVl.m7KrVcu(iN84TFkA9);
                i13 = iQLLw0g;
                z11 = true;
            } else {
                this.fk0tr.oZ7qYn(vX4rrEImdmIyv.eLbhX59K());
                vX4rrEImdmIyv.eLbhX59K().eImdmIyv();
                this.fk0tr.dUI84();
            }
            vX4rrEImdmIyv = Gyx10a.eImdmIyv(this.oyaOvpOs, this.ceTXybVl.qLLw0g(), iGA0EO);
        }
        if (z11) {
            g6RGH0(i13, iN84TFkA9, iN84TFkA9);
            this.ceTXybVl.hOK23P5();
            int iIH2Sq1o7 = iH2Sq1o7(iN84TFkA9);
            this.qLLw0g = i10 + iIH2Sq1o7;
            this.q1ORKN = i11 + iIH2Sq1o7;
            this.uTIfLNK0 = i12;
        } else {
            r1Qlf();
        }
        this.rrOpSI = iYiLiUsMh;
        this.z3luKc = z10;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void jAM6dcNA(HTDmd[] hTDmdArr) {
        ANa7XE aNa7XEDSqtT;
        ANa7XE aNa7XEIQPti = iQPti();
        iqeJCB(201, Gyx10a.jdF33N());
        boolean z10 = true;
        boolean z11 = false;
        if (eImdmIyv()) {
            aNa7XEDSqtT = dSqtT(aNa7XEIQPti, IMpOqqn.zDWsfFRp(hTDmdArr, aNa7XEIQPti, null, 4, null));
            this.myMyVU = true;
        } else {
            Object objETQUrp = this.ceTXybVl.eTQUrp(0);
            Intrinsics.checkNotNull(objETQUrp, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            ANa7XE aNa7XE = (ANa7XE) objETQUrp;
            Object objETQUrp2 = this.ceTXybVl.eTQUrp(1);
            Intrinsics.checkNotNull(objETQUrp2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            ANa7XE aNa7XE2 = (ANa7XE) objETQUrp2;
            ANa7XE aNa7XEELbhX59K = IMpOqqn.eLbhX59K(hTDmdArr, aNa7XEIQPti, aNa7XE2);
            if (aXYSYCVY() && !this.mK94T && Intrinsics.areEqual(aNa7XE2, aNa7XEELbhX59K)) {
                k3b39g5();
                aNa7XEDSqtT = aNa7XE;
            } else {
                aNa7XEDSqtT = dSqtT(aNa7XEIQPti, aNa7XEELbhX59K);
                if (!this.mK94T && Intrinsics.areEqual(aNa7XEDSqtT, aNa7XE)) {
                    z10 = false;
                }
                z11 = z10;
            }
        }
        if (z11 && !eImdmIyv()) {
            wzitIAJ8(aNa7XEDSqtT);
        }
        this.eImdmIyv.zPJpxWz(Gyx10a.mTWLV(this.c1pvtY));
        this.c1pvtY = z11;
        this.sgXstV = aNa7XEDSqtT;
        iQJlO(202, Gyx10a.mK94T(), ECK8f.eszJ2B0a.eszJ2B0a(), aNa7XEDSqtT);
    }

    public final void jAMNa31d(Object obj) {
        if (eImdmIyv()) {
            this.f4bPf.iQJlO(obj);
            return;
        }
        if (!this.ceTXybVl.jAM6dcNA()) {
            pmm4c.AAnYcst aAnYcst = this.aNB31q;
            S104V s104v = this.ceTXybVl;
            aAnYcst.eszJ2B0a(s104v.eszJ2B0a(s104v.n84TFkA9()), obj);
            return;
        }
        int iRJCQt16 = this.ceTXybVl.rJCQt16() - 1;
        if (!this.aNB31q.mTWLV()) {
            this.aNB31q.wZvYQ(obj, iRJCQt16);
            return;
        }
        pmm4c.AAnYcst aAnYcst2 = this.aNB31q;
        S104V s104v2 = this.ceTXybVl;
        aAnYcst2.bzHsCEa(obj, s104v2.eszJ2B0a(s104v2.n84TFkA9()), iRJCQt16);
    }

    public final void jNLC3lHE() {
        cn2fu();
        this.rjljd6i.eszJ2B0a();
        this.uYRSwDm.eszJ2B0a();
        this.n84TFkA9.eszJ2B0a();
        this.eImdmIyv.eszJ2B0a();
        this.sMxPLer = null;
        this.sVizei.eszJ2B0a();
        this.rrOpSI = 0;
        this.nyeBEo = 0;
        this.rtsRj = false;
        this.m7KrVcu = false;
        this.mK94T = false;
        this.z3luKc = false;
        this.jAM6dcNA = false;
        this.eTQUrp = -1;
        if (!this.ceTXybVl.rjljd6i()) {
            this.ceTXybVl.zDWsfFRp();
        }
        if (this.f4bPf.wZvYQ()) {
            return;
        }
        rE2D9ww();
    }

    public final boolean jQ1un5PA(androidx.compose.runtime.collection.XbU7b xbU7b) {
        if (!this.osx7Pl0E.eLbhX59K()) {
            Gyx10a.rtsRj("Expected applyChanges() to have been called");
        }
        if (xbU7b.ivfTYNl() <= 0 && this.oyaOvpOs.isEmpty() && !this.jAM6dcNA) {
            return false;
        }
        ax4dV(xbU7b, null);
        return this.osx7Pl0E.zDWsfFRp();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void jdF33N() {
        iQJlO(125, null, ECK8f.eszJ2B0a.aXYSYCVY(), null);
        this.rtsRj = true;
    }

    public final EfnyevO jwHWK() {
        Kb9URZ kb9URZ = this.fk0tr;
        if (this.nyeBEo == 0 && kb9URZ.zDWsfFRp()) {
            return (EfnyevO) kb9URZ.ivfTYNl();
        }
        return null;
    }

    public final void k1RnCK1W(boolean z10) {
        int iHashCode;
        List list;
        int iHashCode2;
        int iDUI84 = this.uYRSwDm.dUI84() - 1;
        if (eImdmIyv()) {
            int iHtsFy = this.f4bPf.htsFy();
            int iGbFHS2 = this.f4bPf.gbFHS2(iHtsFy);
            Object objSupclA = this.f4bPf.supclA(iHtsFy);
            Object objZlPyDfl = this.f4bPf.zlPyDfl(iHtsFy);
            if (objSupclA != null) {
                iHashCode2 = Integer.hashCode(objSupclA instanceof Enum ? ((Enum) objSupclA).ordinal() : objSupclA.hashCode()) ^ Integer.rotateRight(yiLiUsMh(), 3);
            } else if (objZlPyDfl == null || iGbFHS2 != 207 || Intrinsics.areEqual(objZlPyDfl, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                iHashCode2 = Integer.rotateRight(iDUI84 ^ yiLiUsMh(), 3) ^ Integer.hashCode(iGbFHS2);
            } else {
                this.rrOpSI = Integer.rotateRight(Integer.rotateRight(iDUI84 ^ yiLiUsMh(), 3) ^ Integer.hashCode(objZlPyDfl.hashCode()), 3);
            }
            this.rrOpSI = Integer.rotateRight(iHashCode2, 3);
        } else {
            int iN84TFkA9 = this.ceTXybVl.n84TFkA9();
            int iWtGiK9b = this.ceTXybVl.wtGiK9b(iN84TFkA9);
            Object objJdF33N = this.ceTXybVl.jdF33N(iN84TFkA9);
            Object objMK94T = this.ceTXybVl.mK94T(iN84TFkA9);
            if (objJdF33N != null) {
                iHashCode = Integer.hashCode(objJdF33N instanceof Enum ? ((Enum) objJdF33N).ordinal() : objJdF33N.hashCode()) ^ Integer.rotateRight(yiLiUsMh(), 3);
            } else if (objMK94T == null || iWtGiK9b != 207 || Intrinsics.areEqual(objMK94T, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                iHashCode = Integer.rotateRight(iDUI84 ^ yiLiUsMh(), 3) ^ Integer.hashCode(iWtGiK9b);
            } else {
                this.rrOpSI = Integer.rotateRight(Integer.rotateRight(iDUI84 ^ yiLiUsMh(), 3) ^ Integer.hashCode(objMK94T.hashCode()), 3);
            }
            this.rrOpSI = Integer.rotateRight(iHashCode, 3);
        }
        int i10 = this.q1ORKN;
        LzHtV lzHtV = this.zPJpxWz;
        if (lzHtV != null && lzHtV.aXYSYCVY().size() > 0) {
            List listAXYSYCVY = lzHtV.aXYSYCVY();
            List listOsx7Pl0E = lzHtV.osx7Pl0E();
            Set setIvfTYNl = androidx.compose.runtime.snapshots.AAnYcst.ivfTYNl(listOsx7Pl0E);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listOsx7Pl0E.size();
            int size2 = listAXYSYCVY.size();
            int i11 = 0;
            int i12 = 0;
            int iYxejkub = 0;
            while (i11 < size2) {
                B7egvu b7egvu = (B7egvu) listAXYSYCVY.get(i11);
                if (setIvfTYNl.contains(b7egvu)) {
                    list = listAXYSYCVY;
                    if (!linkedHashSet.contains(b7egvu)) {
                        if (i12 < size) {
                            B7egvu b7egvu2 = (B7egvu) listOsx7Pl0E.get(i12);
                            if (b7egvu2 != b7egvu) {
                                int iDUI85 = lzHtV.dUI84(b7egvu2);
                                linkedHashSet.add(b7egvu2);
                                if (iDUI85 != iYxejkub) {
                                    int iYxejkub2 = lzHtV.yxejkub(b7egvu2);
                                    this.aNB31q.sMxPLer(lzHtV.ivfTYNl() + iDUI85, iYxejkub + lzHtV.ivfTYNl(), iYxejkub2);
                                    lzHtV.zPJpxWz(iDUI85, iYxejkub, iYxejkub2);
                                }
                            } else {
                                i11++;
                            }
                            i12++;
                            iYxejkub += lzHtV.yxejkub(b7egvu2);
                            listAXYSYCVY = list;
                            listOsx7Pl0E = listOsx7Pl0E;
                        }
                    }
                    listAXYSYCVY = list;
                } else {
                    this.aNB31q.aNB31q(lzHtV.dUI84(b7egvu) + lzHtV.ivfTYNl(), b7egvu.eLbhX59K());
                    lzHtV.uYRSwDm(b7egvu.aXYSYCVY(), 0);
                    this.aNB31q.c1pvtY(b7egvu.aXYSYCVY());
                    this.ceTXybVl.sVizei(b7egvu.aXYSYCVY());
                    yeAakhkZ();
                    this.ceTXybVl.rrOpSI();
                    list = listAXYSYCVY;
                    Gyx10a.fIz14cTt(this.oyaOvpOs, b7egvu.aXYSYCVY(), b7egvu.aXYSYCVY() + this.ceTXybVl.gA0EO(b7egvu.aXYSYCVY()));
                }
                i11++;
                listAXYSYCVY = list;
            }
            this.aNB31q.rjljd6i();
            if (listAXYSYCVY.size() > 0) {
                this.aNB31q.c1pvtY(this.ceTXybVl.uTIfLNK0());
                this.ceTXybVl.hOK23P5();
            }
        }
        int i13 = this.qLLw0g;
        while (!this.ceTXybVl.egsKh()) {
            int iQLLw0g = this.ceTXybVl.qLLw0g();
            yeAakhkZ();
            this.aNB31q.aNB31q(i13, this.ceTXybVl.rrOpSI());
            Gyx10a.fIz14cTt(this.oyaOvpOs, iQLLw0g, this.ceTXybVl.qLLw0g());
        }
        boolean zEImdmIyv = eImdmIyv();
        if (zEImdmIyv) {
            if (z10) {
                this.sVizei.eLbhX59K();
                i10 = 1;
            }
            this.ceTXybVl.osx7Pl0E();
            int iHtsFy2 = this.f4bPf.htsFy();
            this.f4bPf.hOK23P5();
            if (!this.ceTXybVl.oyaOvpOs()) {
                int iRD35B = rD35B(iHtsFy2);
                this.f4bPf.yiLiUsMh();
                this.f4bPf.myMyVU(true);
                nCkWf(this.fIz14cTt);
                this.m7KrVcu = false;
                if (!this.zDWsfFRp.isEmpty()) {
                    pCNha(iRD35B, 0);
                    tLvuDX9(iRD35B, i10);
                }
            }
        } else {
            if (z10) {
                this.aNB31q.mK94T();
            }
            int iSMxPLer = this.ceTXybVl.sMxPLer();
            if (iSMxPLer > 0) {
                this.aNB31q.gOqrBax(iSMxPLer);
            }
            this.aNB31q.dUI84();
            int iN84TFkA10 = this.ceTXybVl.n84TFkA9();
            if (i10 != iH2Sq1o7(iN84TFkA10)) {
                tLvuDX9(iN84TFkA10, i10);
            }
            if (z10) {
                i10 = 1;
            }
            this.ceTXybVl.dUI84();
            this.aNB31q.rjljd6i();
        }
        pv6OM(i10, zEImdmIyv);
    }

    public final void k3b39g5() {
        this.q1ORKN += this.ceTXybVl.rrOpSI();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    public final Object k85yoboL(EY5bX eY5bX, EY5bX eY5bX2, Integer num, List list, Function0 function0) {
        Object objInvoke;
        boolean z10 = this.z3luKc;
        int i10 = this.qLLw0g;
        try {
            this.z3luKc = true;
            this.qLLw0g = 0;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Pair pair = (Pair) list.get(i11);
                EfnyevO efnyevO = (EfnyevO) pair.component1();
                Object objComponent2 = pair.component2();
                if (objComponent2 != null) {
                    qTUhfZ(efnyevO, objComponent2);
                } else {
                    qTUhfZ(efnyevO, null);
                }
            }
            if (eY5bX == null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = eY5bX.q1ORKN(eY5bX2, num != null ? num.intValue() : -1, function0);
                if (objInvoke == null) {
                    objInvoke = function0.invoke();
                }
            }
            return objInvoke;
        } finally {
            this.z3luKc = z10;
            this.qLLw0g = i10;
        }
    }

    public final void ksKCnVS() {
        if (this.rtsRj) {
            Gyx10a.rtsRj("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    public void kuaYnerb() {
        int iRotateLeft;
        if (this.oyaOvpOs.isEmpty()) {
            k3b39g5();
            return;
        }
        S104V s104v = this.ceTXybVl;
        int iUYRSwDm = s104v.uYRSwDm();
        Object objYxejkub = s104v.yxejkub();
        Object objQ1ORKN = s104v.q1ORKN();
        int i10 = this.uTIfLNK0;
        if (objYxejkub == null) {
            if (objQ1ORKN == null || iUYRSwDm != 207 || Intrinsics.areEqual(objQ1ORKN, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(yiLiUsMh(), 3) ^ iUYRSwDm, 3) ^ i10;
            } else {
                this.rrOpSI = Integer.rotateLeft(objQ1ORKN.hashCode() ^ Integer.rotateLeft(yiLiUsMh(), 3), 3) ^ i10;
            }
            yRR2N(s104v.ceTXybVl(), null);
            ixFdeR();
            s104v.dUI84();
            if (objYxejkub != null) {
                if (objYxejkub instanceof Enum) {
                    this.rrOpSI = Integer.rotateRight(Integer.hashCode(((Enum) objYxejkub).ordinal()) ^ Integer.rotateRight(yiLiUsMh(), 3), 3);
                } else {
                    this.rrOpSI = Integer.rotateRight(Integer.hashCode(objYxejkub.hashCode()) ^ Integer.rotateRight(yiLiUsMh(), 3), 3);
                }
            }
            if (objQ1ORKN != null || iUYRSwDm != 207 || Intrinsics.areEqual(objQ1ORKN, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                this.rrOpSI = Integer.rotateRight(Integer.rotateRight(yiLiUsMh() ^ i10, 3) ^ Integer.hashCode(iUYRSwDm), 3);
            } else {
                this.rrOpSI = Integer.rotateRight(Integer.hashCode(objQ1ORKN.hashCode()) ^ Integer.rotateRight(yiLiUsMh() ^ i10, 3), 3);
                return;
            }
        }
        iRotateLeft = Integer.rotateLeft((objYxejkub instanceof Enum ? ((Enum) objYxejkub).ordinal() : objYxejkub.hashCode()) ^ Integer.rotateLeft(yiLiUsMh(), 3), 3);
        this.rrOpSI = iRotateLeft;
        yRR2N(s104v.ceTXybVl(), null);
        ixFdeR();
        s104v.dUI84();
        if (objYxejkub != null) {
            if (objQ1ORKN != null) {
            }
            this.rrOpSI = Integer.rotateRight(Integer.rotateRight(yiLiUsMh() ^ i10, 3) ^ Integer.hashCode(iUYRSwDm), 3);
        } else if (objYxejkub instanceof Enum) {
            this.rrOpSI = Integer.rotateRight(Integer.hashCode(((Enum) objYxejkub).ordinal()) ^ Integer.rotateRight(yiLiUsMh(), 3), 3);
        } else {
            this.rrOpSI = Integer.rotateRight(Integer.hashCode(objYxejkub.hashCode()) ^ Integer.rotateRight(yiLiUsMh(), 3), 3);
        }
    }

    public final void leZeY() {
        this.uTIfLNK0 = 0;
        this.ceTXybVl = this.zDWsfFRp.sVizei();
        pe41HzYS(100);
        this.eLbhX59K.mTWLV();
        this.bsO5Vo = this.eLbhX59K.osx7Pl0E();
        this.eImdmIyv.zPJpxWz(Gyx10a.mTWLV(this.c1pvtY));
        this.c1pvtY = mTWLV(this.bsO5Vo);
        this.sgXstV = null;
        if (!this.rJCQt16) {
            this.rJCQt16 = this.eLbhX59K.zDWsfFRp();
        }
        if (!this.jdF33N) {
            this.jdF33N = this.eLbhX59K.ivfTYNl();
        }
        Set set = (Set) IMpOqqn.aXYSYCVY(this.bsO5Vo, ejcerpj.LNd998w.eszJ2B0a());
        if (set != null) {
            set.add(this.zDWsfFRp);
            this.eLbhX59K.uTIfLNK0(set);
        }
        pe41HzYS(this.eLbhX59K.dUI84());
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void m7KrVcu(HTDmd hTDmd) {
        JmDWKvbs jmDWKvbs;
        ANa7XE aNa7XEIQPti = iQPti();
        iqeJCB(201, Gyx10a.jdF33N());
        Object objSgXstV = sgXstV();
        if (Intrinsics.areEqual(objSgXstV, SFMiYa.eszJ2B0a.eszJ2B0a())) {
            jmDWKvbs = null;
        } else {
            Intrinsics.checkNotNull(objSgXstV, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            jmDWKvbs = (JmDWKvbs) objSgXstV;
        }
        XR9Xco xR9XcoAXYSYCVY = hTDmd.aXYSYCVY();
        Intrinsics.checkNotNull(xR9XcoAXYSYCVY, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Intrinsics.checkNotNull(hTDmd, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        JmDWKvbs jmDWKvbsAXYSYCVY = xR9XcoAXYSYCVY.aXYSYCVY(hTDmd, jmDWKvbs);
        boolean zAreEqual = Intrinsics.areEqual(jmDWKvbsAXYSYCVY, jmDWKvbs);
        if (!zAreEqual) {
            z3luKc(jmDWKvbsAXYSYCVY);
        }
        boolean z10 = true;
        boolean z11 = false;
        if (eImdmIyv()) {
            if (hTDmd.eszJ2B0a() || !IMpOqqn.eszJ2B0a(aNa7XEIQPti, xR9XcoAXYSYCVY)) {
                aNa7XEIQPti = aNa7XEIQPti.zDWsfFRp(xR9XcoAXYSYCVY, jmDWKvbsAXYSYCVY);
            }
            this.myMyVU = true;
        } else {
            S104V s104v = this.ceTXybVl;
            Object objMK94T = s104v.mK94T(s104v.qLLw0g());
            Intrinsics.checkNotNull(objMK94T, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            ANa7XE aNa7XE = (ANa7XE) objMK94T;
            aNa7XEIQPti = (!(aXYSYCVY() && zAreEqual) && (hTDmd.eszJ2B0a() || !IMpOqqn.eszJ2B0a(aNa7XEIQPti, xR9XcoAXYSYCVY))) ? aNa7XEIQPti.zDWsfFRp(xR9XcoAXYSYCVY, jmDWKvbsAXYSYCVY) : aNa7XE;
            if (!this.mK94T && aNa7XE == aNa7XEIQPti) {
                z10 = false;
            }
            z11 = z10;
        }
        if (z11 && !eImdmIyv()) {
            wzitIAJ8(aNa7XEIQPti);
        }
        this.eImdmIyv.zPJpxWz(Gyx10a.mTWLV(this.c1pvtY));
        this.c1pvtY = z11;
        this.sgXstV = aNa7XEIQPti;
        iQJlO(202, Gyx10a.mK94T(), ECK8f.eszJ2B0a.eszJ2B0a(), aNa7XEIQPti);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public SFMiYa mK94T(int i10) {
        rJCQt16(i10);
        gbFHS2();
        return this;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean mTWLV(Object obj) {
        if (Intrinsics.areEqual(xAepMXB(), obj)) {
            return false;
        }
        jAMNa31d(obj);
        return true;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void myMyVU(int i10) {
        iQJlO(i10, null, ECK8f.eszJ2B0a.eszJ2B0a(), null);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean n84TFkA9(int i10) {
        Object objXAepMXB = xAepMXB();
        if ((objXAepMXB instanceof Integer) && i10 == ((Number) objXAepMXB).intValue()) {
            return false;
        }
        jAMNa31d(Integer.valueOf(i10));
        return true;
    }

    public final void nCkWf(androidx.compose.runtime.LNd998w lNd998w) {
        if (this.sVizei.ivfTYNl()) {
            this.aNB31q.rtsRj(lNd998w, this.d3penA);
        } else {
            this.aNB31q.oyaOvpOs(lNd998w, this.d3penA, this.sVizei);
            this.sVizei = new pmm4c.RFQ3AA8();
        }
    }

    public final void nZaGFW() {
        this.aNB31q.uTIfLNK0();
        if (!this.rjljd6i.eLbhX59K()) {
            Gyx10a.rtsRj("Start/end imbalance");
        }
        cn2fu();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public OTtpwH nyeBEo() {
        androidx.compose.runtime.LNd998w lNd998wEszJ2B0a;
        Function1 function1OZ7qYn;
        EfnyevO efnyevO = null;
        EfnyevO efnyevO2 = this.fk0tr.zDWsfFRp() ? (EfnyevO) this.fk0tr.dUI84() : null;
        if (efnyevO2 != null) {
            efnyevO2.gA0EO(false);
        }
        if (efnyevO2 != null && (function1OZ7qYn = efnyevO2.oZ7qYn(this.wtGiK9b)) != null) {
            this.aNB31q.osx7Pl0E(function1OZ7qYn, gGesuy64());
        }
        if (efnyevO2 != null && !efnyevO2.mTWLV() && (efnyevO2.rJCQt16() || this.rJCQt16)) {
            if (efnyevO2.rjljd6i() == null) {
                if (eImdmIyv()) {
                    ArqY6z arqY6z = this.f4bPf;
                    lNd998wEszJ2B0a = arqY6z.gA0EO(arqY6z.htsFy());
                } else {
                    S104V s104v = this.ceTXybVl;
                    lNd998wEszJ2B0a = s104v.eszJ2B0a(s104v.n84TFkA9());
                }
                efnyevO2.eTQUrp(lNd998wEszJ2B0a);
            }
            efnyevO2.wtGiK9b(false);
            efnyevO = efnyevO2;
        }
        k1RnCK1W(false);
        return efnyevO;
    }

    public final S104V o2Yc6s8() {
        return this.ceTXybVl;
    }

    public final boolean oG3PNj() {
        return this.nyeBEo > 0;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void oZ7qYn(Function0 function0) {
        this.aNB31q.hOK23P5(function0);
    }

    public void oZuW0(List list) {
        try {
            bJd1xA(list);
            cn2fu();
        } catch (Throwable th2) {
            jNLC3lHE();
            throw th2;
        }
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void osx7Pl0E() {
        pIeOLUO0();
        pIeOLUO0();
        this.c1pvtY = Gyx10a.yxejkub(this.eImdmIyv.rjljd6i());
        this.sgXstV = null;
    }

    public final void owktvLvb(Object obj) {
        xAepMXB();
        jAMNa31d(obj);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean oyaOvpOs(float f10) {
        Object objXAepMXB = xAepMXB();
        if ((objXAepMXB instanceof Float) && f10 == ((Number) objXAepMXB).floatValue()) {
            return false;
        }
        jAMNa31d(Float.valueOf(f10));
        return true;
    }

    public final void pCNha(int i10, int i11) {
        if (iH2Sq1o7(i10) != i11) {
            if (i10 < 0) {
                androidx.collection.IMpOqqn iMpOqqn = this.mTWLV;
                if (iMpOqqn == null) {
                    iMpOqqn = new androidx.collection.IMpOqqn(0, 1, null);
                    this.mTWLV = iMpOqqn;
                }
                iMpOqqn.rJCQt16(i10, i11);
                return;
            }
            int[] iArr = this.yxejkub;
            if (iArr == null) {
                int[] iArr2 = new int[this.ceTXybVl.c1pvtY()];
                ArraysKt.fill$default(iArr2, -1, 0, 0, 6, (Object) null);
                this.yxejkub = iArr2;
                iArr = iArr2;
            }
            iArr[i10] = i11;
        }
    }

    public final void pGHyP() {
        this.fk0tr.eszJ2B0a();
        this.oyaOvpOs.clear();
        this.osx7Pl0E.eszJ2B0a();
        this.sMxPLer = null;
    }

    public final void pIeOLUO0() {
        k1RnCK1W(false);
    }

    public final void pe41HzYS(int i10) {
        iQJlO(i10, null, ECK8f.eszJ2B0a.eszJ2B0a(), null);
    }

    public final Object pfHToxF(S104V s104v) {
        return s104v.myMyVU(s104v.n84TFkA9());
    }

    public final void pv6OM(int i10, boolean z10) {
        LzHtV lzHtV = (LzHtV) this.rjljd6i.dUI84();
        if (lzHtV != null && !z10) {
            lzHtV.q1ORKN(lzHtV.eszJ2B0a() + 1);
        }
        this.zPJpxWz = lzHtV;
        this.qLLw0g = this.uYRSwDm.rjljd6i() + i10;
        this.uTIfLNK0 = this.uYRSwDm.rjljd6i();
        this.q1ORKN = this.uYRSwDm.rjljd6i() + i10;
    }

    public final void pwNLHN6(PNhZ1c pNhZ1c, ANa7XE aNa7XE, Object obj, boolean z10) {
        sVizei(126665345, pNhZ1c);
        owktvLvb(obj);
        int iYiLiUsMh = yiLiUsMh();
        try {
            this.rrOpSI = 126665345;
            boolean z11 = false;
            if (eImdmIyv()) {
                ArqY6z.ax4dV(this.f4bPf, 0, 1, null);
            }
            if (!eImdmIyv() && !Intrinsics.areEqual(this.ceTXybVl.q1ORKN(), aNa7XE)) {
                z11 = true;
            }
            if (z11) {
                wzitIAJ8(aNa7XE);
            }
            iQJlO(202, Gyx10a.mK94T(), ECK8f.eszJ2B0a.eszJ2B0a(), aNa7XE);
            this.sgXstV = null;
            if (!eImdmIyv() || z10) {
                boolean z12 = this.c1pvtY;
                this.c1pvtY = z11;
                androidx.compose.runtime.RFQ3AA8.zDWsfFRp(this, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(316014703, true, new XbU7b(pNhZ1c, obj)));
                this.c1pvtY = z12;
            } else {
                this.myMyVU = true;
                ArqY6z arqY6z = this.f4bPf;
                this.eLbhX59K.zPJpxWz(new ROakya(pNhZ1c, obj, gGesuy64(), this.d3penA, arqY6z.gA0EO(arqY6z.oG3PNj(arqY6z.htsFy())), CollectionsKt.emptyList(), iQPti()));
            }
        } finally {
            pIeOLUO0();
            this.sgXstV = null;
            this.rrOpSI = iYiLiUsMh;
            gOqrBax();
        }
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean q1ORKN() {
        EfnyevO efnyevOJwHWK;
        return !aXYSYCVY() || this.c1pvtY || ((efnyevOJwHWK = jwHWK()) != null && efnyevOJwHWK.q1ORKN());
    }

    public final void qCP0O() {
        this.yxejkub = null;
        this.mTWLV = null;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void qLLw0g() {
        if (!(this.q1ORKN == 0)) {
            Gyx10a.rtsRj("No nodes can be emitted before calling skipAndEndGroup");
        }
        EfnyevO efnyevOJwHWK = jwHWK();
        if (efnyevOJwHWK != null) {
            efnyevOJwHWK.mK94T();
        }
        if (this.oyaOvpOs.isEmpty()) {
            r1Qlf();
        } else {
            ixFdeR();
        }
    }

    public final boolean qTUhfZ(EfnyevO efnyevO, Object obj) {
        androidx.compose.runtime.LNd998w lNd998wRjljd6i = efnyevO.rjljd6i();
        if (lNd998wRjljd6i == null) {
            return false;
        }
        int iZDWsfFRp = lNd998wRjljd6i.zDWsfFRp(this.ceTXybVl.eImdmIyv());
        if (!this.z3luKc || iZDWsfFRp < this.ceTXybVl.qLLw0g()) {
            return false;
        }
        Gyx10a.z3luKc(this.oyaOvpOs, iZDWsfFRp, efnyevO, obj);
        return true;
    }

    public final void r1Qlf() {
        this.q1ORKN = this.ceTXybVl.bsO5Vo();
        this.ceTXybVl.hOK23P5();
    }

    public final pmm4c.MY3jR r5PETn() {
        return this.ydGaB1bU;
    }

    public final ANa7XE rCZ0V(int i10) {
        ANa7XE aNa7XE;
        if (eImdmIyv() && this.myMyVU) {
            int iHtsFy = this.f4bPf.htsFy();
            while (iHtsFy > 0) {
                if (this.f4bPf.gbFHS2(iHtsFy) == 202 && Intrinsics.areEqual(this.f4bPf.supclA(iHtsFy), Gyx10a.mK94T())) {
                    Object objZlPyDfl = this.f4bPf.zlPyDfl(iHtsFy);
                    Intrinsics.checkNotNull(objZlPyDfl, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    ANa7XE aNa7XE2 = (ANa7XE) objZlPyDfl;
                    this.sgXstV = aNa7XE2;
                    return aNa7XE2;
                }
                iHtsFy = this.f4bPf.oG3PNj(iHtsFy);
            }
        }
        if (this.ceTXybVl.c1pvtY() > 0) {
            while (i10 > 0) {
                if (this.ceTXybVl.wtGiK9b(i10) == 202 && Intrinsics.areEqual(this.ceTXybVl.jdF33N(i10), Gyx10a.mK94T())) {
                    androidx.compose.runtime.collection.MY3jR mY3jR = this.sMxPLer;
                    if (mY3jR == null || (aNa7XE = (ANa7XE) mY3jR.eszJ2B0a(i10)) == null) {
                        Object objMK94T = this.ceTXybVl.mK94T(i10);
                        Intrinsics.checkNotNull(objMK94T, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        aNa7XE = (ANa7XE) objMK94T;
                    }
                    this.sgXstV = aNa7XE;
                    return aNa7XE;
                }
                i10 = this.ceTXybVl.fIz14cTt(i10);
            }
        }
        ANa7XE aNa7XE3 = this.bsO5Vo;
        this.sgXstV = aNa7XE3;
        return aNa7XE3;
    }

    public final int rD35B(int i10) {
        return (-2) - i10;
    }

    public final void rE2D9ww() {
        Xad7syi xad7syi = new Xad7syi();
        if (this.jdF33N) {
            xad7syi.c1pvtY();
        }
        if (this.eLbhX59K.eLbhX59K()) {
            xad7syi.sMxPLer();
        }
        this.d3penA = xad7syi;
        ArqY6z arqY6zHOK23P5 = xad7syi.hOK23P5();
        arqY6zHOK23P5.myMyVU(true);
        this.f4bPf = arqY6zHOK23P5;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void rJCQt16(int i10) {
        if (this.zPJpxWz != null) {
            iQJlO(i10, null, ECK8f.eszJ2B0a.eszJ2B0a(), null);
            return;
        }
        ksKCnVS();
        this.rrOpSI = this.uTIfLNK0 ^ Integer.rotateLeft(Integer.rotateLeft(yiLiUsMh(), 3) ^ i10, 3);
        this.uTIfLNK0++;
        S104V s104v = this.ceTXybVl;
        if (eImdmIyv()) {
            s104v.eLbhX59K();
            this.f4bPf.fJF5ikJ(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
            sgCXktTD(false, null);
            return;
        }
        if (s104v.uYRSwDm() == i10 && !s104v.rtsRj()) {
            s104v.yiLiUsMh();
            sgCXktTD(false, null);
            return;
        }
        if (!s104v.egsKh()) {
            int i11 = this.qLLw0g;
            int iQLLw0g = s104v.qLLw0g();
            yeAakhkZ();
            this.aNB31q.aNB31q(i11, s104v.rrOpSI());
            Gyx10a.fIz14cTt(this.oyaOvpOs, iQLLw0g, s104v.qLLw0g());
        }
        s104v.eLbhX59K();
        this.m7KrVcu = true;
        this.sgXstV = null;
        aB0u11();
        ArqY6z arqY6z = this.f4bPf;
        arqY6z.ceTXybVl();
        int iAkPTh9t = arqY6z.akPTh9t();
        arqY6z.fJF5ikJ(i10, SFMiYa.eszJ2B0a.eszJ2B0a());
        this.fIz14cTt = arqY6z.gA0EO(iAkPTh9t);
        sgCXktTD(false, null);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void rjljd6i() {
        iQJlO(125, null, ECK8f.eszJ2B0a.eLbhX59K(), null);
        this.rtsRj = true;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void rrOpSI(Function0 function0) {
        hykDcAq();
        if (!eImdmIyv()) {
            Gyx10a.rtsRj("createNode() can only be called when inserting");
        }
        int iIvfTYNl = this.uYRSwDm.ivfTYNl();
        ArqY6z arqY6z = this.f4bPf;
        androidx.compose.runtime.LNd998w lNd998wGA0EO = arqY6z.gA0EO(arqY6z.htsFy());
        this.q1ORKN++;
        this.sVizei.aXYSYCVY(function0, iIvfTYNl, lNd998wGA0EO);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean rtsRj(boolean z10) {
        Object objXAepMXB = xAepMXB();
        if ((objXAepMXB instanceof Boolean) && z10 == ((Boolean) objXAepMXB).booleanValue()) {
            return false;
        }
        jAMNa31d(Boolean.valueOf(z10));
        return true;
    }

    public final int rxiMtKDl(int i10) {
        int iFIz14cTt = this.ceTXybVl.fIz14cTt(i10) + 1;
        int i11 = 0;
        while (iFIz14cTt < i10) {
            if (!this.ceTXybVl.z3luKc(iFIz14cTt)) {
                i11++;
            }
            iFIz14cTt += this.ceTXybVl.gA0EO(iFIz14cTt);
        }
        return i11;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public boolean sMxPLer(char c10) {
        Object objXAepMXB = xAepMXB();
        if ((objXAepMXB instanceof Character) && c10 == ((Character) objXAepMXB).charValue()) {
            return false;
        }
        jAMNa31d(Character.valueOf(c10));
        return true;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void sVizei(int i10, Object obj) {
        iQJlO(i10, obj, ECK8f.eszJ2B0a.eszJ2B0a(), null);
    }

    public final void sgCXktTD(boolean z10, LzHtV lzHtV) {
        this.rjljd6i.oZ7qYn(this.zPJpxWz);
        this.zPJpxWz = lzHtV;
        this.uYRSwDm.zPJpxWz(this.q1ORKN);
        this.uYRSwDm.zPJpxWz(this.uTIfLNK0);
        this.uYRSwDm.zPJpxWz(this.qLLw0g);
        if (z10) {
            this.qLLw0g = 0;
        }
        this.q1ORKN = 0;
        this.uTIfLNK0 = 0;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public Object sgXstV() {
        return tV9jQB5();
    }

    public final void supclA() {
        this.sMxPLer = null;
    }

    public final Object sxIF4R1(S104V s104v, int i10) {
        return s104v.myMyVU(i10);
    }

    public final void tF6en9aP() {
        this.eTQUrp = 100;
        this.mK94T = true;
    }

    public final void tLvuDX9(int i10, int i11) {
        int iIH2Sq1o7 = iH2Sq1o7(i10);
        if (iIH2Sq1o7 != i11) {
            int i12 = i11 - iIH2Sq1o7;
            int iAXYSYCVY = this.rjljd6i.aXYSYCVY() - 1;
            while (i10 != -1) {
                int iIH2Sq1o8 = iH2Sq1o7(i10) + i12;
                pCNha(i10, iIH2Sq1o8);
                for (int i13 = iAXYSYCVY; -1 < i13; i13--) {
                    LzHtV lzHtV = (LzHtV) this.rjljd6i.osx7Pl0E(i13);
                    if (lzHtV != null && lzHtV.uYRSwDm(i10, iIH2Sq1o8)) {
                        iAXYSYCVY = i13 - 1;
                        break;
                    }
                }
                if (i10 < 0) {
                    i10 = this.ceTXybVl.n84TFkA9();
                } else if (this.ceTXybVl.d3penA(i10)) {
                    return;
                } else {
                    i10 = this.ceTXybVl.fIz14cTt(i10);
                }
            }
        }
    }

    public final Object tV9jQB5() {
        if (eImdmIyv()) {
            ksKCnVS();
            return SFMiYa.eszJ2B0a.eszJ2B0a();
        }
        Object objF4bPf = this.ceTXybVl.f4bPf();
        if (!this.mK94T || (objF4bPf instanceof Sk4GIh)) {
            return objF4bPf instanceof IGWlX ? ((IGWlX) objF4bPf).aXYSYCVY() : objF4bPf;
        }
        return SFMiYa.eszJ2B0a.eszJ2B0a();
    }

    public final void u4hrVG5i() {
        pIeOLUO0();
        this.eLbhX59K.aXYSYCVY();
        pIeOLUO0();
        this.aNB31q.zPJpxWz();
        nZaGFW();
        this.ceTXybVl.zDWsfFRp();
        this.jAM6dcNA = false;
        this.c1pvtY = Gyx10a.yxejkub(this.eImdmIyv.rjljd6i());
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void uTIfLNK0(GJpNs6 gJpNs6) {
        EfnyevO efnyevO = gJpNs6 instanceof EfnyevO ? (EfnyevO) gJpNs6 : null;
        if (efnyevO == null) {
            return;
        }
        efnyevO.egsKh(true);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void uYRSwDm() {
        pIeOLUO0();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public Object wtGiK9b(Object obj, Object obj2) {
        Object objWtGiK9b = Gyx10a.wtGiK9b(this.ceTXybVl.yxejkub(), obj, obj2);
        return objWtGiK9b == null ? new DrXCNOo9(obj, obj2) : objWtGiK9b;
    }

    public final void wzitIAJ8(ANa7XE aNa7XE) {
        androidx.compose.runtime.collection.MY3jR mY3jR = this.sMxPLer;
        if (mY3jR == null) {
            mY3jR = new androidx.compose.runtime.collection.MY3jR(0, 1, null);
            this.sMxPLer = mY3jR;
        }
        mY3jR.aXYSYCVY(this.ceTXybVl.qLLw0g(), aNa7XE);
    }

    public final Object xAepMXB() {
        if (eImdmIyv()) {
            ksKCnVS();
            return SFMiYa.eszJ2B0a.eszJ2B0a();
        }
        Object objF4bPf = this.ceTXybVl.f4bPf();
        return (!this.mK94T || (objF4bPf instanceof Sk4GIh)) ? objF4bPf : SFMiYa.eszJ2B0a.eszJ2B0a();
    }

    public final void xtDvlagA(S104V s104v) {
        this.ceTXybVl = s104v;
    }

    public final void yRR2N(boolean z10, Object obj) {
        if (z10) {
            this.ceTXybVl.gOqrBax();
            return;
        }
        if (obj != null && this.ceTXybVl.q1ORKN() != obj) {
            this.aNB31q.jNLC3lHE(obj);
        }
        this.ceTXybVl.yiLiUsMh();
    }

    public final void yRhi0ouT() {
        Gyx10a.sVizei(this.f4bPf.wZvYQ());
        rE2D9ww();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public ejcerpj.MY3jR ydGaB1bU() {
        return this.zDWsfFRp;
    }

    public final void yeAakhkZ() {
        e0iijGfH(this.ceTXybVl.qLLw0g());
        this.aNB31q.ydGaB1bU();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public int yiLiUsMh() {
        return this.rrOpSI;
    }

    @Override // androidx.compose.runtime.SFMiYa
    public O5Z56VT6 yxejkub() {
        iqeJCB(206, Gyx10a.fk0tr());
        if (eImdmIyv()) {
            ArqY6z.ax4dV(this.f4bPf, 0, 1, null);
        }
        Object objXAepMXB = xAepMXB();
        MY3jR mY3jR = objXAepMXB instanceof MY3jR ? (MY3jR) objXAepMXB : null;
        if (mY3jR == null) {
            int iYiLiUsMh = yiLiUsMh();
            boolean z10 = this.rJCQt16;
            boolean z11 = this.jdF33N;
            EY5bX eY5bXGGesuy64 = gGesuy64();
            JmXmcSi jmXmcSi = eY5bXGGesuy64 instanceof JmXmcSi ? (JmXmcSi) eY5bXGGesuy64 : null;
            mY3jR = new MY3jR(new AAnYcst(iYiLiUsMh, z10, z11, jmXmcSi != null ? jmXmcSi.gA0EO() : null));
            jAMNa31d(mY3jR);
        }
        mY3jR.eszJ2B0a().sMxPLer(iQPti());
        pIeOLUO0();
        return mY3jR.eszJ2B0a();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void z3luKc(Object obj) {
        eS7gMnr(obj);
    }

    @Override // androidx.compose.runtime.SFMiYa
    public RkdvoZ zDWsfFRp() {
        return iQPti();
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void zPJpxWz(int i10, Object obj) {
        if (!eImdmIyv() && this.ceTXybVl.uYRSwDm() == i10 && !Intrinsics.areEqual(this.ceTXybVl.q1ORKN(), obj) && this.eTQUrp < 0) {
            this.eTQUrp = this.ceTXybVl.qLLw0g();
            this.mK94T = true;
        }
        iQJlO(i10, null, ECK8f.eszJ2B0a.eszJ2B0a(), obj);
    }

    public final void zgyCN88q() {
        Object objEszJ2B0a = Uax1Qkb.eszJ2B0a.eszJ2B0a("Compose:Composer.dispose");
        try {
            this.eLbhX59K.rJCQt16(this);
            pGHyP();
            eTQUrp().clear();
            this.egsKh = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            Uax1Qkb.eszJ2B0a.aXYSYCVY(objEszJ2B0a);
        }
    }

    @Override // androidx.compose.runtime.SFMiYa
    public void ivfTYNl() {
        hykDcAq();
        if (eImdmIyv()) {
            Gyx10a.rtsRj(gVZkz.lmrIojykkjJ);
        }
        Object objPfHToxF = pfHToxF(this.ceTXybVl);
        this.aNB31q.bsO5Vo(objPfHToxF);
        if (this.mK94T && (objPfHToxF instanceof Bv3FS)) {
            this.aNB31q.akPTh9t(objPfHToxF);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Sk4GIh {
        public final AAnYcst njNibPNp;

        public MY3jR(AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        public final AAnYcst eszJ2B0a() {
            return this.njNibPNp;
        }

        @Override // androidx.compose.runtime.B7jyquGm
        public void onAbandoned() {
            this.njNibPNp.rtsRj();
        }

        @Override // androidx.compose.runtime.B7jyquGm
        public void onForgotten() {
            this.njNibPNp.rtsRj();
        }

        @Override // androidx.compose.runtime.B7jyquGm
        public void onRemembered() {
        }
    }
}
