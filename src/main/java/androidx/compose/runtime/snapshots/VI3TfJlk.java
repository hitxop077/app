package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.XHtY1tQ;
import androidx.compose.runtime.XVd5q;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static final IMpOqqn dUI84;
    public static int ivfTYNl;
    public static List oZ7qYn;
    public static final VVpVRy osx7Pl0E;
    public static androidx.compose.runtime.W7Cnq5 q1ORKN;
    public static final Lx1jI qLLw0g;
    public static List rjljd6i;
    public static SFMiYa zDWsfFRp;
    public static final AtomicReference zPJpxWz;
    public static final Function1 eszJ2B0a = AAnYcst.INSTANCE;
    public static final XVd5q aXYSYCVY = new XVd5q();
    public static final Object eLbhX59K = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SFMiYa) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ Function1<Object, Unit> $parentObserver;
        final /* synthetic */ Function1<Object, Unit> $writeObserver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function1<Object, Unit> function1, Function1<Object, Unit> function2) {
            super(1);
            this.$writeObserver = function1;
            this.$parentObserver = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m187invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m187invoke(Object obj) {
            this.$writeObserver.invoke(obj);
            this.$parentObserver.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SFMiYa) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Function1<SFMiYa, Lx1jI> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function1<? super SFMiYa, Lx1jI> function1) {
            super(1);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Lx1jI invoke(SFMiYa sFMiYa) {
            Lx1jI lx1jIInvoke = this.$block.invoke(sFMiYa);
            synchronized (VI3TfJlk.ceTXybVl()) {
                VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.nyeBEo(lx1jIInvoke.osx7Pl0E());
                Unit unit = Unit.INSTANCE;
            }
            return lx1jIInvoke;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Function1<Object, Unit> $parentObserver;
        final /* synthetic */ Function1<Object, Unit> $readObserver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Function1<Object, Unit> function1, Function1<Object, Unit> function2) {
            super(1);
            this.$readObserver = function1;
            this.$parentObserver = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m188invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m188invoke(Object obj) {
            this.$readObserver.invoke(obj);
            this.$parentObserver.invoke(obj);
        }
    }

    static {
        SFMiYa.MY3jR mY3jR = SFMiYa.xINpNt2d;
        zDWsfFRp = mY3jR.eszJ2B0a();
        ivfTYNl = 2;
        osx7Pl0E = new VVpVRy();
        dUI84 = new IMpOqqn();
        oZ7qYn = CollectionsKt.emptyList();
        rjljd6i = CollectionsKt.emptyList();
        int i10 = ivfTYNl;
        ivfTYNl = i10 + 1;
        androidx.compose.runtime.snapshots.MY3jR mY3jR2 = new androidx.compose.runtime.snapshots.MY3jR(i10, mY3jR.eszJ2B0a());
        zDWsfFRp = zDWsfFRp.nyeBEo(mY3jR2.osx7Pl0E());
        AtomicReference atomicReference = new AtomicReference(mY3jR2);
        zPJpxWz = atomicReference;
        qLLw0g = (Lx1jI) atomicReference.get();
        q1ORKN = new androidx.compose.runtime.W7Cnq5(0);
    }

    public static final AfGFIA aNB31q(AfGFIA afGFIA, EY5bX eY5bX, Lx1jI lx1jI) {
        AfGFIA afGFIAFIz14cTt;
        synchronized (ceTXybVl()) {
            afGFIAFIz14cTt = fIz14cTt(afGFIA, eY5bX, lx1jI);
        }
        return afGFIAFIz14cTt;
    }

    public static final Object akPTh9t(Lx1jI lx1jI, Function1 function1) {
        Object objInvoke = function1.invoke(zDWsfFRp.mTWLV(lx1jI.osx7Pl0E()));
        synchronized (ceTXybVl()) {
            int i10 = ivfTYNl;
            ivfTYNl = i10 + 1;
            zDWsfFRp = zDWsfFRp.mTWLV(lx1jI.osx7Pl0E());
            zPJpxWz.set(new androidx.compose.runtime.snapshots.MY3jR(i10, zDWsfFRp));
            lx1jI.zDWsfFRp();
            zDWsfFRp = zDWsfFRp.nyeBEo(i10);
            Unit unit = Unit.INSTANCE;
        }
        return objInvoke;
    }

    public static final boolean baBvqf(AfGFIA afGFIA, int i10, SFMiYa sFMiYa) {
        return pXVfQS(i10, afGFIA.osx7Pl0E(), sFMiYa);
    }

    public static final AfGFIA bzHsCEa(AfGFIA afGFIA, int i10, SFMiYa sFMiYa) {
        AfGFIA afGFIA2 = null;
        while (afGFIA != null) {
            if (baBvqf(afGFIA, i10, sFMiYa) && (afGFIA2 == null || afGFIA2.osx7Pl0E() < afGFIA.osx7Pl0E())) {
                afGFIA2 = afGFIA;
            }
            afGFIA = afGFIA.ivfTYNl();
        }
        if (afGFIA2 != null) {
            return afGFIA2;
        }
        return null;
    }

    public static final Object ceTXybVl() {
        return eLbhX59K;
    }

    public static final Lx1jI d3penA() {
        return qLLw0g;
    }

    public static final AfGFIA dhljW(EY5bX eY5bX) {
        int iIvfTYNl = osx7Pl0E.ivfTYNl(ivfTYNl) - 1;
        SFMiYa sFMiYaEszJ2B0a = SFMiYa.xINpNt2d.eszJ2B0a();
        AfGFIA afGFIA = null;
        for (AfGFIA afGFIASMxPLer = eY5bX.sMxPLer(); afGFIASMxPLer != null; afGFIASMxPLer = afGFIASMxPLer.ivfTYNl()) {
            if (afGFIASMxPLer.osx7Pl0E() != 0) {
                if (baBvqf(afGFIASMxPLer, iIvfTYNl, sFMiYaEszJ2B0a)) {
                    if (afGFIA == null) {
                        afGFIA = afGFIASMxPLer;
                    } else if (afGFIASMxPLer.osx7Pl0E() >= afGFIA.osx7Pl0E()) {
                        return afGFIA;
                    }
                }
            }
            return afGFIASMxPLer;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8 A[Catch: all -> 0x009f, LOOP:1: B:30:0x006f->B:42:0x00a8, LOOP_END, TryCatch #2 {all -> 0x009f, blocks: (B:25:0x0060, B:27:0x0065, B:30:0x006f, B:32:0x007f, B:34:0x008b, B:36:0x0094, B:39:0x00a1, B:42:0x00a8, B:43:0x00aa), top: B:54:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa A[EDGE_INSN: B:58:0x00aa->B:43:0x00aa BREAK  A[LOOP:1: B:30:0x006f->B:42:0x00a8], SYNTHETIC] */
    public static final Object eTQUrp(Function1 function1) {
        Object obj;
        androidx.collection.UjGBKKw ujGBKKwGA0EO;
        Object objAkPTh9t;
        Lx1jI lx1jI = qLLw0g;
        Intrinsics.checkNotNull(lx1jI, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (ceTXybVl()) {
            try {
                obj = zPJpxWz.get();
                ujGBKKwGA0EO = ((androidx.compose.runtime.snapshots.MY3jR) obj).gA0EO();
                if (ujGBKKwGA0EO != null) {
                    q1ORKN.add(1);
                }
                objAkPTh9t = akPTh9t((Lx1jI) obj, function1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (ujGBKKwGA0EO != null) {
            try {
                List list = oZ7qYn;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Function2) list.get(i10)).invoke(androidx.compose.runtime.collection.N1vNRFSd.eszJ2B0a(ujGBKKwGA0EO), obj);
                }
                q1ORKN.add(-1);
            } catch (Throwable th3) {
                q1ORKN.add(-1);
                throw th3;
            }
        }
        synchronized (ceTXybVl()) {
            try {
                wtGiK9b();
                if (ujGBKKwGA0EO != null) {
                    Object[] objArr = ujGBKKwGA0EO.aXYSYCVY;
                    long[] jArr = ujGBKKwGA0EO.eszJ2B0a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j10 = jArr[i11];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((255 & j10) < 128) {
                                        yiLiUsMh((EY5bX) objArr[(i11 << 3) + i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                }
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return objAkPTh9t;
    }

    public static final Lx1jI egsKh() {
        Lx1jI lx1jI = (Lx1jI) aXYSYCVY.eszJ2B0a();
        return lx1jI == null ? (Lx1jI) zPJpxWz.get() : lx1jI;
    }

    public static final Function1 f4bPf(Function1 function1, Function1 function2, boolean z10) {
        if (!z10) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new RFQ3AA8(function1, function2);
    }

    public static final AfGFIA fIz14cTt(AfGFIA afGFIA, EY5bX eY5bX, Lx1jI lx1jI) {
        AfGFIA afGFIAYdGaB1bU = ydGaB1bU(afGFIA, eY5bX);
        afGFIAYdGaB1bU.eLbhX59K(afGFIA);
        afGFIAYdGaB1bU.oZ7qYn(lx1jI.osx7Pl0E());
        return afGFIAYdGaB1bU;
    }

    public static final AfGFIA fk0tr(AfGFIA afGFIA) {
        AfGFIA afGFIABzHsCEa;
        Lx1jI.MY3jR mY3jR = Lx1jI.ivfTYNl;
        Lx1jI lx1jIELbhX59K = mY3jR.eLbhX59K();
        AfGFIA afGFIABzHsCEa2 = bzHsCEa(afGFIA, lx1jIELbhX59K.osx7Pl0E(), lx1jIELbhX59K.dUI84());
        if (afGFIABzHsCEa2 != null) {
            return afGFIABzHsCEa2;
        }
        synchronized (ceTXybVl()) {
            Lx1jI lx1jIELbhX59K2 = mY3jR.eLbhX59K();
            afGFIABzHsCEa = bzHsCEa(afGFIA, lx1jIELbhX59K2.osx7Pl0E(), lx1jIELbhX59K2.dUI84());
        }
        if (afGFIABzHsCEa != null) {
            return afGFIABzHsCEa;
        }
        gOqrBax();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ Lx1jI gA0EO(Lx1jI lx1jI, Function1 function1, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return jdF33N(lx1jI, function1, z10);
    }

    public static final Void gOqrBax() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final boolean hOK23P5(EY5bX eY5bX) {
        AfGFIA afGFIA;
        int iIvfTYNl = osx7Pl0E.ivfTYNl(ivfTYNl);
        AfGFIA afGFIA2 = null;
        AfGFIA afGFIASMxPLer = null;
        int i10 = 0;
        for (AfGFIA afGFIASMxPLer2 = eY5bX.sMxPLer(); afGFIASMxPLer2 != null; afGFIASMxPLer2 = afGFIASMxPLer2.ivfTYNl()) {
            int iOsx7Pl0E = afGFIASMxPLer2.osx7Pl0E();
            if (iOsx7Pl0E != 0) {
                if (iOsx7Pl0E >= iIvfTYNl) {
                    i10++;
                } else if (afGFIA2 == null) {
                    i10++;
                    afGFIA2 = afGFIASMxPLer2;
                } else {
                    if (afGFIASMxPLer2.osx7Pl0E() < afGFIA2.osx7Pl0E()) {
                        afGFIA = afGFIA2;
                        afGFIA2 = afGFIASMxPLer2;
                    } else {
                        afGFIA = afGFIASMxPLer2;
                    }
                    if (afGFIASMxPLer == null) {
                        afGFIASMxPLer = eY5bX.sMxPLer();
                        AfGFIA afGFIA3 = afGFIASMxPLer;
                        while (true) {
                            if (afGFIASMxPLer == null) {
                                afGFIASMxPLer = afGFIA3;
                                break;
                            }
                            if (afGFIASMxPLer.osx7Pl0E() >= iIvfTYNl) {
                                break;
                            }
                            if (afGFIA3.osx7Pl0E() < afGFIASMxPLer.osx7Pl0E()) {
                                afGFIA3 = afGFIASMxPLer;
                            }
                            afGFIASMxPLer = afGFIASMxPLer.ivfTYNl();
                        }
                    }
                    afGFIA2.oZ7qYn(0);
                    afGFIA2.eLbhX59K(afGFIASMxPLer);
                    afGFIA2 = afGFIA;
                }
            }
        }
        return i10 > 1;
    }

    public static final int htsFy(int i10, SFMiYa sFMiYa) {
        int iEszJ2B0a;
        int iC1pvtY = sFMiYa.c1pvtY(i10);
        synchronized (ceTXybVl()) {
            iEszJ2B0a = osx7Pl0E.eszJ2B0a(iC1pvtY);
        }
        return iEszJ2B0a;
    }

    public static final AfGFIA jNLC3lHE(AfGFIA afGFIA, EY5bX eY5bX) {
        AfGFIA afGFIABzHsCEa;
        Lx1jI.MY3jR mY3jR = Lx1jI.ivfTYNl;
        Lx1jI lx1jIELbhX59K = mY3jR.eLbhX59K();
        Function1 function1OZ7qYn = lx1jIELbhX59K.oZ7qYn();
        if (function1OZ7qYn != null) {
            function1OZ7qYn.invoke(eY5bX);
        }
        AfGFIA afGFIABzHsCEa2 = bzHsCEa(afGFIA, lx1jIELbhX59K.osx7Pl0E(), lx1jIELbhX59K.dUI84());
        if (afGFIABzHsCEa2 != null) {
            return afGFIABzHsCEa2;
        }
        synchronized (ceTXybVl()) {
            Lx1jI lx1jIELbhX59K2 = mY3jR.eLbhX59K();
            AfGFIA afGFIASMxPLer = eY5bX.sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            afGFIABzHsCEa = bzHsCEa(afGFIASMxPLer, lx1jIELbhX59K2.osx7Pl0E(), lx1jIELbhX59K2.dUI84());
            if (afGFIABzHsCEa == null) {
                gOqrBax();
                throw new KotlinNothingValueException();
            }
        }
        return afGFIABzHsCEa;
    }

    public static final Lx1jI jdF33N(Lx1jI lx1jI, Function1 function1, boolean z10) {
        boolean z11 = lx1jI instanceof androidx.compose.runtime.snapshots.RFQ3AA8;
        if (z11 || lx1jI == null) {
            return new I1KGSb0S(z11 ? (androidx.compose.runtime.snapshots.RFQ3AA8) lx1jI : null, function1, null, false, z10);
        }
        return new UjGBKKw(lx1jI, function1, false, z10);
    }

    public static final void kOOHmYh(int i10) {
        osx7Pl0E.osx7Pl0E(i10);
    }

    public static final Map m7KrVcu(androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa8, androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa9, SFMiYa sFMiYa) {
        long[] jArr;
        int i10;
        Map map;
        Map map2;
        int i11;
        androidx.collection.UjGBKKw ujGBKKwGA0EO = rfq3aa9.gA0EO();
        int iOsx7Pl0E = rfq3aa8.osx7Pl0E();
        Map map3 = null;
        if (ujGBKKwGA0EO == null) {
            return null;
        }
        SFMiYa sFMiYaEImdmIyv = rfq3aa9.dUI84().nyeBEo(rfq3aa9.osx7Pl0E()).eImdmIyv(rfq3aa9.fk0tr());
        Object[] objArr = ujGBKKwGA0EO.aXYSYCVY;
        long[] jArr2 = ujGBKKwGA0EO.eszJ2B0a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i12 = 0;
        while (true) {
            long j10 = jArr2[i12];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((255 & j10) < 128) {
                        EY5bX eY5bX = (EY5bX) objArr[(i12 << 3) + i15];
                        AfGFIA afGFIASMxPLer = eY5bX.sMxPLer();
                        map2 = map3;
                        AfGFIA afGFIABzHsCEa = bzHsCEa(afGFIASMxPLer, iOsx7Pl0E, sFMiYa);
                        if (afGFIABzHsCEa == null) {
                            i11 = i13;
                        } else {
                            i11 = i13;
                            AfGFIA afGFIABzHsCEa2 = bzHsCEa(afGFIASMxPLer, iOsx7Pl0E, sFMiYaEImdmIyv);
                            if (afGFIABzHsCEa2 != null && !Intrinsics.areEqual(afGFIABzHsCEa, afGFIABzHsCEa2)) {
                                AfGFIA afGFIABzHsCEa3 = bzHsCEa(afGFIASMxPLer, rfq3aa9.osx7Pl0E(), rfq3aa9.dUI84());
                                if (afGFIABzHsCEa3 == null) {
                                    gOqrBax();
                                    throw new KotlinNothingValueException();
                                }
                                AfGFIA afGFIAYxejkub = eY5bX.yxejkub(afGFIABzHsCEa2, afGFIABzHsCEa, afGFIABzHsCEa3);
                                if (afGFIAYxejkub == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(afGFIABzHsCEa, afGFIAYxejkub);
                                map4 = map4;
                            }
                        }
                    } else {
                        map2 = map3;
                        i11 = i13;
                    }
                    j10 >>= i11;
                    i15++;
                    map3 = map2;
                    i13 = i11;
                    jArr2 = jArr2;
                    iOsx7Pl0E = iOsx7Pl0E;
                }
                jArr = jArr2;
                i10 = iOsx7Pl0E;
                map = map3;
                if (i14 != i13) {
                    return map4;
                }
            } else {
                jArr = jArr2;
                i10 = iOsx7Pl0E;
                map = map3;
            }
            if (i12 == length) {
                return map4;
            }
            i12++;
            map3 = map;
            jArr2 = jArr;
            iOsx7Pl0E = i10;
        }
    }

    public static final SFMiYa mK94T(SFMiYa sFMiYa, int i10, int i11) {
        while (i10 < i11) {
            sFMiYa = sFMiYa.nyeBEo(i10);
            i10++;
        }
        return sFMiYa;
    }

    public static /* synthetic */ Function1 myMyVU(Function1 function1, Function1 function2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return f4bPf(function1, function2, z10);
    }

    public static final void nyeBEo() {
        eTQUrp(MY3jR.INSTANCE);
    }

    public static final AfGFIA oFBLnx7(AfGFIA afGFIA, EY5bX eY5bX, Lx1jI lx1jI) {
        AfGFIA afGFIABzHsCEa;
        if (lx1jI.rjljd6i()) {
            lx1jI.mTWLV(eY5bX);
        }
        int iOsx7Pl0E = lx1jI.osx7Pl0E();
        AfGFIA afGFIABzHsCEa2 = bzHsCEa(afGFIA, iOsx7Pl0E, lx1jI.dUI84());
        if (afGFIABzHsCEa2 == null) {
            gOqrBax();
            throw new KotlinNothingValueException();
        }
        if (afGFIABzHsCEa2.osx7Pl0E() == lx1jI.osx7Pl0E()) {
            return afGFIABzHsCEa2;
        }
        synchronized (ceTXybVl()) {
            afGFIABzHsCEa = bzHsCEa(eY5bX.sMxPLer(), iOsx7Pl0E, lx1jI.dUI84());
            if (afGFIABzHsCEa == null) {
                gOqrBax();
                throw new KotlinNothingValueException();
            }
            if (afGFIABzHsCEa.osx7Pl0E() != iOsx7Pl0E) {
                afGFIABzHsCEa = fIz14cTt(afGFIABzHsCEa, eY5bX, lx1jI);
            }
        }
        Intrinsics.checkNotNull(afGFIABzHsCEa, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (afGFIABzHsCEa2.osx7Pl0E() != 1) {
            lx1jI.mTWLV(eY5bX);
        }
        return afGFIABzHsCEa;
    }

    public static final Lx1jI oqgjooY(Function1 function1) {
        return (Lx1jI) eTQUrp(new N1vNRFSd(function1));
    }

    public static final boolean pXVfQS(int i10, int i11, SFMiYa sFMiYa) {
        return (i11 == 0 || i11 > i10 || sFMiYa.sMxPLer(i11)) ? false : true;
    }

    public static final AfGFIA rrOpSI(AfGFIA afGFIA, EY5bX eY5bX, Lx1jI lx1jI, AfGFIA afGFIA2) {
        AfGFIA afGFIAYdGaB1bU;
        if (lx1jI.rjljd6i()) {
            lx1jI.mTWLV(eY5bX);
        }
        int iOsx7Pl0E = lx1jI.osx7Pl0E();
        if (afGFIA2.osx7Pl0E() == iOsx7Pl0E) {
            return afGFIA2;
        }
        synchronized (ceTXybVl()) {
            afGFIAYdGaB1bU = ydGaB1bU(afGFIA, eY5bX);
        }
        afGFIAYdGaB1bU.oZ7qYn(iOsx7Pl0E);
        if (afGFIA2.osx7Pl0E() != 1) {
            lx1jI.mTWLV(eY5bX);
        }
        return afGFIAYdGaB1bU;
    }

    public static final void sVizei(Lx1jI lx1jI, EY5bX eY5bX) {
        lx1jI.sMxPLer(lx1jI.zPJpxWz() + 1);
        Function1 function1QLLw0g = lx1jI.qLLw0g();
        if (function1QLLw0g != null) {
            function1QLLw0g.invoke(eY5bX);
        }
    }

    public static final Function1 sgXstV(Function1 function1, Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new LNd998w(function1, function2);
    }

    public static final Void wZvYQ() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public static final void wtGiK9b() {
        IMpOqqn iMpOqqn = dUI84;
        int iIvfTYNl = iMpOqqn.ivfTYNl();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= iIvfTYNl) {
                break;
            }
            XHtY1tQ xHtY1tQ = iMpOqqn.osx7Pl0E()[i10];
            Object obj = xHtY1tQ != null ? xHtY1tQ.get() : null;
            if (obj != null && hOK23P5((EY5bX) obj)) {
                if (i11 != i10) {
                    iMpOqqn.osx7Pl0E()[i11] = xHtY1tQ;
                    iMpOqqn.zDWsfFRp()[i11] = iMpOqqn.zDWsfFRp()[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < iIvfTYNl; i12++) {
            iMpOqqn.osx7Pl0E()[i12] = null;
            iMpOqqn.zDWsfFRp()[i12] = 0;
        }
        if (i11 != iIvfTYNl) {
            iMpOqqn.dUI84(i11);
        }
    }

    public static final AfGFIA ydGaB1bU(AfGFIA afGFIA, EY5bX eY5bX) {
        AfGFIA afGFIADhljW = dhljW(eY5bX);
        if (afGFIADhljW != null) {
            afGFIADhljW.oZ7qYn(IntCompanionObject.MAX_VALUE);
            return afGFIADhljW;
        }
        AfGFIA afGFIAZDWsfFRp = afGFIA.zDWsfFRp();
        afGFIAZDWsfFRp.oZ7qYn(IntCompanionObject.MAX_VALUE);
        afGFIAZDWsfFRp.dUI84(eY5bX.sMxPLer());
        Intrinsics.checkNotNull(afGFIAZDWsfFRp, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked$lambda$16");
        eY5bX.q1ORKN(afGFIAZDWsfFRp);
        Intrinsics.checkNotNull(afGFIAZDWsfFRp, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return afGFIAZDWsfFRp;
    }

    public static final void yiLiUsMh(EY5bX eY5bX) {
        if (hOK23P5(eY5bX)) {
            dUI84.eszJ2B0a(eY5bX);
        }
    }

    public static final AfGFIA z3luKc(AfGFIA afGFIA, Lx1jI lx1jI) {
        AfGFIA afGFIABzHsCEa = bzHsCEa(afGFIA, lx1jI.osx7Pl0E(), lx1jI.dUI84());
        if (afGFIABzHsCEa != null) {
            return afGFIABzHsCEa;
        }
        gOqrBax();
        throw new KotlinNothingValueException();
    }

    public static final void zlPyDfl(Lx1jI lx1jI) {
        int iIvfTYNl;
        if (zDWsfFRp.sMxPLer(lx1jI.osx7Pl0E())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Snapshot is not open: id=");
        sb2.append(lx1jI.osx7Pl0E());
        sb2.append(", disposed=");
        sb2.append(lx1jI.ivfTYNl());
        sb2.append(", applied=");
        androidx.compose.runtime.snapshots.RFQ3AA8 rfq3aa8 = lx1jI instanceof androidx.compose.runtime.snapshots.RFQ3AA8 ? (androidx.compose.runtime.snapshots.RFQ3AA8) lx1jI : null;
        sb2.append(rfq3aa8 != null ? Boolean.valueOf(rfq3aa8.jdF33N()) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (ceTXybVl()) {
            iIvfTYNl = osx7Pl0E.ivfTYNl(-1);
        }
        sb2.append(iIvfTYNl);
        throw new IllegalStateException(sb2.toString().toString());
    }
}
