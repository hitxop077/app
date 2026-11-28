package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.BgOcqi;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ long $childConstraints;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8.AAnYcst $horizontalAlignment;
        final /* synthetic */ androidx.compose.foundation.gestures.AliKj1I $orientation;
        final /* synthetic */ int $pageAvailableSize;
        final /* synthetic */ NUIvmoc $pagerItemProvider;
        final /* synthetic */ boolean $reverseLayout;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.RkdvoZ $this_measurePager;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 $verticalAlignment;
        final /* synthetic */ long $visualPageOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, long j10, NUIvmoc nUIvmoc, long j11, androidx.compose.foundation.gestures.AliKj1I aliKj1I, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, boolean z10, int i10) {
            super(1);
            this.$this_measurePager = rkdvoZ;
            this.$childConstraints = j10;
            this.$pagerItemProvider = nUIvmoc;
            this.$visualPageOffset = j11;
            this.$orientation = aliKj1I;
            this.$horizontalAlignment = aAnYcst;
            this.$verticalAlignment = interfaceC0503RFQ3AA8;
            this.$reverseLayout = z10;
            this.$pageAvailableSize = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final N1vNRFSd invoke(int i10) {
            androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ = this.$this_measurePager;
            return O5Z56VT6.dUI84(rkdvoZ, i10, this.$childConstraints, this.$pagerItemProvider, this.$visualPageOffset, this.$orientation, this.$horizontalAlignment, this.$verticalAlignment, rkdvoZ.getLayoutDirection(), this.$reverseLayout, this.$pageAvailableSize);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ FjjWA4N $placementScopeInvalidator;
        final /* synthetic */ List<N1vNRFSd> $positionedPages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List<N1vNRFSd> list, FjjWA4N fjjWA4N) {
            super(1);
            this.$positionedPages = list;
            this.$placementScopeInvalidator = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            List<N1vNRFSd> list = this.$positionedPages;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).oZ7qYn(mY3jR);
            }
            BgOcqi.eszJ2B0a(this.$placementScopeInvalidator);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ long $childConstraints;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8.AAnYcst $horizontalAlignment;
        final /* synthetic */ androidx.compose.foundation.gestures.AliKj1I $orientation;
        final /* synthetic */ int $pageAvailableSize;
        final /* synthetic */ NUIvmoc $pagerItemProvider;
        final /* synthetic */ boolean $reverseLayout;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.RkdvoZ $this_measurePager;
        final /* synthetic */ androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 $verticalAlignment;
        final /* synthetic */ long $visualPageOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, long j10, NUIvmoc nUIvmoc, long j11, androidx.compose.foundation.gestures.AliKj1I aliKj1I, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, boolean z10, int i10) {
            super(1);
            this.$this_measurePager = rkdvoZ;
            this.$childConstraints = j10;
            this.$pagerItemProvider = nUIvmoc;
            this.$visualPageOffset = j11;
            this.$orientation = aliKj1I;
            this.$horizontalAlignment = aAnYcst;
            this.$verticalAlignment = interfaceC0503RFQ3AA8;
            this.$reverseLayout = z10;
            this.$pageAvailableSize = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final N1vNRFSd invoke(int i10) {
            androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ = this.$this_measurePager;
            return O5Z56VT6.dUI84(rkdvoZ, i10, this.$childConstraints, this.$pagerItemProvider, this.$visualPageOffset, this.$orientation, this.$horizontalAlignment, this.$verticalAlignment, rkdvoZ.getLayoutDirection(), this.$reverseLayout, this.$pageAvailableSize);
        }
    }

    public static final N1vNRFSd aXYSYCVY(int i10, List list, int i11, int i12, int i13, androidx.compose.foundation.gestures.snapping.Lx1jI lx1jI, int i14) {
        Object obj;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj2;
            float f10 = -Math.abs(androidx.compose.foundation.gestures.snapping.Bv3FS.eszJ2B0a(i10, i11, i12, i13, n1vNRFSd.eszJ2B0a(), n1vNRFSd.getIndex(), lx1jI, i14));
            int lastIndex = CollectionsKt.getLastIndex(list);
            if (1 <= lastIndex) {
                int i15 = 1;
                while (true) {
                    Object obj3 = list.get(i15);
                    N1vNRFSd n1vNRFSd2 = (N1vNRFSd) obj3;
                    float f11 = -Math.abs(androidx.compose.foundation.gestures.snapping.Bv3FS.eszJ2B0a(i10, i11, i12, i13, n1vNRFSd2.eszJ2B0a(), n1vNRFSd2.getIndex(), lx1jI, i14));
                    if (Float.compare(f10, f11) < 0) {
                        f10 = f11;
                        obj2 = obj3;
                    }
                    if (i15 == lastIndex) {
                        break;
                    }
                    i15++;
                }
            }
            obj = obj2;
        }
        return (N1vNRFSd) obj;
    }

    public static final N1vNRFSd dUI84(androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, int i10, long j10, NUIvmoc nUIvmoc, long j11, androidx.compose.foundation.gestures.AliKj1I aliKj1I, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, fxz8mb.AXWzg4r aXWzg4r, boolean z10, int i11) {
        return new N1vNRFSd(i10, i11, rkdvoZ.yiLiUsMh(i10, j10), j11, nUIvmoc.getKey(i10), aliKj1I, aAnYcst, interfaceC0503RFQ3AA8, aXWzg4r, z10, null);
    }

    public static final List eLbhX59K(androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, List list, List list2, List list3, int i10, int i11, int i12, int i13, int i14, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, fxz8mb.LNd998w lNd998w, int i15, int i16) {
        int i17 = i14;
        int i18 = i16 + i15;
        int i19 = aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical ? i11 : i10;
        boolean z11 = i12 < Math.min(i19, i13);
        if (z11 && i17 != 0) {
            throw new IllegalStateException(("non-zero pagesScrollOffset=" + i17).toString());
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z11) {
            int size = list2.size();
            int i20 = i17;
            for (int i21 = 0; i21 < size; i21++) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) list2.get(i21);
                i20 -= i18;
                n1vNRFSd.rjljd6i(i20, i10, i11);
                arrayList.add(n1vNRFSd);
            }
            int size2 = list.size();
            for (int i22 = 0; i22 < size2; i22++) {
                N1vNRFSd n1vNRFSd2 = (N1vNRFSd) list.get(i22);
                n1vNRFSd2.rjljd6i(i17, i10, i11);
                arrayList.add(n1vNRFSd2);
                i17 += i18;
            }
            int size3 = list3.size();
            for (int i23 = 0; i23 < size3; i23++) {
                N1vNRFSd n1vNRFSd3 = (N1vNRFSd) list3.get(i23);
                n1vNRFSd3.rjljd6i(i17, i10, i11);
                arrayList.add(n1vNRFSd3);
                i17 += i18;
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("No extra pages");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i24 = 0; i24 < size4; i24++) {
                iArr[i24] = i16;
            }
            int[] iArr2 = new int[size4];
            for (int i25 = 0; i25 < size4; i25++) {
                iArr2[i25] = 0;
            }
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bELbhX59K = androidx.compose.foundation.layout.N1vNRFSd.MY3jR.eszJ2B0a.eLbhX59K(rkdvoZ.n84TFkA9(i15));
            if (aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical) {
                xbU7bELbhX59K.aXYSYCVY(lNd998w, i19, iArr, iArr2);
            } else {
                xbU7bELbhX59K.eLbhX59K(lNd998w, i19, iArr, fxz8mb.AXWzg4r.Ltr, iArr2);
            }
            IntProgression indices = ArraysKt.getIndices(iArr2);
            if (z10) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int iDUI84 = iArr2[first];
                    N1vNRFSd n1vNRFSd4 = (N1vNRFSd) list.get(zDWsfFRp(first, z10, size4));
                    if (z10) {
                        iDUI84 = (i19 - iDUI84) - n1vNRFSd4.dUI84();
                    }
                    n1vNRFSd4.rjljd6i(iDUI84, i10, i11);
                    arrayList.add(n1vNRFSd4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    public static final List ivfTYNl(int i10, int i11, int i12, List list, Function1 function1) {
        int iMin = Math.min(i12 + i10, i11 - 1);
        int i13 = i10 + 1;
        ArrayList arrayList = null;
        if (i13 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i13)));
                if (i13 == iMin) {
                    break;
                }
                i13++;
            }
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            int iIntValue = ((Number) list.get(i14)).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i11) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public static final JmXmcSi oZ7qYn(androidx.compose.foundation.lazy.layout.RkdvoZ rkdvoZ, int i10, NUIvmoc nUIvmoc, int i11, int i12, int i13, int i14, int i15, int i16, long j10, androidx.compose.foundation.gestures.AliKj1I aliKj1I, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst, boolean z10, long j11, int i17, int i18, List list, androidx.compose.foundation.gestures.snapping.Lx1jI lx1jI, FjjWA4N fjjWA4N, QLaNltKD qLaNltKD, Function3 function3) {
        int i19;
        int iMax;
        int i20;
        int i21;
        int i22;
        List arrayList;
        List arrayList2;
        List arrayList3;
        int i23;
        if (i12 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i17 + i14, 0);
        if (i10 <= 0) {
            return new JmXmcSi(CollectionsKt.emptyList(), i17, i14, i13, aliKj1I, -i12, i11 + i13, false, i18, null, null, 0.0f, 0, false, lx1jI, (O0DWnU) function3.invoke(Integer.valueOf(fxz8mb.AAnYcst.uYRSwDm(j10)), Integer.valueOf(fxz8mb.AAnYcst.uTIfLNK0(j10)), AAnYcst.INSTANCE), false, null, null, qLaNltKD, 393216, null);
        }
        androidx.compose.foundation.gestures.AliKj1I aliKj1I2 = aliKj1I;
        androidx.compose.foundation.gestures.AliKj1I aliKj1I3 = androidx.compose.foundation.gestures.AliKj1I.Vertical;
        long jAXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, aliKj1I2 == aliKj1I3 ? fxz8mb.AAnYcst.q1ORKN(j10) : i17, 0, aliKj1I2 != aliKj1I3 ? fxz8mb.AAnYcst.qLLw0g(j10) : i17, 5, null);
        int i24 = i15;
        int i25 = i16;
        while (i24 > 0 && i25 > 0) {
            i24--;
            i25 -= iCoerceAtLeast;
        }
        int i26 = i25 * (-1);
        if (i24 >= i10) {
            i24 = i10 - 1;
            i26 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i27 = -i12;
        int i28 = (i14 < 0 ? i14 : 0) + i27;
        int i29 = i26 + i28;
        int iMax2 = 0;
        while (i29 < 0 && i24 > 0) {
            int i30 = i24 - 1;
            N1vNRFSd n1vNRFSdDUI84 = dUI84(rkdvoZ, i30, jAXYSYCVY, nUIvmoc, j11, aliKj1I2, aAnYcst, interfaceC0503RFQ3AA8, rkdvoZ.getLayoutDirection(), z10, i17);
            arrayDeque.add(0, n1vNRFSdDUI84);
            iMax2 = Math.max(iMax2, n1vNRFSdDUI84.eLbhX59K());
            i29 += iCoerceAtLeast;
            i28 = i28;
            i24 = i30;
            aliKj1I2 = aliKj1I;
        }
        int i31 = i28;
        int i32 = iMax2;
        if (i29 < i31) {
            i29 = i31;
        }
        int i33 = i29 - i31;
        int i34 = i11 + i13;
        int i35 = i24;
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i34, 0);
        int i36 = -i33;
        int i37 = i35;
        int i38 = 0;
        boolean z11 = false;
        while (i38 < arrayDeque.size()) {
            if (i36 >= iCoerceAtLeast2) {
                arrayDeque.remove(i38);
                z11 = true;
            } else {
                i37++;
                i36 += iCoerceAtLeast;
                i38++;
            }
        }
        int iMax3 = i32;
        int i39 = i37;
        boolean z12 = z11;
        int i40 = i33;
        while (i39 < i10 && (i36 < iCoerceAtLeast2 || i36 <= 0 || arrayDeque.isEmpty())) {
            int i41 = iCoerceAtLeast2;
            int i42 = i39;
            N1vNRFSd n1vNRFSdDUI85 = dUI84(rkdvoZ, i42, jAXYSYCVY, nUIvmoc, j11, aliKj1I, aAnYcst, interfaceC0503RFQ3AA8, rkdvoZ.getLayoutDirection(), z10, i17);
            int i43 = i40;
            int i44 = i10 - 1;
            i36 += i42 == i44 ? i17 : iCoerceAtLeast;
            if (i36 > i31 || i42 == i44) {
                iMax3 = Math.max(iMax3, n1vNRFSdDUI85.eLbhX59K());
                arrayDeque.add(n1vNRFSdDUI85);
                i23 = i35;
                i40 = i43;
            } else {
                i23 = i42 + 1;
                i40 = i43 - iCoerceAtLeast;
                z12 = true;
            }
            i39 = i42 + 1;
            i35 = i23;
            iCoerceAtLeast2 = i41;
        }
        int i45 = i40;
        if (i36 < i11) {
            int i46 = i11 - i36;
            i20 = i45 - i46;
            i36 += i46;
            iMax = iMax3;
            i21 = i35;
            while (i20 < i12 && i21 > 0) {
                int i47 = i21 - 1;
                N1vNRFSd n1vNRFSdDUI86 = dUI84(rkdvoZ, i47, jAXYSYCVY, nUIvmoc, j11, aliKj1I, aAnYcst, interfaceC0503RFQ3AA8, rkdvoZ.getLayoutDirection(), z10, i17);
                arrayDeque.add(0, n1vNRFSdDUI86);
                iMax = Math.max(iMax, n1vNRFSdDUI86.eLbhX59K());
                i20 += iCoerceAtLeast;
                i39 = i39;
                i21 = i47;
            }
            i19 = i39;
            if (i20 < 0) {
                i36 += i20;
                i20 = 0;
            }
        } else {
            i19 = i39;
            iMax = iMax3;
            i20 = i45;
            i21 = i35;
        }
        if (i20 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        int i48 = iMax;
        int i49 = -i20;
        N1vNRFSd n1vNRFSd = (N1vNRFSd) arrayDeque.first();
        if (i12 > 0 || i14 < 0) {
            int size = arrayDeque.size();
            i22 = i49;
            int i50 = 0;
            while (i50 < size && i20 != 0 && iCoerceAtLeast <= i20 && i50 != CollectionsKt.getLastIndex(arrayDeque)) {
                i20 -= iCoerceAtLeast;
                i50++;
                n1vNRFSd = (N1vNRFSd) arrayDeque.get(i50);
            }
        } else {
            i22 = i49;
        }
        int i51 = i20;
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        List listOsx7Pl0E = osx7Pl0E(i21, i18, list, new LNd998w(rkdvoZ, jAXYSYCVY, nUIvmoc, j11, aliKj1I, aAnYcst, interfaceC0503RFQ3AA8, z10, i17));
        int size2 = listOsx7Pl0E.size();
        int iMax4 = i48;
        int i52 = 0;
        while (i52 < size2) {
            iMax4 = Math.max(iMax4, ((N1vNRFSd) listOsx7Pl0E.get(i52)).eLbhX59K());
            i52++;
            listOsx7Pl0E = listOsx7Pl0E;
        }
        List list2 = listOsx7Pl0E;
        List listIvfTYNl = ivfTYNl(((N1vNRFSd) arrayDeque.last()).getIndex(), i10, i18, list, new RFQ3AA8(rkdvoZ, jAXYSYCVY, nUIvmoc, j11, aliKj1I, aAnYcst, interfaceC0503RFQ3AA8, z10, i17));
        int size3 = listIvfTYNl.size();
        for (int i53 = 0; i53 < size3; i53++) {
            iMax4 = Math.max(iMax4, ((N1vNRFSd) listIvfTYNl.get(i53)).eLbhX59K());
        }
        boolean z13 = Intrinsics.areEqual(n1vNRFSd2, arrayDeque.first()) && list2.isEmpty() && listIvfTYNl.isEmpty();
        androidx.compose.foundation.gestures.AliKj1I aliKj1I4 = androidx.compose.foundation.gestures.AliKj1I.Vertical;
        int iRjljd6i = fxz8mb.RFQ3AA8.rjljd6i(j10, aliKj1I == aliKj1I4 ? iMax4 : i36);
        if (aliKj1I == aliKj1I4) {
            iMax4 = i36;
        }
        int iOZ7qYn = fxz8mb.RFQ3AA8.oZ7qYn(j10, iMax4);
        int i54 = i19;
        int i55 = i36;
        List listELbhX59K = eLbhX59K(rkdvoZ, arrayDeque, list2, listIvfTYNl, iRjljd6i, iOZ7qYn, i55, i11, i22, aliKj1I, z10, rkdvoZ, i14, i17);
        if (z13) {
            arrayList = listELbhX59K;
        } else {
            arrayList = new ArrayList(listELbhX59K.size());
            int size4 = listELbhX59K.size();
            int i56 = 0;
            while (i56 < size4) {
                Object obj = listELbhX59K.get(i56);
                N1vNRFSd n1vNRFSd3 = (N1vNRFSd) obj;
                N1vNRFSd n1vNRFSd4 = n1vNRFSd2;
                int i57 = i54;
                if (n1vNRFSd3.getIndex() >= ((N1vNRFSd) arrayDeque.first()).getIndex() && n1vNRFSd3.getIndex() <= ((N1vNRFSd) arrayDeque.last()).getIndex()) {
                    arrayList.add(obj);
                }
                i56++;
                i54 = i57;
                n1vNRFSd2 = n1vNRFSd4;
            }
        }
        N1vNRFSd n1vNRFSd5 = n1vNRFSd2;
        int i58 = i54;
        if (list2.isEmpty()) {
            arrayList2 = CollectionsKt.emptyList();
        } else {
            arrayList2 = new ArrayList(listELbhX59K.size());
            int size5 = listELbhX59K.size();
            for (int i59 = 0; i59 < size5; i59++) {
                Object obj2 = listELbhX59K.get(i59);
                if (((N1vNRFSd) obj2).getIndex() < ((N1vNRFSd) arrayDeque.first()).getIndex()) {
                    arrayList2.add(obj2);
                }
            }
        }
        List list3 = arrayList2;
        if (listIvfTYNl.isEmpty()) {
            arrayList3 = CollectionsKt.emptyList();
        } else {
            arrayList3 = new ArrayList(listELbhX59K.size());
            int size6 = listELbhX59K.size();
            for (int i60 = 0; i60 < size6; i60++) {
                Object obj3 = listELbhX59K.get(i60);
                if (((N1vNRFSd) obj3).getIndex() > ((N1vNRFSd) arrayDeque.last()).getIndex()) {
                    arrayList3.add(obj3);
                }
            }
        }
        List list4 = arrayList3;
        N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY(aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical ? iOZ7qYn : iRjljd6i, arrayList, i12, i13, iCoerceAtLeast, lx1jI, i10);
        return new JmXmcSi(arrayList, i17, i14, i13, aliKj1I, i27, i34, z10, i18, n1vNRFSd5, n1vNRFSdAXYSYCVY, 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x041e: RETURN 
              (wrap androidx.compose.foundation.pager.JmXmcSi:0x041b: CONSTRUCTOR 
              (r1v9 'arrayList' java.util.List)
              (r49v0 'i17' int)
              (r38v0 'i14' int)
              (r37v0 'i13' int)
              (r43v0 'aliKj1I' androidx.compose.foundation.gestures.AliKj1I)
              (r13v0 'i27' int)
              (r4v1 'i34' int)
              (r46v0 'z10' boolean)
              (r50v0 'i18' int)
              (r17v4 'n1vNRFSd5' androidx.compose.foundation.pager.N1vNRFSd)
              (r14v10 'n1vNRFSdAXYSYCVY' androidx.compose.foundation.pager.N1vNRFSd)
              (wrap float:?: TERNARY null = ((r4v18 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])) ? (0.0f float) : (wrap ??:0x03d5: INVOKE 
              (wrap float:0x03d0: ARITH (wrap int:0x03cd: ARITH (wrap int:0x03bc: INVOKE 
              (r52v0 'lx1jI' androidx.compose.foundation.gestures.snapping.Lx1jI A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
              (r35v0 'i11' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
              (r49v0 'i17' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
              (r36v0 'i12' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
              (r37v0 'i13' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
              (wrap int:?: TERNARY null = ((r14v10 'n1vNRFSdAXYSYCVY' androidx.compose.foundation.pager.N1vNRFSd) != (null androidx.compose.foundation.pager.N1vNRFSd)) ? (wrap ??:0x039e: INVOKE (r14v10 'n1vNRFSdAXYSYCVY' androidx.compose.foundation.pager.N1vNRFSd) VIRTUAL call: androidx.compose.foundation.pager.N1vNRFSd.getIndex():int A[MD:():int (m), WRAPPED] (LINE:70)) : (0 int))
              (r33v0 'i10' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
             INTERFACE call: androidx.compose.foundation.gestures.snapping.Lx1jI.eszJ2B0a(int, int, int, int, int, int):int A[MD:(int, int, int, int, int, int):int (m), WRAPPED] (LINE:71)) - (wrap int:?: TERNARY null = ((r14v10 'n1vNRFSdAXYSYCVY' androidx.compose.foundation.pager.N1vNRFSd) != (null androidx.compose.foundation.pager.N1vNRFSd)) ? (wrap ??:0x03c2: INVOKE (r14v10 'n1vNRFSdAXYSYCVY' androidx.compose.foundation.pager.N1vNRFSd) VIRTUAL call: androidx.compose.foundation.pager.N1vNRFSd.eszJ2B0a():int A[MD:():int (m), WRAPPED] (LINE:72)) : (0 int)) A[WRAPPED] (LINE:72)) / (r5v1 'iCoerceAtLeast' int) A[WRAPPED])
              (-0.5f float)
              (0.5f float)
             STATIC call: kotlin.ranges.RangesKt.coerceIn(float, float, float):float A[MD:(float, float, float):float (m), WRAPPED] (LINE:73)))
              (r31v0 'i51' int)
              (wrap boolean:?: TERNARY null = (((r34v2 'i58' int) < (r33v0 'i10' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) || (r13v1 'i55' int) > (r35v0 'i11' int A[IMMUTABLE_TYPE, METHOD_ARGUMENT]))) ? true : false)
              (r52v0 'lx1jI' androidx.compose.foundation.gestures.snapping.Lx1jI)
              (wrap androidx.compose.ui.layout.O0DWnU:0x03ec: CHECK_CAST (androidx.compose.ui.layout.O0DWnU) (wrap java.lang.Object:0x03e8: INVOKE 
              (r55v0 'function3' kotlin.jvm.functions.Function3)
              (wrap java.lang.Integer:0x03d9: INVOKE (r15v18 'iRjljd6i' int) STATIC call: java.lang.Integer.valueOf(int):java.lang.Integer A[MD:(int):java.lang.Integer (c), WRAPPED] (LINE:74))
              (wrap java.lang.Integer:0x03dd: INVOKE (r3v3 'iOZ7qYn' int) STATIC call: java.lang.Integer.valueOf(int):java.lang.Integer A[MD:(int):java.lang.Integer (c), WRAPPED])
              (wrap androidx.compose.foundation.pager.O5Z56VT6$MY3jR:0x03e5: CONSTRUCTOR (r7v6 'listELbhX59K' java.util.List), (r53v0 'fjjWA4N' androidx.compose.runtime.FjjWA4N) A[MD:(java.util.List<androidx.compose.foundation.pager.N1vNRFSd>, androidx.compose.runtime.FjjWA4N):void (m), WRAPPED] call: androidx.compose.foundation.pager.O5Z56VT6.MY3jR.<init>(java.util.List, androidx.compose.runtime.FjjWA4N):void type: CONSTRUCTOR)
             INTERFACE call: kotlin.jvm.functions.Function3.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(P1, P2, P3):R (m), WRAPPED] (LINE:74)))
              (r30v1 'z12' boolean)
              (r18v5 'list3' java.util.List)
              (r19v6 'list4' java.util.List)
              (r54v0 'qLaNltKD' kotlinx.coroutines.QLaNltKD)
             A[MD:(java.util.List, int, int, int, androidx.compose.foundation.gestures.AliKj1I, int, int, boolean, int, androidx.compose.foundation.pager.N1vNRFSd, androidx.compose.foundation.pager.N1vNRFSd, float, int, boolean, androidx.compose.foundation.gestures.snapping.Lx1jI, androidx.compose.ui.layout.O0DWnU, boolean, java.util.List, java.util.List, kotlinx.coroutines.QLaNltKD):void (m), WRAPPED] (LINE:75) call: androidx.compose.foundation.pager.JmXmcSi.<init>(java.util.List, int, int, int, androidx.compose.foundation.gestures.AliKj1I, int, int, boolean, int, androidx.compose.foundation.pager.N1vNRFSd, androidx.compose.foundation.pager.N1vNRFSd, float, int, boolean, androidx.compose.foundation.gestures.snapping.Lx1jI, androidx.compose.ui.layout.O0DWnU, boolean, java.util.List, java.util.List, kotlinx.coroutines.QLaNltKD):void type: CONSTRUCTOR)
             (LINE:75) in method: androidx.compose.foundation.pager.O5Z56VT6.oZ7qYn(androidx.compose.foundation.lazy.layout.RkdvoZ, int, androidx.compose.foundation.pager.NUIvmoc, int, int, int, int, int, int, long, androidx.compose.foundation.gestures.AliKj1I, androidx.compose.ui.RFQ3AA8$RFQ3AA8, androidx.compose.ui.RFQ3AA8$AAnYcst, boolean, long, int, int, java.util.List, androidx.compose.foundation.gestures.snapping.Lx1jI, androidx.compose.runtime.FjjWA4N, kotlinx.coroutines.QLaNltKD, kotlin.jvm.functions.Function3):androidx.compose.foundation.pager.JmXmcSi, file: classes7.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v18 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 1079
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.O5Z56VT6.oZ7qYn(androidx.compose.foundation.lazy.layout.RkdvoZ, int, androidx.compose.foundation.pager.NUIvmoc, int, int, int, int, int, int, long, androidx.compose.foundation.gestures.AliKj1I, androidx.compose.ui.RFQ3AA8$RFQ3AA8, androidx.compose.ui.RFQ3AA8$AAnYcst, boolean, long, int, int, java.util.List, androidx.compose.foundation.gestures.snapping.Lx1jI, androidx.compose.runtime.FjjWA4N, kotlinx.coroutines.QLaNltKD, kotlin.jvm.functions.Function3):androidx.compose.foundation.pager.JmXmcSi");
    }

    public static final List osx7Pl0E(int i10, int i11, List list, Function1 function1) {
        int iMax = Math.max(0, i10 - i11);
        int i12 = i10 - 1;
        ArrayList arrayList = null;
        if (iMax <= i12) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i12)));
                if (i12 == iMax) {
                    break;
                }
                i12--;
            }
        }
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            int iIntValue = ((Number) list.get(i13)).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public static final int zDWsfFRp(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }
}
