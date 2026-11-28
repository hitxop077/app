package androidx.compose.animation;

import androidx.compose.ui.layout.CuakH3s9;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements androidx.compose.ui.layout.UvR31Td {
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $maxHeight;
        final /* synthetic */ int $maxWidth;
        final /* synthetic */ CuakH3s9[] $placeables;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9[] cuakH3s9Arr, RFQ3AA8 rfq3aa8, int i10, int i11) {
            super(1);
            this.$placeables = cuakH3s9Arr;
            this.this$0 = rfq3aa8;
            this.$maxWidth = i10;
            this.$maxHeight = i11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR mY3jR2;
            CuakH3s9[] cuakH3s9Arr = this.$placeables;
            RFQ3AA8 rfq3aa8 = this.this$0;
            int i10 = this.$maxWidth;
            int i11 = this.$maxHeight;
            int length = cuakH3s9Arr.length;
            int i12 = 0;
            while (i12 < length) {
                CuakH3s9 cuakH3s9 = cuakH3s9Arr[i12];
                if (cuakH3s9 != null) {
                    long jEszJ2B0a = rfq3aa8.eszJ2B0a().oZ7qYn().eszJ2B0a(fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9.yeAakhkZ(), cuakH3s9.sxIF4R1()), fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11), fxz8mb.AXWzg4r.Ltr);
                    mY3jR2 = mY3jR;
                    CuakH3s9.MY3jR.rjljd6i(mY3jR2, cuakH3s9, fxz8mb.SFMiYa.zPJpxWz(jEszJ2B0a), fxz8mb.SFMiYa.qLLw0g(jEszJ2B0a), 0.0f, 4, null);
                } else {
                    mY3jR2 = mY3jR;
                }
                i12++;
                mY3jR = mY3jR2;
            }
        }
    }

    public RFQ3AA8(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public final W7Cnq5 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(0)).gOqrBax(i10));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i11 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(i11)).gOqrBax(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(0)).ax4dV(i10));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i11 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(i11)).ax4dV(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        CuakH3s9 cuakH3s9;
        CuakH3s9 cuakH3s10;
        int i10;
        int iYeAakhkZ;
        int lastIndex;
        int iSxIF4R1;
        ?? it2;
        CuakH3s9 cuakH3s11;
        int iSxIF4R2;
        int i11;
        int size = list.size();
        CuakH3s9[] cuakH3s9Arr = new CuakH3s9[size];
        long jEszJ2B0a = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
        int size2 = list.size();
        int iSxIF4R3 = 0;
        int i12 = 0;
        while (true) {
            cuakH3s9 = null;
            if (i12 >= size2) {
                break;
            }
            androidx.compose.ui.layout.QChIE25g qChIE25g = (androidx.compose.ui.layout.QChIE25g) list.get(i12);
            Object objOsx7Pl0E = qChIE25g.osx7Pl0E();
            W7Cnq5.MY3jR mY3jR = objOsx7Pl0E instanceof W7Cnq5.MY3jR ? (W7Cnq5.MY3jR) objOsx7Pl0E : null;
            if (mY3jR != null && mY3jR.zDWsfFRp()) {
                CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
                long jEszJ2B0a2 = fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1());
                Unit unit = Unit.INSTANCE;
                cuakH3s9Arr[i12] = cuakH3s9PIeOLUO0;
                jEszJ2B0a = jEszJ2B0a2;
            }
            i12++;
        }
        int size3 = list.size();
        for (int i13 = 0; i13 < size3; i13++) {
            androidx.compose.ui.layout.QChIE25g qChIE25g2 = (androidx.compose.ui.layout.QChIE25g) list.get(i13);
            if (cuakH3s9Arr[i13] == null) {
                cuakH3s9Arr[i13] = qChIE25g2.pIeOLUO0(j10);
            }
        }
        if (!qLaNltKD.nCkWf()) {
            if (size == 0) {
                cuakH3s10 = null;
            } else {
                cuakH3s10 = cuakH3s9Arr[0];
                int lastIndex2 = ArraysKt.getLastIndex(cuakH3s9Arr);
                if (lastIndex2 != 0) {
                    int iYeAakhkZ2 = cuakH3s10 != null ? cuakH3s10.yeAakhkZ() : 0;
                    ?? it3 = new IntRange(1, lastIndex2).iterator();
                    while (it3.hasNext()) {
                        CuakH3s9 cuakH3s12 = cuakH3s9Arr[it3.nextInt()];
                        int iYeAakhkZ3 = cuakH3s12 != null ? cuakH3s12.yeAakhkZ() : 0;
                        if (iYeAakhkZ2 < iYeAakhkZ3) {
                            cuakH3s10 = cuakH3s12;
                            iYeAakhkZ2 = iYeAakhkZ3;
                        }
                    }
                }
            }
            if (cuakH3s10 != null) {
                iYeAakhkZ = cuakH3s10.yeAakhkZ();
            } else {
                i10 = 0;
            }
            if (qLaNltKD.nCkWf()) {
                iSxIF4R3 = fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a);
            } else {
                if (size != 0) {
                    cuakH3s9 = cuakH3s9Arr[0];
                    lastIndex = ArraysKt.getLastIndex(cuakH3s9Arr);
                    if (lastIndex != 0) {
                        if (cuakH3s9 != null) {
                            iSxIF4R1 = cuakH3s9.sxIF4R1();
                        } else {
                            iSxIF4R1 = 0;
                        }
                        it2 = new IntRange(1, lastIndex).iterator();
                        while (it2.hasNext()) {
                            cuakH3s11 = cuakH3s9Arr[it2.nextInt()];
                            if (cuakH3s11 != null) {
                                iSxIF4R2 = cuakH3s11.sxIF4R1();
                            } else {
                                iSxIF4R2 = 0;
                            }
                            if (iSxIF4R1 < iSxIF4R2) {
                                cuakH3s9 = cuakH3s11;
                                iSxIF4R1 = iSxIF4R2;
                            }
                        }
                    }
                }
                if (cuakH3s9 != null) {
                    iSxIF4R3 = cuakH3s9.sxIF4R1();
                }
            }
            i11 = iSxIF4R3;
            if (!qLaNltKD.nCkWf()) {
                this.eszJ2B0a.uTIfLNK0(fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11));
            }
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i10, i11, null, new MY3jR(cuakH3s9Arr, this, i10, i11), 4, null);
        }
        iYeAakhkZ = fxz8mb.NUIvmoc.dUI84(jEszJ2B0a);
        i10 = iYeAakhkZ;
        if (qLaNltKD.nCkWf()) {
            iSxIF4R3 = fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a);
        } else {
            if (size != 0) {
                cuakH3s9 = cuakH3s9Arr[0];
                lastIndex = ArraysKt.getLastIndex(cuakH3s9Arr);
                if (lastIndex != 0) {
                    if (cuakH3s9 != null) {
                        iSxIF4R1 = cuakH3s9.sxIF4R1();
                    } else {
                        iSxIF4R1 = 0;
                    }
                    it2 = new IntRange(1, lastIndex).iterator();
                    while (it2.hasNext()) {
                        cuakH3s11 = cuakH3s9Arr[it2.nextInt()];
                        if (cuakH3s11 != null) {
                            iSxIF4R2 = cuakH3s11.sxIF4R1();
                        } else {
                            iSxIF4R2 = 0;
                        }
                        if (iSxIF4R1 < iSxIF4R2) {
                            cuakH3s9 = cuakH3s11;
                            iSxIF4R1 = iSxIF4R2;
                        }
                    }
                }
            }
            if (cuakH3s9 != null) {
                iSxIF4R3 = cuakH3s9.sxIF4R1();
            }
        }
        i11 = iSxIF4R3;
        if (!qLaNltKD.nCkWf()) {
            this.eszJ2B0a.uTIfLNK0(fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11));
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i10, i11, null, new MY3jR(cuakH3s9Arr, this, i10, i11), 4, null);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(0)).oFBLnx7(i10));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i11 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(i11)).oFBLnx7(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(0)).zgyCN88q(i10));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i11 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.Gyx10a) list.get(i11)).zgyCN88q(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
