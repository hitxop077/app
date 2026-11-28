package androidx.compose.foundation.lazy.grid;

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
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ FjjWA4N $placementScopeInvalidator;
        final /* synthetic */ List<Jg4Z0Io9> $positionedItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List<Jg4Z0Io9> list, FjjWA4N fjjWA4N) {
            super(1);
            this.$positionedItems = list;
            this.$placementScopeInvalidator = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            List<Jg4Z0Io9> list = this.$positionedItems;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).oyaOvpOs(mY3jR);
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

    public static final List aXYSYCVY(List list, List list2, List list3, int i10, int i11, int i12, int i13, int i14, boolean z10, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRy, androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSd, boolean z11, fxz8mb.LNd998w lNd998w) {
        int i15 = z10 ? i11 : i10;
        boolean z12 = i12 < Math.min(i15, i13);
        if (z12 && i14 != 0) {
            throw new IllegalStateException("non-zero firstLineScrollOffset");
        }
        int size = list.size();
        int length = 0;
        for (int i16 = 0; i16 < size; i16++) {
            length += ((H8UuVVi) list.get(i16)).aXYSYCVY().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (!z12) {
            int size2 = list2.size() - 1;
            if (size2 >= 0) {
                int iQLLw0g = i14;
                while (true) {
                    int i17 = size2 - 1;
                    Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) list2.get(size2);
                    iQLLw0g -= jg4Z0Io9.qLLw0g();
                    jg4Z0Io9.dUI84(iQLLw0g, 0, i10, i11);
                    arrayList.add(jg4Z0Io9);
                    if (i17 < 0) {
                        break;
                    }
                    size2 = i17;
                }
            }
            int size3 = list.size();
            int iQLLw0g2 = i14;
            for (int i18 = 0; i18 < size3; i18++) {
                H8UuVVi h8UuVVi = (H8UuVVi) list.get(i18);
                eszJ2B0a(arrayList, h8UuVVi.osx7Pl0E(iQLLw0g2, i10, i11));
                iQLLw0g2 += h8UuVVi.zDWsfFRp();
            }
            int size4 = list3.size();
            for (int i19 = 0; i19 < size4; i19++) {
                Jg4Z0Io9 jg4Z0Io10 = (Jg4Z0Io9) list3.get(i19);
                jg4Z0Io10.dUI84(iQLLw0g2, 0, i10, i11);
                arrayList.add(jg4Z0Io10);
                iQLLw0g2 += jg4Z0Io10.qLLw0g();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no items");
            }
            int size5 = list.size();
            int[] iArr = new int[size5];
            for (int i20 = 0; i20 < size5; i20++) {
                iArr[i20] = ((H8UuVVi) list.get(eLbhX59K(i20, z11, size5))).eLbhX59K();
            }
            int[] iArr2 = new int[size5];
            for (int i21 = 0; i21 < size5; i21++) {
                iArr2[i21] = 0;
            }
            if (z10) {
                if (vVpVRy == null) {
                    throw new IllegalArgumentException("null verticalArrangement");
                }
                vVpVRy.aXYSYCVY(lNd998w, i15, iArr, iArr2);
            } else {
                if (interfaceC0355N1vNRFSd == null) {
                    throw new IllegalArgumentException("null horizontalArrangement");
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
                    int iELbhX59K = iArr2[first];
                    H8UuVVi h8UuVVi2 = (H8UuVVi) list.get(eLbhX59K(first, z11, size5));
                    if (z11) {
                        iELbhX59K = (i15 - iELbhX59K) - h8UuVVi2.eLbhX59K();
                    }
                    eszJ2B0a(arrayList, h8UuVVi2.osx7Pl0E(iELbhX59K, i10, i11));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    public static final int eLbhX59K(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    public static final void eszJ2B0a(List list, Object[] objArr) {
        for (Object obj : objArr) {
            list.add(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:120:0x02db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:129:0x0300  */
    /* JADX WARN: Code duplicated, block: B:131:0x031d  */
    /* JADX WARN: Code duplicated, block: B:134:0x035a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x035c  */
    /* JADX WARN: Code duplicated, block: B:136:0x035e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0379  */
    /* JADX WARN: Code duplicated, block: B:140:0x037c  */
    /* JADX WARN: Code duplicated, block: B:142:0x037f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0387 A[LOOP:6: B:143:0x0385->B:144:0x0387, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0395  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:158:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:160:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:168:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:171:0x0422  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02f1 A[EDGE_INSN: B:203:0x02f1->B:124:0x02f1 BREAK  A[LOOP:8: B:116:0x02cb->B:123:0x02e3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x02f1 A[ADDED_TO_REGION, EDGE_INSN: B:204:0x02f1->B:124:0x02f1 BREAK  A[LOOP:8: B:116:0x02cb->B:123:0x02e3], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01be  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x0261  */
    /* JADX WARN: Code duplicated, block: B:99:0x026c  */
    public static final JmXmcSi zDWsfFRp(int i10, LksRT6 lksRT6, XR9Xco xR9Xco, int i11, int i12, int i13, int i14, int i15, int i16, float f10, long j10, boolean z10, androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRy, androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSd, boolean z11, fxz8mb.LNd998w lNd998w, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i17, List list, QLaNltKD qLaNltKD, FjjWA4N fjjWA4N, Uax1Qkb uax1Qkb, Function1 function1, Function3 function3) {
        int i18;
        int i19;
        int i20;
        float f11;
        H8UuVVi h8UuVVi;
        Jg4Z0Io9 jg4Z0Io9;
        int index;
        H8UuVVi h8UuVVi2;
        int index2;
        int size;
        List listEmptyList;
        List listEmptyList2;
        int i21;
        int i22;
        ArrayDeque arrayDeque;
        int i23;
        int i24;
        int size2;
        int i25;
        int size3;
        int i26;
        int i27;
        ArrayDeque arrayDeque2;
        int i28;
        int iZDWsfFRp;
        int iRjljd6i;
        int iQLLw0g;
        int iRjljd6i2;
        int i29;
        List list2;
        List listAXYSYCVY;
        long jRjljd6i;
        int iOZ7qYn;
        boolean z12;
        int size4;
        int i30;
        List list3;
        int index3;
        int i31;
        androidx.compose.foundation.gestures.AliKj1I aliKj1I;
        int i32;
        int i33;
        int size5;
        int i34;
        int iIntValue;
        int i35;
        int iIntValue2;
        ArrayDeque arrayDeque3;
        int i36;
        int i37;
        int i38;
        int i39;
        Jg4Z0Io9[] jg4Z0Io9ArrAXYSYCVY;
        Jg4Z0Io9 jg4Z0Io10;
        int i40;
        int i41;
        if (i12 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        if (i10 <= 0) {
            int iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j10);
            int iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
            lazyLayoutItemAnimator.uTIfLNK0(0, iUYRSwDm, iUTIfLNK0, new ArrayList(), xR9Xco.ivfTYNl(), xR9Xco, z10, false, i17, false, 0, 0, qLaNltKD, uax1Qkb);
            long jRjljd6i2 = lazyLayoutItemAnimator.rjljd6i();
            if (!fxz8mb.NUIvmoc.ivfTYNl(jRjljd6i2, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
                iUYRSwDm = fxz8mb.RFQ3AA8.rjljd6i(j10, fxz8mb.NUIvmoc.dUI84(jRjljd6i2));
                iUTIfLNK0 = fxz8mb.RFQ3AA8.oZ7qYn(j10, fxz8mb.NUIvmoc.osx7Pl0E(jRjljd6i2));
            }
            return new JmXmcSi(null, 0, false, 0.0f, (O0DWnU) function3.invoke(Integer.valueOf(iUYRSwDm), Integer.valueOf(iUTIfLNK0), MY3jR.INSTANCE), false, qLaNltKD, lNd998w, i17, function1, CollectionsKt.emptyList(), -i12, i11 + i13, 0, z11, z10 ? androidx.compose.foundation.gestures.AliKj1I.Vertical : androidx.compose.foundation.gestures.AliKj1I.Horizontal, i13, i14);
        }
        int iRound = Math.round(f10);
        int i42 = i16 - iRound;
        if (i15 == 0 && i42 < 0) {
            iRound += i42;
            i42 = 0;
        }
        ArrayDeque arrayDeque4 = new ArrayDeque();
        int i43 = -i12;
        int i44 = (i14 < 0 ? i14 : 0) + i43;
        int iZDWsfFRp2 = i42 + i44;
        int i45 = i15;
        while (iZDWsfFRp2 < 0 && i45 > 0) {
            i45--;
            H8UuVVi h8UuVViELbhX59K = lksRT6.eLbhX59K(i45);
            arrayDeque4.add(0, h8UuVViELbhX59K);
            iZDWsfFRp2 += h8UuVViELbhX59K.zDWsfFRp();
        }
        if (iZDWsfFRp2 < i44) {
            iRound += iZDWsfFRp2;
            iZDWsfFRp2 = i44;
        }
        int iZDWsfFRp3 = iZDWsfFRp2 - i44;
        int i46 = i11 + i13;
        int i47 = iRound;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i46, 0);
        int i48 = i45;
        int i49 = i48;
        int i50 = i43;
        int iZDWsfFRp4 = -iZDWsfFRp3;
        int i51 = 0;
        boolean z13 = false;
        while (i51 < arrayDeque4.size()) {
            if (iZDWsfFRp4 >= iCoerceAtLeast) {
                arrayDeque4.remove(i51);
                z13 = true;
            } else {
                i49++;
                iZDWsfFRp4 += ((H8UuVVi) arrayDeque4.get(i51)).zDWsfFRp();
                i51++;
            }
        }
        int i52 = i49;
        while (i52 < i10 && (iZDWsfFRp4 < iCoerceAtLeast || iZDWsfFRp4 <= 0 || arrayDeque4.isEmpty())) {
            H8UuVVi h8UuVViELbhX59K2 = lksRT6.eLbhX59K(i52);
            if (h8UuVViELbhX59K2.ivfTYNl()) {
                break;
            }
            int iZDWsfFRp5 = iZDWsfFRp4 + h8UuVViELbhX59K2.zDWsfFRp();
            if (iZDWsfFRp5 <= i44) {
                i40 = iCoerceAtLeast;
                i41 = iZDWsfFRp5;
                if (((Jg4Z0Io9) ArraysKt.last(h8UuVViELbhX59K2.aXYSYCVY())).getIndex() != i10 - 1) {
                    iZDWsfFRp3 -= h8UuVViELbhX59K2.zDWsfFRp();
                    i48 = i52 + 1;
                    z13 = true;
                }
                i52++;
                iZDWsfFRp4 = i41;
                iCoerceAtLeast = i40;
            } else {
                i40 = iCoerceAtLeast;
                i41 = iZDWsfFRp5;
            }
            arrayDeque4.add(h8UuVViELbhX59K2);
            i52++;
            iZDWsfFRp4 = i41;
            iCoerceAtLeast = i40;
        }
        if (iZDWsfFRp4 < i11) {
            int i53 = i11 - iZDWsfFRp4;
            iZDWsfFRp3 -= i53;
            iZDWsfFRp4 += i53;
            while (iZDWsfFRp3 < i12 && i48 > 0) {
                int i54 = i48 - 1;
                H8UuVVi h8UuVViELbhX59K3 = lksRT6.eLbhX59K(i54);
                arrayDeque4.add(0, h8UuVViELbhX59K3);
                iZDWsfFRp3 += h8UuVViELbhX59K3.zDWsfFRp();
                i48 = i54;
            }
            i18 = i47 + i53;
            if (iZDWsfFRp3 < 0) {
                i18 += iZDWsfFRp3;
                i19 = iZDWsfFRp4 + iZDWsfFRp3;
                i20 = 0;
            }
            if (MathKt.getSign(Math.round(f10)) == MathKt.getSign(i18) || Math.abs(Math.round(f10)) < Math.abs(i18)) {
                f11 = f10;
            } else {
                f11 = i18;
            }
            if (i20 >= 0) {
                throw new IllegalArgumentException("negative initial offset");
            }
            int i55 = -i20;
            h8UuVVi = (H8UuVVi) arrayDeque4.first();
            jg4Z0Io9 = (Jg4Z0Io9) ArraysKt.firstOrNull(h8UuVVi.aXYSYCVY());
            if (jg4Z0Io9 != null) {
                index = jg4Z0Io9.getIndex();
            } else {
                index = 0;
            }
            h8UuVVi2 = (H8UuVVi) arrayDeque4.lastOrNull();
            if (h8UuVVi2 != null || (jg4Z0Io9ArrAXYSYCVY = h8UuVVi2.aXYSYCVY()) == null || (jg4Z0Io10 = (Jg4Z0Io9) ArraysKt.lastOrNull(jg4Z0Io9ArrAXYSYCVY)) == null) {
                index2 = 0;
            } else {
                index2 = jg4Z0Io10.getIndex();
            }
            size = list.size();
            listEmptyList = null;
            listEmptyList2 = null;
            i21 = 0;
            while (i21 < size) {
                int i56 = i21;
                iIntValue2 = ((Number) list.get(i21)).intValue();
                if (iIntValue2 >= 0 || iIntValue2 >= index) {
                    arrayDeque3 = arrayDeque4;
                    i36 = index;
                    i37 = index2;
                    i38 = i46;
                    i39 = size;
                } else {
                    int i57 = index;
                    int iZDWsfFRp6 = lksRT6.zDWsfFRp(iIntValue2);
                    arrayDeque3 = arrayDeque4;
                    i36 = i57;
                    i38 = i46;
                    i37 = index2;
                    i39 = size;
                    Jg4Z0Io9 jg4Z0Io9EszJ2B0a = xR9Xco.eszJ2B0a(iIntValue2, 0, iZDWsfFRp6, lksRT6.eszJ2B0a(0, iZDWsfFRp6));
                    if (listEmptyList2 == null) {
                        listEmptyList2 = new ArrayList();
                    }
                    List list4 = listEmptyList2;
                    list4.add(jg4Z0Io9EszJ2B0a);
                    listEmptyList2 = list4;
                }
                i20 = i20;
                i21 = i56 + 1;
                arrayDeque4 = arrayDeque3;
                index2 = i37;
                size = i39;
                i50 = i50;
                i46 = i38;
                index = i36;
            }
            i22 = i20;
            arrayDeque = arrayDeque4;
            i23 = index;
            i24 = index2;
            int i58 = i46;
            int i59 = i50;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            i25 = 0;
            for (size2 = list.size(); i25 < size2; size2 = size2) {
                iIntValue = ((Number) list.get(i25)).intValue();
                if (i24 + 1 <= iIntValue || iIntValue >= i10) {
                    i35 = i25;
                } else {
                    int iZDWsfFRp7 = lksRT6.zDWsfFRp(iIntValue);
                    i35 = i25;
                    Jg4Z0Io9 jg4Z0Io9EszJ2B0a2 = xR9Xco.eszJ2B0a(iIntValue, 0, iZDWsfFRp7, lksRT6.eszJ2B0a(0, iZDWsfFRp7));
                    if (listEmptyList == null) {
                        listEmptyList = new ArrayList();
                    }
                    List list5 = listEmptyList;
                    list5.add(jg4Z0Io9EszJ2B0a2);
                    listEmptyList = list5;
                }
                i25 = i35 + 1;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (i12 <= 0 || i14 < 0) {
                size3 = arrayDeque.size();
                i26 = i22;
                i27 = 0;
                while (true) {
                    arrayDeque2 = arrayDeque;
                    if (i27 >= size3) {
                        break;
                    }
                    iZDWsfFRp = ((H8UuVVi) arrayDeque2.get(i27)).zDWsfFRp();
                    if (i26 != 0 || iZDWsfFRp > i26 || i27 == CollectionsKt.getLastIndex(arrayDeque2)) {
                        break;
                    }
                    i26 -= iZDWsfFRp;
                    i27++;
                    h8UuVVi = (H8UuVVi) arrayDeque2.get(i27);
                    arrayDeque = arrayDeque2;
                }
                i28 = i26;
            } else {
                arrayDeque2 = arrayDeque;
                i28 = i22;
            }
            if (z10) {
                iRjljd6i = fxz8mb.AAnYcst.q1ORKN(j10);
            } else {
                iRjljd6i = fxz8mb.RFQ3AA8.rjljd6i(j10, i19);
            }
            if (z10) {
                iQLLw0g = fxz8mb.RFQ3AA8.oZ7qYn(j10, i19);
            } else {
                iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
            }
            float f12 = f11;
            int i60 = i19;
            List list6 = listEmptyList;
            iRjljd6i2 = iRjljd6i;
            ArrayDeque arrayDeque5 = arrayDeque2;
            i29 = iQLLw0g;
            list2 = listEmptyList2;
            listAXYSYCVY = aXYSYCVY(arrayDeque5, list2, list6, iRjljd6i2, i29, i60, i11, i55, z10, vVpVRy, interfaceC0355N1vNRFSd, z11, lNd998w);
            lazyLayoutItemAnimator.uTIfLNK0((int) f12, iRjljd6i2, i29, listAXYSYCVY, xR9Xco.ivfTYNl(), xR9Xco, z10, false, i17, false, i28, i60, qLaNltKD, uax1Qkb);
            jRjljd6i = lazyLayoutItemAnimator.rjljd6i();
            if (fxz8mb.NUIvmoc.ivfTYNl(jRjljd6i, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
                iOZ7qYn = i29;
            } else {
                if (z10) {
                    i32 = i29;
                } else {
                    i32 = iRjljd6i2;
                }
                iRjljd6i2 = fxz8mb.RFQ3AA8.rjljd6i(j10, Math.max(iRjljd6i2, fxz8mb.NUIvmoc.dUI84(jRjljd6i)));
                iOZ7qYn = fxz8mb.RFQ3AA8.oZ7qYn(j10, Math.max(i29, fxz8mb.NUIvmoc.osx7Pl0E(jRjljd6i)));
                if (z10) {
                    i33 = iOZ7qYn;
                } else {
                    i33 = iRjljd6i2;
                }
                if (i33 != i32) {
                    size5 = listAXYSYCVY.size();
                    for (i34 = 0; i34 < size5; i34++) {
                        ((Jg4Z0Io9) listAXYSYCVY.get(i34)).bsO5Vo(i33);
                    }
                }
            }
            int i61 = iRjljd6i2;
            if (i24 == i10 - 1 || i60 > i11) {
                z12 = true;
            } else {
                z12 = false;
            }
            O0DWnU o0DWnU = (O0DWnU) function3.invoke(Integer.valueOf(i61), Integer.valueOf(iOZ7qYn), new AAnYcst(listAXYSYCVY, fjjWA4N));
            if (list2.isEmpty() || !list6.isEmpty()) {
                ArrayList arrayList = new ArrayList(listAXYSYCVY.size());
                size4 = listAXYSYCVY.size();
                i30 = 0;
                while (i30 < size4) {
                    Object obj = listAXYSYCVY.get(i30);
                    index3 = ((Jg4Z0Io9) obj).getIndex();
                    i31 = i23;
                    if (i31 > index3 && index3 <= i24) {
                        arrayList.add(obj);
                    }
                    i30++;
                    i23 = i31;
                }
                list3 = arrayList;
            } else {
                list3 = listAXYSYCVY;
            }
            if (z10) {
                aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Vertical;
            } else {
                aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Horizontal;
            }
            return new JmXmcSi(h8UuVVi, i28, z12, f12, o0DWnU, z13, qLaNltKD, lNd998w, i17, function1, list3, i59, i58, i10, z11, aliKj1I, i13, i14);
        }
        i18 = i47;
        i19 = iZDWsfFRp4;
        i20 = iZDWsfFRp3;
        if (MathKt.getSign(Math.round(f10)) == MathKt.getSign(i18)) {
            f11 = f10;
        } else {
            f11 = f10;
        }
        if (i20 >= 0) {
            throw new IllegalArgumentException("negative initial offset");
        }
        int i510 = -i20;
        h8UuVVi = (H8UuVVi) arrayDeque4.first();
        jg4Z0Io9 = (Jg4Z0Io9) ArraysKt.firstOrNull(h8UuVVi.aXYSYCVY());
        if (jg4Z0Io9 != null) {
            index = jg4Z0Io9.getIndex();
        } else {
            index = 0;
        }
        h8UuVVi2 = (H8UuVVi) arrayDeque4.lastOrNull();
        if (h8UuVVi2 != null) {
            index2 = 0;
        } else {
            index2 = 0;
        }
        size = list.size();
        listEmptyList = null;
        listEmptyList2 = null;
        i21 = 0;
        while (i21 < size) {
            int i511 = i21;
            iIntValue2 = ((Number) list.get(i21)).intValue();
            if (iIntValue2 >= 0) {
                arrayDeque3 = arrayDeque4;
                i36 = index;
                i37 = index2;
                i38 = i46;
                i39 = size;
            } else {
                arrayDeque3 = arrayDeque4;
                i36 = index;
                i37 = index2;
                i38 = i46;
                i39 = size;
            }
            i20 = i20;
            i21 = i511 + 1;
            arrayDeque4 = arrayDeque3;
            index2 = i37;
            size = i39;
            i50 = i50;
            i46 = i38;
            index = i36;
        }
        i22 = i20;
        arrayDeque = arrayDeque4;
        i23 = index;
        i24 = index2;
        int i512 = i46;
        int i513 = i50;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        i25 = 0;
        while (i25 < size2) {
            iIntValue = ((Number) list.get(i25)).intValue();
            if (i24 + 1 <= iIntValue) {
                i35 = i25;
            } else {
                i35 = i25;
            }
            i25 = i35 + 1;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (i12 <= 0) {
            size3 = arrayDeque.size();
            i26 = i22;
            i27 = 0;
            while (true) {
                arrayDeque2 = arrayDeque;
                if (i27 >= size3) {
                    break;
                    break;
                }
                iZDWsfFRp = ((H8UuVVi) arrayDeque2.get(i27)).zDWsfFRp();
                if (i26 != 0) {
                    break;
                }
                break;
                i26 -= iZDWsfFRp;
                i27++;
                h8UuVVi = (H8UuVVi) arrayDeque2.get(i27);
                arrayDeque = arrayDeque2;
            }
            i28 = i26;
        } else {
            size3 = arrayDeque.size();
            i26 = i22;
            i27 = 0;
            while (true) {
                arrayDeque2 = arrayDeque;
                if (i27 >= size3) {
                    break;
                    break;
                }
                iZDWsfFRp = ((H8UuVVi) arrayDeque2.get(i27)).zDWsfFRp();
                if (i26 != 0) {
                    break;
                    break;
                }
                break;
                break;
                i26 -= iZDWsfFRp;
                i27++;
                h8UuVVi = (H8UuVVi) arrayDeque2.get(i27);
                arrayDeque = arrayDeque2;
            }
            i28 = i26;
        }
        if (z10) {
            iRjljd6i = fxz8mb.AAnYcst.q1ORKN(j10);
        } else {
            iRjljd6i = fxz8mb.RFQ3AA8.rjljd6i(j10, i19);
        }
        if (z10) {
            iQLLw0g = fxz8mb.RFQ3AA8.oZ7qYn(j10, i19);
        } else {
            iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
        }
        float f13 = f11;
        int i62 = i19;
        List list7 = listEmptyList;
        iRjljd6i2 = iRjljd6i;
        ArrayDeque arrayDeque6 = arrayDeque2;
        i29 = iQLLw0g;
        list2 = listEmptyList2;
        listAXYSYCVY = aXYSYCVY(arrayDeque6, list2, list7, iRjljd6i2, i29, i62, i11, i510, z10, vVpVRy, interfaceC0355N1vNRFSd, z11, lNd998w);
        lazyLayoutItemAnimator.uTIfLNK0((int) f13, iRjljd6i2, i29, listAXYSYCVY, xR9Xco.ivfTYNl(), xR9Xco, z10, false, i17, false, i28, i62, qLaNltKD, uax1Qkb);
        jRjljd6i = lazyLayoutItemAnimator.rjljd6i();
        if (fxz8mb.NUIvmoc.ivfTYNl(jRjljd6i, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
            if (z10) {
                i32 = i29;
            } else {
                i32 = iRjljd6i2;
            }
            iRjljd6i2 = fxz8mb.RFQ3AA8.rjljd6i(j10, Math.max(iRjljd6i2, fxz8mb.NUIvmoc.dUI84(jRjljd6i)));
            iOZ7qYn = fxz8mb.RFQ3AA8.oZ7qYn(j10, Math.max(i29, fxz8mb.NUIvmoc.osx7Pl0E(jRjljd6i)));
            if (z10) {
                i33 = iOZ7qYn;
            } else {
                i33 = iRjljd6i2;
            }
            if (i33 != i32) {
                size5 = listAXYSYCVY.size();
                while (i34 < size5) {
                    ((Jg4Z0Io9) listAXYSYCVY.get(i34)).bsO5Vo(i33);
                }
            }
        } else {
            iOZ7qYn = i29;
        }
        int i63 = iRjljd6i2;
        if (i24 == i10 - 1) {
            z12 = true;
        } else {
            z12 = true;
        }
        O0DWnU o0DWnU2 = (O0DWnU) function3.invoke(Integer.valueOf(i63), Integer.valueOf(iOZ7qYn), new AAnYcst(listAXYSYCVY, fjjWA4N));
        if (list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(listAXYSYCVY.size());
            size4 = listAXYSYCVY.size();
            i30 = 0;
            while (i30 < size4) {
                Object obj2 = listAXYSYCVY.get(i30);
                index3 = ((Jg4Z0Io9) obj2).getIndex();
                i31 = i23;
                if (i31 > index3) {
                }
                i30++;
                i23 = i31;
            }
            list3 = arrayList2;
        } else {
            ArrayList arrayList3 = new ArrayList(listAXYSYCVY.size());
            size4 = listAXYSYCVY.size();
            i30 = 0;
            while (i30 < size4) {
                Object obj3 = listAXYSYCVY.get(i30);
                index3 = ((Jg4Z0Io9) obj3).getIndex();
                i31 = i23;
                if (i31 > index3) {
                }
                i30++;
                i23 = i31;
            }
            list3 = arrayList3;
        }
        if (z10) {
            aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Vertical;
        } else {
            aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Horizontal;
        }
        return new JmXmcSi(h8UuVVi, i28, z12, f13, o0DWnU2, z13, qLaNltKD, lNd998w, i17, function1, list3, i513, i512, i10, z11, aliKj1I, i13, i14);
    }
}
