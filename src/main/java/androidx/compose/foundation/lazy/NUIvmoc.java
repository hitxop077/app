package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.BgOcqi;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.Uax1Qkb;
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
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class NUIvmoc {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ AXWzg4r $headerItem;
        final /* synthetic */ boolean $isLookingAhead;
        final /* synthetic */ FjjWA4N $placementScopeInvalidator;
        final /* synthetic */ List<AXWzg4r> $positionedItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List<AXWzg4r> list, AXWzg4r aXWzg4r, boolean z10, FjjWA4N fjjWA4N) {
            super(1);
            this.$positionedItems = list;
            this.$headerItem = aXWzg4r;
            this.$isLookingAhead = z10;
            this.$placementScopeInvalidator = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            List<AXWzg4r> list = this.$positionedItems;
            AXWzg4r aXWzg4r = this.$headerItem;
            boolean z10 = this.$isLookingAhead;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                AXWzg4r aXWzg4r2 = list.get(i10);
                if (aXWzg4r2 != aXWzg4r) {
                    aXWzg4r2.jAM6dcNA(mY3jR, z10);
                }
            }
            AXWzg4r aXWzg4r3 = this.$headerItem;
            if (aXWzg4r3 != null) {
                aXWzg4r3.jAM6dcNA(mY3jR, this.$isLookingAhead);
            }
            BgOcqi.eszJ2B0a(this.$placementScopeInvalidator);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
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

    public static final int aXYSYCVY(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    public static final List eLbhX59K(List list, JmXmcSi jmXmcSi, int i10, int i11, List list2, float f10, boolean z10, Gyx10a gyx10a) {
        ArrayList arrayList;
        Bv3FS bv3FS;
        AXWzg4r aXWzg4r;
        Object obj;
        int iQLLw0g;
        Object obj2;
        int index;
        int iMin;
        AXWzg4r aXWzg4r2;
        Object obj3;
        int i12 = i10 - 1;
        int iMin2 = Math.min(((AXWzg4r) CollectionsKt.last(list)).getIndex() + i11, i12);
        int index2 = ((AXWzg4r) CollectionsKt.last(list)).getIndex() + 1;
        if (index2 <= iMin2) {
            int i13 = index2;
            arrayList = null;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(JmXmcSi.ivfTYNl(jmXmcSi, i13, 0L, 2, null));
                if (i13 == iMin2) {
                    break;
                }
                i13++;
            }
        } else {
            arrayList = null;
        }
        if (z10 && gyx10a != null && !gyx10a.rjljd6i().isEmpty()) {
            List listRjljd6i = gyx10a.rjljd6i();
            int size = listRjljd6i.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    bv3FS = null;
                    break;
                }
                if (((Bv3FS) listRjljd6i.get(size)).getIndex() > iMin2 && (size == 0 || ((Bv3FS) listRjljd6i.get(size - 1)).getIndex() <= iMin2)) {
                    bv3FS = (Bv3FS) listRjljd6i.get(size);
                    break;
                }
            }
            Bv3FS bv3FS2 = (Bv3FS) CollectionsKt.last(gyx10a.rjljd6i());
            if (bv3FS != null && (index = bv3FS.getIndex()) <= (iMin = Math.min(bv3FS2.getIndex(), i12))) {
                int i14 = index;
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                obj3 = null;
                                break;
                            }
                            obj3 = arrayList.get(i15);
                            if (((AXWzg4r) obj3).getIndex() == i14) {
                                break;
                            }
                            i15++;
                        }
                        aXWzg4r2 = (AXWzg4r) obj3;
                    } else {
                        aXWzg4r2 = null;
                    }
                    if (aXWzg4r2 == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(JmXmcSi.ivfTYNl(jmXmcSi, i14, 0L, 2, null));
                    }
                    if (i14 == iMin) {
                        break;
                    }
                    i14++;
                }
            }
            float fIvfTYNl = ((gyx10a.ivfTYNl() - bv3FS2.eszJ2B0a()) - bv3FS2.aXYSYCVY()) - f10;
            if (fIvfTYNl > 0.0f) {
                int index3 = bv3FS2.getIndex() + 1;
                int i16 = 0;
                while (index3 < i10 && i16 < fIvfTYNl) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= size3) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list.get(i17);
                            if (((AXWzg4r) obj2).getIndex() == index3) {
                                break;
                            }
                            i17++;
                        }
                        aXWzg4r = (AXWzg4r) obj2;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size4) {
                                obj = null;
                                break;
                            }
                            obj = arrayList.get(i18);
                            if (((AXWzg4r) obj).getIndex() == index3) {
                                break;
                            }
                            i18++;
                        }
                        aXWzg4r = (AXWzg4r) obj;
                    } else {
                        aXWzg4r = null;
                    }
                    if (aXWzg4r != null) {
                        index3++;
                        iQLLw0g = aXWzg4r.qLLw0g();
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(JmXmcSi.ivfTYNl(jmXmcSi, index3, 0L, 2, null));
                        index3++;
                        iQLLw0g = ((AXWzg4r) CollectionsKt.last((List) arrayList)).qLLw0g();
                    }
                    i16 += iQLLw0g;
                }
            }
        }
        if (arrayList != null && ((AXWzg4r) CollectionsKt.last((List) arrayList)).getIndex() > iMin2) {
            iMin2 = ((AXWzg4r) CollectionsKt.last((List) arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i19 = 0; i19 < size5; i19++) {
            int iIntValue = ((Number) list2.get(i19)).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(JmXmcSi.ivfTYNl(jmXmcSi, iIntValue, 0L, 2, null));
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public static final List eszJ2B0a(List list, List list2, List list3, int i10, int i11, int i12, int i13, int i14, boolean z10, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRy, androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSd, boolean z11, fxz8mb.LNd998w lNd998w) {
        int i15 = z10 ? i11 : i10;
        boolean z12 = i12 < Math.min(i15, i13);
        if (z12 && i14 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset");
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z12) {
            int size = list2.size();
            int iQLLw0g = i14;
            for (int i16 = 0; i16 < size; i16++) {
                AXWzg4r aXWzg4r = (AXWzg4r) list2.get(i16);
                iQLLw0g -= aXWzg4r.qLLw0g();
                aXWzg4r.rtsRj(iQLLw0g, i10, i11);
                arrayList.add(aXWzg4r);
            }
            int size2 = list.size();
            int iQLLw0g2 = i14;
            for (int i17 = 0; i17 < size2; i17++) {
                AXWzg4r aXWzg4r2 = (AXWzg4r) list.get(i17);
                aXWzg4r2.rtsRj(iQLLw0g2, i10, i11);
                arrayList.add(aXWzg4r2);
                iQLLw0g2 += aXWzg4r2.qLLw0g();
            }
            int size3 = list3.size();
            for (int i18 = 0; i18 < size3; i18++) {
                AXWzg4r aXWzg4r3 = (AXWzg4r) list3.get(i18);
                aXWzg4r3.rtsRj(iQLLw0g2, i10, i11);
                arrayList.add(aXWzg4r3);
                iQLLw0g2 += aXWzg4r3.qLLw0g();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no extra items");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i19 = 0; i19 < size4; i19++) {
                iArr[i19] = ((AXWzg4r) list.get(aXYSYCVY(i19, z11, size4))).aXYSYCVY();
            }
            int[] iArr2 = new int[size4];
            for (int i20 = 0; i20 < size4; i20++) {
                iArr2[i20] = 0;
            }
            if (z10) {
                if (vVpVRy == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                vVpVRy.aXYSYCVY(lNd998w, i15, iArr, iArr2);
            } else {
                if (interfaceC0355N1vNRFSd == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                }
                interfaceC0355N1vNRFSd.eLbhX59K(lNd998w, i15, iArr, fxz8mb.AXWzg4r.Ltr, iArr2);
            }
            IntProgression indices = ArraysKt.getIndices(iArr2);
            if (z11) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int iAXYSYCVY = iArr2[first];
                    AXWzg4r aXWzg4r4 = (AXWzg4r) list.get(aXYSYCVY(first, z11, size4));
                    if (z11) {
                        iAXYSYCVY = (i15 - iAXYSYCVY) - aXWzg4r4.aXYSYCVY();
                    }
                    aXWzg4r4.rtsRj(iAXYSYCVY, i10, i11);
                    arrayList.add(aXWzg4r4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0375  */
    public static final O5Z56VT6 ivfTYNl(int i10, JmXmcSi jmXmcSi, int i11, int i12, int i13, int i14, int i15, int i16, float f10, long j10, boolean z10, List list, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRy, androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSd, boolean z11, fxz8mb.LNd998w lNd998w, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i17, List list2, boolean z12, boolean z13, Gyx10a gyx10a, QLaNltKD qLaNltKD, FjjWA4N fjjWA4N, Uax1Qkb uax1Qkb, Function3 function3) {
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        List list3;
        int i28;
        int i29 = i12;
        if (i29 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding");
        }
        if (i10 <= 0) {
            int iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j10);
            int iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
            lazyLayoutItemAnimator.uTIfLNK0(0, iUYRSwDm, iUTIfLNK0, new ArrayList(), jmXmcSi.dUI84(), jmXmcSi, z10, z13, 1, z12, 0, 0, qLaNltKD, uax1Qkb);
            if (!z13) {
                long jRjljd6i = lazyLayoutItemAnimator.rjljd6i();
                if (!fxz8mb.NUIvmoc.ivfTYNl(jRjljd6i, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
                    iUYRSwDm = fxz8mb.RFQ3AA8.rjljd6i(j10, fxz8mb.NUIvmoc.dUI84(jRjljd6i));
                    iUTIfLNK0 = fxz8mb.RFQ3AA8.oZ7qYn(j10, fxz8mb.NUIvmoc.osx7Pl0E(jRjljd6i));
                }
            }
            return new O5Z56VT6(null, 0, false, 0.0f, (O0DWnU) function3.invoke(Integer.valueOf(iUYRSwDm), Integer.valueOf(iUTIfLNK0), MY3jR.INSTANCE), 0.0f, false, qLaNltKD, lNd998w, jmXmcSi.osx7Pl0E(), CollectionsKt.emptyList(), -i29, i11 + i13, 0, z11, z10 ? androidx.compose.foundation.gestures.AliKj1I.Vertical : androidx.compose.foundation.gestures.AliKj1I.Horizontal, i13, i14, null);
        }
        int i30 = i15;
        if (i30 >= i10) {
            i30 = i10 - 1;
            i18 = 0;
        } else {
            i18 = i16;
        }
        int iRound = Math.round(f10);
        int i31 = i18 - iRound;
        if (i30 == 0 && i31 < 0) {
            iRound += i31;
            i31 = 0;
        }
        int i32 = iRound;
        ArrayDeque arrayDeque = new ArrayDeque();
        int i33 = -i29;
        int i34 = (i14 < 0 ? i14 : 0) + i33;
        int iQLLw0g = i31 + i34;
        int iMax = 0;
        while (iQLLw0g < 0 && i30 > 0) {
            int i35 = i30 - 1;
            int i36 = i34;
            AXWzg4r aXWzg4rIvfTYNl = JmXmcSi.ivfTYNl(jmXmcSi, i35, 0L, 2, null);
            arrayDeque.add(0, aXWzg4rIvfTYNl);
            iMax = Math.max(iMax, aXWzg4rIvfTYNl.zPJpxWz());
            iQLLw0g = aXWzg4rIvfTYNl.qLLw0g() + iQLLw0g;
            i30 = i35;
            i34 = i36;
            i33 = i33;
            i32 = i32;
        }
        int i37 = iMax;
        int i38 = i32;
        int i39 = i33;
        int i40 = iQLLw0g;
        int i41 = i34;
        if (i40 < i41) {
            i20 = i38 + i40;
            i19 = i41;
        } else {
            i19 = i40;
            i20 = i38;
        }
        int i42 = i19 - i41;
        int i43 = i11 + i13;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i43, 0);
        int iQLLw0g2 = -i42;
        int i44 = i30;
        int i45 = 0;
        boolean z14 = false;
        while (i45 < arrayDeque.size()) {
            if (iQLLw0g2 >= iCoerceAtLeast) {
                arrayDeque.remove(i45);
                z14 = true;
            } else {
                i44++;
                iQLLw0g2 += ((AXWzg4r) arrayDeque.get(i45)).qLLw0g();
                i45++;
            }
        }
        int i46 = i30;
        int i47 = i37;
        int iQLLw0g3 = i42;
        int i48 = iQLLw0g2;
        boolean z15 = z14;
        int i49 = i43;
        int i50 = i44;
        while (i50 < i10 && (i48 < iCoerceAtLeast || i48 <= 0 || arrayDeque.isEmpty())) {
            int i51 = i49;
            int i52 = i48;
            int i53 = iCoerceAtLeast;
            int i54 = i46;
            int i55 = iQLLw0g3;
            int i56 = i47;
            AXWzg4r aXWzg4rIvfTYNl2 = JmXmcSi.ivfTYNl(jmXmcSi, i50, 0L, 2, null);
            int i57 = i50;
            int iQLLw0g4 = aXWzg4rIvfTYNl2.qLLw0g() + i52;
            if (iQLLw0g4 > i41 || i57 == i10 - 1) {
                int iMax2 = Math.max(i56, aXWzg4rIvfTYNl2.zPJpxWz());
                arrayDeque.add(aXWzg4rIvfTYNl2);
                iQLLw0g3 = i55;
                i56 = iMax2;
                i28 = i54;
            } else {
                i28 = i57 + 1;
                iQLLw0g3 = i55 - aXWzg4rIvfTYNl2.qLLw0g();
                z15 = true;
            }
            i48 = iQLLw0g4;
            i49 = i51;
            i50 = i57 + 1;
            i47 = i56;
            i46 = i28;
            iCoerceAtLeast = i53;
        }
        int i58 = i49;
        int i59 = i46;
        int i60 = iQLLw0g3;
        int iMax3 = i47;
        int i61 = i50;
        int i62 = i48;
        if (i62 < i11) {
            int i63 = i11 - i62;
            int i64 = i62 + i63;
            int iQLLw0g5 = i60 - i63;
            i23 = i59;
            while (iQLLw0g5 < i29 && i23 > 0) {
                i23--;
                int i65 = iQLLw0g5;
                AXWzg4r aXWzg4rIvfTYNl3 = JmXmcSi.ivfTYNl(jmXmcSi, i23, 0L, 2, null);
                arrayDeque.add(0, aXWzg4rIvfTYNl3);
                iMax3 = Math.max(iMax3, aXWzg4rIvfTYNl3.zPJpxWz());
                iQLLw0g5 = i65 + aXWzg4rIvfTYNl3.qLLw0g();
                i61 = i61;
                i29 = i12;
            }
            i21 = i61;
            int i66 = iQLLw0g5;
            i22 = 0;
            i24 = i63 + i20;
            if (i66 < 0) {
                i24 += i66;
                int i67 = i64 + i66;
                i26 = 0;
                i25 = i67;
            } else {
                i25 = i64;
                i26 = i66;
            }
        } else {
            i21 = i61;
            i22 = 0;
            i23 = i59;
            i24 = i20;
            i25 = i62;
            i26 = i60;
        }
        float f11 = (MathKt.getSign(Math.round(f10)) != MathKt.getSign(i24) || Math.abs(Math.round(f10)) < Math.abs(i24)) ? f10 : i24;
        float f12 = f10 - f11;
        float f13 = 0.0f;
        if (z13 && i24 > i20 && f12 <= 0.0f) {
            f13 = (i24 - i20) + f12;
        }
        float f14 = f13;
        if (i26 < 0) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
        }
        int i68 = -i26;
        AXWzg4r aXWzg4r = (AXWzg4r) arrayDeque.first();
        if (i12 > 0 || i14 < 0) {
            int size = arrayDeque.size();
            int i69 = i22;
            while (i69 < size) {
                int iQLLw0g6 = ((AXWzg4r) arrayDeque.get(i69)).qLLw0g();
                if (i26 == 0 || iQLLw0g6 > i26 || i69 == CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i26 -= iQLLw0g6;
                i69++;
                aXWzg4r = (AXWzg4r) arrayDeque.get(i69);
            }
        }
        JmXmcSi jmXmcSi2 = jmXmcSi;
        int i70 = i26;
        AXWzg4r aXWzg4r2 = aXWzg4r;
        List listZDWsfFRp = zDWsfFRp(i23, jmXmcSi2, i17, list2);
        int size2 = listZDWsfFRp.size();
        int i71 = 0;
        while (i71 < size2) {
            iMax3 = Math.max(iMax3, ((AXWzg4r) listZDWsfFRp.get(i71)).zPJpxWz());
            i71++;
            jmXmcSi2 = jmXmcSi;
        }
        List listELbhX59K = eLbhX59K(arrayDeque, jmXmcSi2, i10, i17, list2, f11, z13, gyx10a);
        int size3 = listELbhX59K.size();
        for (int i72 = 0; i72 < size3; i72++) {
            iMax3 = Math.max(iMax3, ((AXWzg4r) listELbhX59K.get(i72)).zPJpxWz());
        }
        boolean z16 = Intrinsics.areEqual(aXWzg4r2, arrayDeque.first()) && listZDWsfFRp.isEmpty() && listELbhX59K.isEmpty();
        int iRjljd6i = fxz8mb.RFQ3AA8.rjljd6i(j10, z10 ? iMax3 : i25);
        if (z10) {
            iMax3 = i25;
        }
        int iOZ7qYn = fxz8mb.RFQ3AA8.oZ7qYn(j10, iMax3);
        int iRjljd6i2 = iRjljd6i;
        float f15 = f11;
        List listEszJ2B0a = eszJ2B0a(arrayDeque, listZDWsfFRp, listELbhX59K, iRjljd6i2, iOZ7qYn, i25, i11, i68, z10, vVpVRy, interfaceC0355N1vNRFSd, z11, lNd998w);
        lazyLayoutItemAnimator.uTIfLNK0((int) f15, iRjljd6i2, iOZ7qYn, listEszJ2B0a, jmXmcSi.dUI84(), jmXmcSi, z10, z13, 1, z12, i70, i25, qLaNltKD, uax1Qkb);
        int i73 = i25;
        if (z13) {
            i27 = iOZ7qYn;
        } else {
            long jRjljd6i2 = lazyLayoutItemAnimator.rjljd6i();
            if (fxz8mb.NUIvmoc.ivfTYNl(jRjljd6i2, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
                i27 = iOZ7qYn;
            } else {
                int i74 = z10 ? iOZ7qYn : iRjljd6i2;
                iRjljd6i2 = fxz8mb.RFQ3AA8.rjljd6i(j10, Math.max(iRjljd6i2, fxz8mb.NUIvmoc.dUI84(jRjljd6i2)));
                int iOZ7qYn2 = fxz8mb.RFQ3AA8.oZ7qYn(j10, Math.max(iOZ7qYn, fxz8mb.NUIvmoc.osx7Pl0E(jRjljd6i2)));
                int i75 = z10 ? iOZ7qYn2 : iRjljd6i2;
                if (i75 != i74) {
                    int size4 = listEszJ2B0a.size();
                    for (int i76 = 0; i76 < size4; i76++) {
                        ((AXWzg4r) listEszJ2B0a.get(i76)).oyaOvpOs(i75);
                    }
                }
                i27 = iOZ7qYn2;
            }
        }
        int i77 = iRjljd6i2;
        AXWzg4r aXWzg4rEszJ2B0a = !list.isEmpty() ? HicDZW.eszJ2B0a(listEszJ2B0a, jmXmcSi, list, i12, i77, i27) : null;
        boolean z17 = i21 < i10 || i73 > i11;
        O0DWnU o0DWnU = (O0DWnU) function3.invoke(Integer.valueOf(i77), Integer.valueOf(i27), new AAnYcst(listEszJ2B0a, aXWzg4rEszJ2B0a, z13, fjjWA4N));
        if (z16) {
            list3 = listEszJ2B0a;
        } else {
            ArrayList arrayList = new ArrayList(listEszJ2B0a.size());
            int size5 = listEszJ2B0a.size();
            for (int i78 = 0; i78 < size5; i78++) {
                Object obj = listEszJ2B0a.get(i78);
                AXWzg4r aXWzg4r3 = (AXWzg4r) obj;
                if ((aXWzg4r3.getIndex() >= ((AXWzg4r) arrayDeque.first()).getIndex() && aXWzg4r3.getIndex() <= ((AXWzg4r) arrayDeque.last()).getIndex()) || aXWzg4r3 == aXWzg4rEszJ2B0a) {
                    arrayList.add(obj);
                }
            }
            list3 = arrayList;
        }
        return new O5Z56VT6(aXWzg4r2, i70, z17, f15, o0DWnU, f14, z15, qLaNltKD, lNd998w, jmXmcSi.osx7Pl0E(), list3, i39, i58, i10, z11, z10 ? androidx.compose.foundation.gestures.AliKj1I.Vertical : androidx.compose.foundation.gestures.AliKj1I.Horizontal, i13, i14, null);
    }

    public static final List zDWsfFRp(int i10, JmXmcSi jmXmcSi, int i11, List list) {
        JmXmcSi jmXmcSi2;
        int iMax = Math.max(0, i10 - i11);
        int i12 = i10 - 1;
        ArrayList arrayList = null;
        if (iMax <= i12) {
            int i13 = i12;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                jmXmcSi2 = jmXmcSi;
                arrayList.add(JmXmcSi.ivfTYNl(jmXmcSi2, i13, 0L, 2, null));
                if (i13 == iMax) {
                    break;
                }
                i13--;
                jmXmcSi = jmXmcSi2;
            }
        } else {
            jmXmcSi2 = jmXmcSi;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i14 = size - 1;
                int iIntValue = ((Number) list.get(size)).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(JmXmcSi.ivfTYNl(jmXmcSi2, iIntValue, 0L, 2, null));
                }
                if (i14 < 0) {
                    break;
                }
                size = i14;
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }
}
