package androidx.compose.runtime.snapshots;

import androidx.collection.ZTkvew3;
import androidx.compose.runtime.CpUzy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 extends Lx1jI {
    public final Function1 dUI84;
    public final Function1 oZ7qYn;
    public SFMiYa q1ORKN;
    public List qLLw0g;
    public int rjljd6i;
    public int[] uTIfLNK0;
    public int uYRSwDm;
    public boolean yxejkub;
    public androidx.collection.UjGBKKw zPJpxWz;
    public static final MY3jR mTWLV = new MY3jR(null);
    public static final int rJCQt16 = 8;
    public static final int[] jAM6dcNA = new int[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(int i10, SFMiYa sFMiYa, Function1 function1, Function1 function2) {
        super(i10, sFMiYa, null);
        this.dUI84 = function1;
        this.oZ7qYn = function2;
        this.q1ORKN = SFMiYa.xINpNt2d.eszJ2B0a();
        this.uTIfLNK0 = jAM6dcNA;
        this.uYRSwDm = 1;
    }

    public final void aNB31q(boolean z10) {
        this.yxejkub = z10;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public Lx1jI c1pvtY(Function1 function1) {
        N1vNRFSd n1vNRFSd;
        mK94T();
        rrOpSI();
        int iOsx7Pl0E = osx7Pl0E();
        d3penA(osx7Pl0E());
        synchronized (VI3TfJlk.ceTXybVl()) {
            int i10 = VI3TfJlk.ivfTYNl;
            VI3TfJlk.ivfTYNl = i10 + 1;
            VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.nyeBEo(i10);
            n1vNRFSd = new N1vNRFSd(i10, VI3TfJlk.mK94T(dUI84(), iOsx7Pl0E + 1, i10), VI3TfJlk.myMyVU(function1, oZ7qYn(), false, 4, null), this);
        }
        if (jdF33N() || ivfTYNl()) {
            return n1vNRFSd;
        }
        int iOsx7Pl0E2 = osx7Pl0E();
        synchronized (VI3TfJlk.ceTXybVl()) {
            int i11 = VI3TfJlk.ivfTYNl;
            VI3TfJlk.ivfTYNl = i11 + 1;
            n84TFkA9(i11);
            VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.nyeBEo(osx7Pl0E());
            Unit unit = Unit.INSTANCE;
        }
        bsO5Vo(VI3TfJlk.mK94T(dUI84(), iOsx7Pl0E2 + 1, osx7Pl0E()));
        return n1vNRFSd;
    }

    public final Bv3FS ceTXybVl(int i10, Map map, SFMiYa sFMiYa) {
        SFMiYa sFMiYa2;
        Object[] objArr;
        long[] jArr;
        SFMiYa sFMiYa3;
        Object[] objArr2;
        long[] jArr2;
        int i11;
        AfGFIA afGFIABzHsCEa;
        AfGFIA afGFIAYxejkub;
        SFMiYa sFMiYaEImdmIyv = dUI84().nyeBEo(osx7Pl0E()).eImdmIyv(this.q1ORKN);
        androidx.collection.UjGBKKw ujGBKKwGA0EO = gA0EO();
        Intrinsics.checkNotNull(ujGBKKwGA0EO);
        Object[] objArr3 = ujGBKKwGA0EO.aXYSYCVY;
        long[] jArr3 = ujGBKKwGA0EO.eszJ2B0a;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List listPlus = null;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j10 = jArr3[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j10 & 255) < 128) {
                            i11 = i13;
                            EY5bX eY5bX = (EY5bX) objArr3[(i12 << 3) + i15];
                            AfGFIA afGFIASMxPLer = eY5bX.sMxPLer();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            ArrayList arrayList2 = arrayList;
                            AfGFIA afGFIABzHsCEa2 = VI3TfJlk.bzHsCEa(afGFIASMxPLer, i10, sFMiYa);
                            if (afGFIABzHsCEa2 == null || (afGFIABzHsCEa = VI3TfJlk.bzHsCEa(afGFIASMxPLer, osx7Pl0E(), sFMiYaEImdmIyv)) == null) {
                                sFMiYa3 = sFMiYaEImdmIyv;
                            } else {
                                sFMiYa3 = sFMiYaEImdmIyv;
                                if (afGFIABzHsCEa.osx7Pl0E() != 1 && !Intrinsics.areEqual(afGFIABzHsCEa2, afGFIABzHsCEa)) {
                                    AfGFIA afGFIABzHsCEa3 = VI3TfJlk.bzHsCEa(afGFIASMxPLer, osx7Pl0E(), dUI84());
                                    if (afGFIABzHsCEa3 == null) {
                                        VI3TfJlk.gOqrBax();
                                        throw new KotlinNothingValueException();
                                    }
                                    if (map == null || (afGFIAYxejkub = (AfGFIA) map.get(afGFIABzHsCEa2)) == null) {
                                        afGFIAYxejkub = eY5bX.yxejkub(afGFIABzHsCEa, afGFIABzHsCEa2, afGFIABzHsCEa3);
                                    }
                                    if (afGFIAYxejkub == null) {
                                        return new Bv3FS.MY3jR(this);
                                    }
                                    if (!Intrinsics.areEqual(afGFIAYxejkub, afGFIABzHsCEa3)) {
                                        if (Intrinsics.areEqual(afGFIAYxejkub, afGFIABzHsCEa2)) {
                                            ArrayList arrayList3 = arrayList2 == null ? new ArrayList() : arrayList2;
                                            arrayList3.add(TuplesKt.to(eY5bX, afGFIABzHsCEa2.zDWsfFRp()));
                                            if (listPlus == null) {
                                                listPlus = new ArrayList();
                                            }
                                            listPlus.add(eY5bX);
                                            arrayList = arrayList3;
                                        } else {
                                            arrayList = arrayList2 == null ? new ArrayList() : arrayList2;
                                            arrayList.add(!Intrinsics.areEqual(afGFIAYxejkub, afGFIABzHsCEa) ? TuplesKt.to(eY5bX, afGFIAYxejkub) : TuplesKt.to(eY5bX, afGFIABzHsCEa.zDWsfFRp()));
                                        }
                                    }
                                }
                            }
                            arrayList = arrayList2;
                        } else {
                            sFMiYa3 = sFMiYaEImdmIyv;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i11 = i13;
                        }
                        j10 >>= i11;
                        i15++;
                        i13 = i11;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        sFMiYaEImdmIyv = sFMiYa3;
                    }
                    sFMiYa2 = sFMiYaEImdmIyv;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i14 != i13) {
                        break;
                    }
                } else {
                    sFMiYa2 = sFMiYaEImdmIyv;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                objArr3 = objArr;
                jArr3 = jArr;
                sFMiYaEImdmIyv = sFMiYa2;
            }
        }
        if (arrayList != null) {
            nyeBEo();
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Pair pair = (Pair) arrayList.get(i16);
                EY5bX eY5bX2 = (EY5bX) pair.component1();
                AfGFIA afGFIA = (AfGFIA) pair.component2();
                afGFIA.oZ7qYn(osx7Pl0E());
                synchronized (VI3TfJlk.ceTXybVl()) {
                    afGFIA.dUI84(eY5bX2.sMxPLer());
                    eY5bX2.q1ORKN(afGFIA);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        if (listPlus != null) {
            int size2 = listPlus.size();
            for (int i17 = 0; i17 < size2; i17++) {
                ujGBKKwGA0EO.c1pvtY((EY5bX) listPlus.get(i17));
            }
            List list = this.qLLw0g;
            if (list != null) {
                listPlus = CollectionsKt.plus((Collection) list, (Iterable) listPlus);
            }
            this.qLLw0g = listPlus;
        }
        return Bv3FS.AAnYcst.eszJ2B0a;
    }

    public final void d3penA(int i10) {
        synchronized (VI3TfJlk.ceTXybVl()) {
            this.q1ORKN = this.q1ORKN.nyeBEo(i10);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void eLbhX59K() {
        VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.mTWLV(osx7Pl0E()).yxejkub(this.q1ORKN);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0074 A[LOOP:0: B:7:0x001c->B:24:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0077 A[EDGE_INSN: B:28:0x0077->B:25:0x0077 BREAK  A[LOOP:0: B:7:0x001c->B:24:0x0074], SYNTHETIC] */
    public final void eTQUrp() {
        androidx.collection.UjGBKKw ujGBKKwGA0EO = gA0EO();
        if (ujGBKKwGA0EO != null) {
            m7KrVcu();
            fIz14cTt(null);
            int iOsx7Pl0E = osx7Pl0E();
            Object[] objArr = ujGBKKwGA0EO.aXYSYCVY;
            long[] jArr = ujGBKKwGA0EO.eszJ2B0a;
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
                                for (AfGFIA afGFIASMxPLer = ((EY5bX) objArr[(i10 << 3) + i12]).sMxPLer(); afGFIASMxPLer != null; afGFIASMxPLer = afGFIASMxPLer.ivfTYNl()) {
                                    if (afGFIASMxPLer.osx7Pl0E() == iOsx7Pl0E || CollectionsKt.contains(this.q1ORKN, Integer.valueOf(afGFIASMxPLer.osx7Pl0E()))) {
                                        afGFIASMxPLer.oZ7qYn(0);
                                    }
                                }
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
        aXYSYCVY();
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: egsKh */
    public Function1 oZ7qYn() {
        return this.dUI84;
    }

    public final void f4bPf(SFMiYa sFMiYa) {
        synchronized (VI3TfJlk.ceTXybVl()) {
            this.q1ORKN = this.q1ORKN.eImdmIyv(sFMiYa);
            Unit unit = Unit.INSTANCE;
        }
    }

    public void fIz14cTt(androidx.collection.UjGBKKw ujGBKKw) {
        this.zPJpxWz = ujGBKKw;
    }

    public final SFMiYa fk0tr() {
        return this.q1ORKN;
    }

    public androidx.collection.UjGBKKw gA0EO() {
        return this.zPJpxWz;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void jAM6dcNA() {
        ydGaB1bU();
        super.jAM6dcNA();
    }

    public final boolean jdF33N() {
        return this.yxejkub;
    }

    public final void m7KrVcu() {
        if (this.yxejkub) {
            CpUzy.aXYSYCVY("Unsupported operation on a snapshot that has been applied");
        }
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void mTWLV(EY5bX eY5bX) {
        androidx.collection.UjGBKKw ujGBKKwGA0EO = gA0EO();
        if (ujGBKKwGA0EO == null) {
            ujGBKKwGA0EO = ZTkvew3.eszJ2B0a();
            fIz14cTt(ujGBKKwGA0EO);
        }
        ujGBKKwGA0EO.oZ7qYn(eY5bX);
    }

    public final void myMyVU(int i10) {
        if (i10 >= 0) {
            this.uTIfLNK0 = ArraysKt.plus(this.uTIfLNK0, i10);
        }
    }

    public final void nyeBEo() {
        d3penA(osx7Pl0E());
        Unit unit = Unit.INSTANCE;
        if (jdF33N() || ivfTYNl()) {
            return;
        }
        int iOsx7Pl0E = osx7Pl0E();
        synchronized (VI3TfJlk.ceTXybVl()) {
            int i10 = VI3TfJlk.ivfTYNl;
            VI3TfJlk.ivfTYNl = i10 + 1;
            n84TFkA9(i10);
            VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.nyeBEo(osx7Pl0E());
        }
        bsO5Vo(VI3TfJlk.mK94T(dUI84(), iOsx7Pl0E + 1, osx7Pl0E()));
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public Function1 qLLw0g() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public boolean rjljd6i() {
        return false;
    }

    public final void rrOpSI() {
        if (!this.yxejkub || this.zDWsfFRp >= 0) {
            return;
        }
        CpUzy.aXYSYCVY("Unsupported operation on a disposed or applied snapshot");
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void sMxPLer(int i10) {
        this.rjljd6i = i10;
    }

    public RFQ3AA8 sVizei(Function1 function1, Function1 function2) throws Throwable {
        mK94T();
        rrOpSI();
        d3penA(osx7Pl0E());
        synchronized (VI3TfJlk.ceTXybVl()) {
            try {
                int i10 = VI3TfJlk.ivfTYNl;
                VI3TfJlk.ivfTYNl = i10 + 1;
                VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.nyeBEo(i10);
                SFMiYa sFMiYaDUI84 = dUI84();
                bsO5Vo(sFMiYaDUI84.nyeBEo(i10));
                try {
                    LNd998w lNd998w = new LNd998w(i10, VI3TfJlk.mK94T(sFMiYaDUI84, osx7Pl0E() + 1, i10), VI3TfJlk.myMyVU(function1, oZ7qYn(), false, 4, null), VI3TfJlk.sgXstV(function2, qLLw0g()), this);
                    if (jdF33N() || ivfTYNl()) {
                        return lNd998w;
                    }
                    int iOsx7Pl0E = osx7Pl0E();
                    synchronized (VI3TfJlk.ceTXybVl()) {
                        int i11 = VI3TfJlk.ivfTYNl;
                        VI3TfJlk.ivfTYNl = i11 + 1;
                        n84TFkA9(i11);
                        VI3TfJlk.zDWsfFRp = VI3TfJlk.zDWsfFRp.nyeBEo(osx7Pl0E());
                        Unit unit = Unit.INSTANCE;
                    }
                    bsO5Vo(VI3TfJlk.mK94T(dUI84(), iOsx7Pl0E + 1, osx7Pl0E()));
                    return lNd998w;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void sgXstV(int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        int[] iArr2 = this.uTIfLNK0;
        if (iArr2.length != 0) {
            iArr = ArraysKt.plus(iArr2, iArr);
        }
        this.uTIfLNK0 = iArr;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void uTIfLNK0(Lx1jI lx1jI) {
        this.uYRSwDm++;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void uYRSwDm(Lx1jI lx1jI) {
        if (!(this.uYRSwDm > 0)) {
            CpUzy.eszJ2B0a("no pending nested snapshots");
        }
        int i10 = this.uYRSwDm - 1;
        this.uYRSwDm = i10;
        if (i10 != 0 || this.yxejkub) {
            return;
        }
        eTQUrp();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018d A[EDGE_INSN: B:102:0x018d->B:78:0x018d BREAK  A[LOOP:4: B:67:0x015e->B:77:0x018a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x018d A[EDGE_INSN: B:103:0x018d->B:78:0x018d BREAK  A[LOOP:4: B:67:0x015e->B:77:0x018a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0149 A[Catch: all -> 0x013e, LOOP:2: B:48:0x0116->B:60:0x0149, LOOP_END, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0154 A[Catch: all -> 0x013e, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0168 A[Catch: all -> 0x013e, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0172 A[Catch: all -> 0x013e, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0178 A[Catch: all -> 0x013e, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x018a A[Catch: all -> 0x013e, LOOP:4: B:67:0x015e->B:77:0x018a, LOOP_END, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0191 A[Catch: all -> 0x013e, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0198 A[Catch: all -> 0x013e, LOOP:6: B:81:0x0196->B:82:0x0198, LOOP_END, TryCatch #1 {all -> 0x013e, blocks: (B:43:0x00f8, B:45:0x0108, B:48:0x0116, B:50:0x0122, B:52:0x012c, B:54:0x0132, B:57:0x0141, B:64:0x0154, B:67:0x015e, B:69:0x0168, B:71:0x0172, B:73:0x0178, B:74:0x0182, B:77:0x018a, B:78:0x018d, B:80:0x0191, B:82:0x0198, B:83:0x01a4, B:60:0x0149), top: B:93:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0152 A[EDGE_INSN: B:98:0x0152->B:63:0x0152 BREAK  A[LOOP:2: B:48:0x0116->B:60:0x0149], SYNTHETIC] */
    public Bv3FS wtGiK9b() {
        androidx.collection.UjGBKKw ujGBKKwGA0EO;
        long j10;
        long j11;
        List list;
        int size;
        int i10;
        Object[] objArr;
        long[] jArr;
        int length;
        int i11;
        long j12;
        int i12;
        int i13;
        androidx.collection.UjGBKKw ujGBKKwGA0EO2 = gA0EO();
        Map mapM7KrVcu = ujGBKKwGA0EO2 != null ? VI3TfJlk.m7KrVcu((RFQ3AA8) VI3TfJlk.zPJpxWz.get(), this, VI3TfJlk.zDWsfFRp.mTWLV(((androidx.compose.runtime.snapshots.MY3jR) VI3TfJlk.zPJpxWz.get()).osx7Pl0E())) : null;
        List listEmptyList = CollectionsKt.emptyList();
        synchronized (VI3TfJlk.ceTXybVl()) {
            try {
                VI3TfJlk.zlPyDfl(this);
                if (ujGBKKwGA0EO2 == null || ujGBKKwGA0EO2.eLbhX59K() == 0) {
                    eLbhX59K();
                    androidx.compose.runtime.snapshots.MY3jR mY3jR = (androidx.compose.runtime.snapshots.MY3jR) VI3TfJlk.zPJpxWz.get();
                    VI3TfJlk.akPTh9t(mY3jR, VI3TfJlk.eszJ2B0a);
                    ujGBKKwGA0EO = mY3jR.gA0EO();
                    if (ujGBKKwGA0EO == null || !ujGBKKwGA0EO.ivfTYNl()) {
                        ujGBKKwGA0EO = null;
                    } else {
                        listEmptyList = VI3TfJlk.oZ7qYn;
                    }
                } else {
                    androidx.compose.runtime.snapshots.MY3jR mY3jR2 = (androidx.compose.runtime.snapshots.MY3jR) VI3TfJlk.zPJpxWz.get();
                    Bv3FS bv3FSCeTXybVl = ceTXybVl(VI3TfJlk.ivfTYNl, mapM7KrVcu, VI3TfJlk.zDWsfFRp.mTWLV(mY3jR2.osx7Pl0E()));
                    if (!Intrinsics.areEqual(bv3FSCeTXybVl, Bv3FS.AAnYcst.eszJ2B0a)) {
                        return bv3FSCeTXybVl;
                    }
                    eLbhX59K();
                    VI3TfJlk.akPTh9t(mY3jR2, VI3TfJlk.eszJ2B0a);
                    ujGBKKwGA0EO = mY3jR2.gA0EO();
                    fIz14cTt(null);
                    mY3jR2.fIz14cTt(null);
                    listEmptyList = VI3TfJlk.oZ7qYn;
                }
                Unit unit = Unit.INSTANCE;
                this.yxejkub = true;
                if (ujGBKKwGA0EO != null) {
                    Set setEszJ2B0a = androidx.compose.runtime.collection.N1vNRFSd.eszJ2B0a(ujGBKKwGA0EO);
                    if (!setEszJ2B0a.isEmpty()) {
                        int size2 = listEmptyList.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            ((Function2) listEmptyList.get(i14)).invoke(setEszJ2B0a, this);
                        }
                    }
                }
                if (ujGBKKwGA0EO2 != null && ujGBKKwGA0EO2.ivfTYNl()) {
                    Set setEszJ2B0a2 = androidx.compose.runtime.collection.N1vNRFSd.eszJ2B0a(ujGBKKwGA0EO2);
                    int size3 = listEmptyList.size();
                    for (int i15 = 0; i15 < size3; i15++) {
                        ((Function2) listEmptyList.get(i15)).invoke(setEszJ2B0a2, this);
                    }
                }
                synchronized (VI3TfJlk.ceTXybVl()) {
                    try {
                        jAM6dcNA();
                        VI3TfJlk.wtGiK9b();
                        if (ujGBKKwGA0EO != null) {
                            Object[] objArr2 = ujGBKKwGA0EO.aXYSYCVY;
                            long[] jArr2 = ujGBKKwGA0EO.eszJ2B0a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i16 = 0;
                                j10 = 128;
                                while (true) {
                                    long j13 = jArr2[i16];
                                    j11 = 255;
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i16 != length2) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j13 & 255) < 128) {
                                                VI3TfJlk.yiLiUsMh((EY5bX) objArr2[(i16 << 3) + i18]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i17 != 8) {
                                            break;
                                        }
                                        if (i16 != length2) {
                                            break;
                                        }
                                        i16++;
                                    }
                                }
                            }
                            if (ujGBKKwGA0EO2 != null) {
                                objArr = ujGBKKwGA0EO2.aXYSYCVY;
                                jArr = ujGBKKwGA0EO2.eszJ2B0a;
                                length = jArr.length - 2;
                                if (length >= 0) {
                                    i11 = 0;
                                    while (true) {
                                        j12 = jArr[i11];
                                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            if (i11 != length) {
                                                break;
                                                break;
                                            }
                                            i11++;
                                        } else {
                                            i12 = 8 - ((~(i11 - length)) >>> 31);
                                            for (i13 = 0; i13 < i12; i13++) {
                                                if ((j12 & j11) < j10) {
                                                    VI3TfJlk.yiLiUsMh((EY5bX) objArr[(i11 << 3) + i13]);
                                                }
                                                j12 >>= 8;
                                            }
                                            if (i12 == 8) {
                                                break;
                                            }
                                            if (i11 != length) {
                                                break;
                                            }
                                            i11++;
                                        }
                                    }
                                }
                            }
                            list = this.qLLw0g;
                            if (list != null) {
                                size = list.size();
                                for (i10 = 0; i10 < size; i10++) {
                                    VI3TfJlk.yiLiUsMh((EY5bX) list.get(i10));
                                }
                            }
                            this.qLLw0g = null;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        j10 = 128;
                        j11 = 255;
                        if (ujGBKKwGA0EO2 != null) {
                            objArr = ujGBKKwGA0EO2.aXYSYCVY;
                            jArr = ujGBKKwGA0EO2.eszJ2B0a;
                            length = jArr.length - 2;
                            if (length >= 0) {
                                i11 = 0;
                                while (true) {
                                    j12 = jArr[i11];
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        if (i11 != length) {
                                            break;
                                            break;
                                        }
                                        i11++;
                                    } else {
                                        i12 = 8 - ((~(i11 - length)) >>> 31);
                                        while (i13 < i12) {
                                            if ((j12 & j11) < j10) {
                                                VI3TfJlk.yiLiUsMh((EY5bX) objArr[(i11 << 3) + i13]);
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i12 == 8) {
                                            break;
                                            break;
                                        }
                                        if (i11 != length) {
                                            break;
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                            }
                        }
                        list = this.qLLw0g;
                        if (list != null) {
                            size = list.size();
                            while (i10 < size) {
                                VI3TfJlk.yiLiUsMh((EY5bX) list.get(i10));
                            }
                        }
                        this.qLLw0g = null;
                        Unit unit3 = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Bv3FS.AAnYcst.eszJ2B0a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void ydGaB1bU() {
        int length = this.uTIfLNK0.length;
        for (int i10 = 0; i10 < length; i10++) {
            VI3TfJlk.kOOHmYh(this.uTIfLNK0[i10]);
        }
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void yxejkub() {
        if (this.yxejkub || ivfTYNl()) {
            return;
        }
        nyeBEo();
    }

    public final int[] z3luKc() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public void zDWsfFRp() {
        if (ivfTYNl()) {
            return;
        }
        super.zDWsfFRp();
        uYRSwDm(this);
    }

    @Override // androidx.compose.runtime.snapshots.Lx1jI
    public int zPJpxWz() {
        return this.rjljd6i;
    }
}
