package androidx.compose.animation;

import androidx.compose.ui.layout.CuakH3s9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements androidx.compose.ui.layout.UvR31Td {
    public boolean aXYSYCVY;
    public final Lx1jI eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ List<CuakH3s9> $placeables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(List<? extends CuakH3s9> list) {
            super(1);
            this.$placeables = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            List<CuakH3s9> list = this.$placeables;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                CuakH3s9.MY3jR.rjljd6i(mY3jR, list.get(i10), 0, 0, 0.0f, 4, null);
            }
        }
    }

    public GU39Hcg(Lx1jI lx1jI) {
        this.eszJ2B0a = lx1jI;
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

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((androidx.compose.ui.layout.QChIE25g) list.get(i10)).pIeOLUO0(j10));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int iYeAakhkZ = ((CuakH3s9) obj).yeAakhkZ();
            int lastIndex = CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex) {
                int i11 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i11);
                    int iYeAakhkZ2 = ((CuakH3s9) obj3).yeAakhkZ();
                    if (iYeAakhkZ < iYeAakhkZ2) {
                        obj = obj3;
                        iYeAakhkZ = iYeAakhkZ2;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            obj = null;
        }
        CuakH3s9 cuakH3s9 = (CuakH3s9) obj;
        int iYeAakhkZ3 = cuakH3s9 != null ? cuakH3s9.yeAakhkZ() : 0;
        if (!arrayList.isEmpty()) {
            Object obj4 = arrayList.get(0);
            int iSxIF4R1 = ((CuakH3s9) obj4).sxIF4R1();
            int lastIndex2 = CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex2) {
                int i12 = 1;
                while (true) {
                    Object obj5 = arrayList.get(i12);
                    int iSxIF4R2 = ((CuakH3s9) obj5).sxIF4R1();
                    if (iSxIF4R1 < iSxIF4R2) {
                        obj4 = obj5;
                        iSxIF4R1 = iSxIF4R2;
                    }
                    if (i12 == lastIndex2) {
                        break;
                    }
                    i12++;
                }
            }
            obj2 = obj4;
        }
        CuakH3s9 cuakH3s10 = (CuakH3s9) obj2;
        int iSxIF4R3 = cuakH3s10 != null ? cuakH3s10.sxIF4R1() : 0;
        if (qLaNltKD.nCkWf()) {
            this.aXYSYCVY = true;
            this.eszJ2B0a.zDWsfFRp().setValue(fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.O5Z56VT6.eszJ2B0a(iYeAakhkZ3, iSxIF4R3)));
        } else if (!this.aXYSYCVY) {
            this.eszJ2B0a.zDWsfFRp().setValue(fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.O5Z56VT6.eszJ2B0a(iYeAakhkZ3, iSxIF4R3)));
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iYeAakhkZ3, iSxIF4R3, null, new MY3jR(arrayList), 4, null);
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
