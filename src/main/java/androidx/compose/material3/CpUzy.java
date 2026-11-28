package androidx.compose.material3;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CpUzy implements androidx.compose.ui.layout.UvR31Td {
    public final float aXYSYCVY;
    public final androidx.compose.foundation.layout.Q5YIo eLbhX59K;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((androidx.compose.ui.layout.Gyx10a) obj, ((Number) obj2).intValue());
        }

        public final Integer invoke(androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
            return Integer.valueOf(gyx10a.ax4dV(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((androidx.compose.ui.layout.Gyx10a) obj, ((Number) obj2).intValue());
        }

        public final Integer invoke(androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
            return Integer.valueOf(gyx10a.oFBLnx7(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((androidx.compose.ui.layout.Gyx10a) obj, ((Number) obj2).intValue());
        }

        public final Integer invoke(androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
            return Integer.valueOf(gyx10a.gOqrBax(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((androidx.compose.ui.layout.Gyx10a) obj, ((Number) obj2).intValue());
        }

        public final Integer invoke(androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
            return Integer.valueOf(gyx10a.zgyCN88q(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $containerPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $labelPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $leadingPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeholderPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $prefixPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $suffixPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $supportingPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $textFieldPlaceable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ int $topPaddingValue;
        final /* synthetic */ int $totalHeight;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $trailingPlaceable;
        final /* synthetic */ int $width;
        final /* synthetic */ CpUzy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i10, int i11, androidx.compose.ui.layout.CuakH3s9 cuakH3s10, androidx.compose.ui.layout.CuakH3s9 cuakH3s11, androidx.compose.ui.layout.CuakH3s9 cuakH3s12, androidx.compose.ui.layout.CuakH3s9 cuakH3s13, androidx.compose.ui.layout.CuakH3s9 cuakH3s14, androidx.compose.ui.layout.CuakH3s9 cuakH3s15, androidx.compose.ui.layout.CuakH3s9 cuakH3s16, androidx.compose.ui.layout.CuakH3s9 cuakH3s17, CpUzy cpUzy, int i12, androidx.compose.ui.layout.QLaNltKD qLaNltKD) {
            super(1);
            this.$labelPlaceable = cuakH3s9;
            this.$width = i10;
            this.$totalHeight = i11;
            this.$textFieldPlaceable = cuakH3s10;
            this.$placeholderPlaceable = cuakH3s11;
            this.$leadingPlaceable = cuakH3s12;
            this.$trailingPlaceable = cuakH3s13;
            this.$prefixPlaceable = cuakH3s14;
            this.$suffixPlaceable = cuakH3s15;
            this.$containerPlaceable = cuakH3s16;
            this.$supportingPlaceable = cuakH3s17;
            this.this$0 = cpUzy;
            this.$topPaddingValue = i12;
            this.$this_measure = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = this.$labelPlaceable;
            if (cuakH3s9 == null) {
                ANa7XE.zPJpxWz(mY3jR, this.$width, this.$totalHeight, this.$textFieldPlaceable, this.$placeholderPlaceable, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$containerPlaceable, this.$supportingPlaceable, this.this$0.eszJ2B0a, this.$this_measure.getDensity(), this.this$0.eLbhX59K);
                return;
            }
            int i10 = this.$width;
            int i11 = this.$totalHeight;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s10 = this.$textFieldPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s11 = this.$placeholderPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s12 = this.$leadingPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s13 = this.$trailingPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s14 = this.$prefixPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s15 = this.$suffixPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s16 = this.$containerPlaceable;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s17 = this.$supportingPlaceable;
            boolean z10 = this.this$0.eszJ2B0a;
            int i12 = this.$topPaddingValue;
            ANa7XE.rjljd6i(mY3jR, i10, i11, cuakH3s10, cuakH3s9, cuakH3s11, cuakH3s12, cuakH3s13, cuakH3s14, cuakH3s15, cuakH3s16, cuakH3s17, z10, i12, i12 + this.$labelPlaceable.sxIF4R1(), this.this$0.aXYSYCVY, this.$this_measure.getDensity());
        }
    }

    public CpUzy(boolean z10, float f10, androidx.compose.foundation.layout.Q5YIo q5YIo) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = q5YIo;
    }

    private final int zDWsfFRp(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10, Function2 function2) {
        Object obj;
        int i11;
        int iQ1ORKN;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int i12;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i13);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj), "Leading")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) obj;
        if (gyx10a != null) {
            i11 = i10;
            iQ1ORKN = ANa7XE.q1ORKN(i11, gyx10a.ax4dV(IntCompanionObject.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(gyx10a, Integer.valueOf(i11))).intValue();
        } else {
            i11 = i10;
            iQ1ORKN = i11;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i14);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj2), "Trailing")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) obj2;
        if (gyx10a2 != null) {
            iQ1ORKN = ANa7XE.q1ORKN(iQ1ORKN, gyx10a2.ax4dV(IntCompanionObject.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(gyx10a2, Integer.valueOf(i11))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i15);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj3), "Label")) {
                break;
            }
            i15++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a3 = (androidx.compose.ui.layout.Gyx10a) obj3;
        int iIntValue4 = gyx10a3 != null ? ((Number) function2.invoke(gyx10a3, Integer.valueOf(iQ1ORKN))).intValue() : 0;
        int size4 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i16);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj4), "Prefix")) {
                break;
            }
            i16++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a4 = (androidx.compose.ui.layout.Gyx10a) obj4;
        if (gyx10a4 != null) {
            iIntValue3 = ((Number) function2.invoke(gyx10a4, Integer.valueOf(iQ1ORKN))).intValue();
            iQ1ORKN = ANa7XE.q1ORKN(iQ1ORKN, gyx10a4.ax4dV(IntCompanionObject.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i17);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj5), "Suffix")) {
                break;
            }
            i17++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a5 = (androidx.compose.ui.layout.Gyx10a) obj5;
        if (gyx10a5 != null) {
            int iIntValue5 = ((Number) function2.invoke(gyx10a5, Integer.valueOf(iQ1ORKN))).intValue();
            iQ1ORKN = ANa7XE.q1ORKN(iQ1ORKN, gyx10a5.ax4dV(IntCompanionObject.MAX_VALUE));
            i12 = iIntValue5;
        } else {
            i12 = 0;
        }
        int size6 = list.size();
        for (int i18 = 0; i18 < size6; i18++) {
            Object obj8 = list.get(i18);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj8), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj8, Integer.valueOf(iQ1ORKN))).intValue();
                int size7 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i19);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj6), "Hint")) {
                        break;
                    }
                    i19++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a6 = (androidx.compose.ui.layout.Gyx10a) obj6;
                int iIntValue7 = gyx10a6 != null ? ((Number) function2.invoke(gyx10a6, Integer.valueOf(iQ1ORKN))).intValue() : 0;
                int size8 = list.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i20);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj7), "Supporting")) {
                        break;
                    }
                    i20++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a7 = (androidx.compose.ui.layout.Gyx10a) obj7;
                return ANa7XE.dUI84(iIntValue6, iIntValue4, iIntValue, iIntValue2, iIntValue3, i12, iIntValue7, gyx10a7 != null ? ((Number) function2.invoke(gyx10a7, Integer.valueOf(i11))).intValue() : 0, this.aXYSYCVY, androidx.compose.material3.internal.XR9Xco.rtsRj(), nUIvmoc.getDensity(), this.eLbhX59K);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int ivfTYNl(List list, int i10, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj7 = list.get(i11);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj7), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj7, Integer.valueOf(i10))).intValue();
                int size2 = list.size();
                int i12 = 0;
                while (true) {
                    obj = null;
                    if (i12 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i12);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj2), "Label")) {
                        break;
                    }
                    i12++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) obj2;
                int iIntValue2 = gyx10a != null ? ((Number) function2.invoke(gyx10a, Integer.valueOf(i10))).intValue() : 0;
                int size3 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i13);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) obj3;
                int iIntValue3 = gyx10a2 != null ? ((Number) function2.invoke(gyx10a2, Integer.valueOf(i10))).intValue() : 0;
                int size4 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i14);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj4), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a3 = (androidx.compose.ui.layout.Gyx10a) obj4;
                int iIntValue4 = gyx10a3 != null ? ((Number) function2.invoke(gyx10a3, Integer.valueOf(i10))).intValue() : 0;
                int size5 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i15);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj5), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a4 = (androidx.compose.ui.layout.Gyx10a) obj5;
                int iIntValue5 = gyx10a4 != null ? ((Number) function2.invoke(gyx10a4, Integer.valueOf(i10))).intValue() : 0;
                int size6 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i16);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj6), "Leading")) {
                        break;
                    }
                    i16++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a5 = (androidx.compose.ui.layout.Gyx10a) obj6;
                int iIntValue6 = gyx10a5 != null ? ((Number) function2.invoke(gyx10a5, Integer.valueOf(i10))).intValue() : 0;
                int size7 = list.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    Object obj8 = list.get(i17);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                androidx.compose.ui.layout.Gyx10a gyx10a6 = (androidx.compose.ui.layout.Gyx10a) obj;
                return ANa7XE.oZ7qYn(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, gyx10a6 != null ? ((Number) function2.invoke(gyx10a6, Integer.valueOf(i10))).intValue() : 0, androidx.compose.material3.internal.XR9Xco.rtsRj());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return zDWsfFRp(nUIvmoc, list, i10, MY3jR.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return ivfTYNl(list, i10, AAnYcst.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        Object obj;
        Object obj2;
        long j11;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0;
        Object obj3;
        Object obj4;
        int i10;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO1;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9;
        Object obj5;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s10;
        Object obj6;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s11;
        Object obj7;
        CpUzy cpUzy = this;
        androidx.compose.ui.layout.QLaNltKD qLaNltKD2 = qLaNltKD;
        List list2 = list;
        int iE0iijGfH = qLaNltKD2.e0iijGfH(cpUzy.eLbhX59K.zDWsfFRp());
        int iE0iijGfH2 = qLaNltKD2.e0iijGfH(cpUzy.eLbhX59K.aXYSYCVY());
        long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 10, null);
        int size = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i11);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj), "Leading")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g = (androidx.compose.ui.layout.QChIE25g) obj;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO2 = qChIE25g != null ? qChIE25g.pIeOLUO0(jZDWsfFRp) : null;
        int iBsO5Vo = androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO2);
        int iMax = Math.max(0, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO2));
        int size2 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i12);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g2 = (androidx.compose.ui.layout.QChIE25g) obj2;
        if (qChIE25g2 != null) {
            j11 = jZDWsfFRp;
            cuakH3s9PIeOLUO0 = qChIE25g2.pIeOLUO0(fxz8mb.RFQ3AA8.mTWLV(j11, -iBsO5Vo, 0, 2, null));
        } else {
            j11 = jZDWsfFRp;
            cuakH3s9PIeOLUO0 = null;
        }
        int iBsO5Vo2 = iBsO5Vo + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO0);
        int iMax2 = Math.max(iMax, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO0));
        int size3 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i13);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj3), "Prefix")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g3 = (androidx.compose.ui.layout.QChIE25g) obj3;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO3 = qChIE25g3 != null ? qChIE25g3.pIeOLUO0(fxz8mb.RFQ3AA8.mTWLV(j11, -iBsO5Vo2, 0, 2, null)) : null;
        int iBsO5Vo3 = iBsO5Vo2 + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO3);
        int iMax3 = Math.max(iMax2, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO3));
        int size4 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i14);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj4), "Suffix")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g4 = (androidx.compose.ui.layout.QChIE25g) obj4;
        if (qChIE25g4 != null) {
            i10 = iBsO5Vo3;
            cuakH3s9PIeOLUO1 = qChIE25g4.pIeOLUO0(fxz8mb.RFQ3AA8.mTWLV(j11, -iBsO5Vo3, 0, 2, null));
        } else {
            i10 = iBsO5Vo3;
            cuakH3s9PIeOLUO1 = null;
        }
        int iBsO5Vo4 = androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO1) + i10;
        int iMax4 = Math.max(iMax3, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO1));
        int i15 = -iBsO5Vo4;
        long jYxejkub = fxz8mb.RFQ3AA8.yxejkub(j11, i15, -iE0iijGfH2);
        int size5 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                cuakH3s9 = cuakH3s9PIeOLUO1;
                obj5 = null;
                break;
            }
            obj5 = list2.get(i16);
            int i17 = i16;
            cuakH3s9 = cuakH3s9PIeOLUO1;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj5), "Label")) {
                break;
            }
            i16 = i17 + 1;
            cuakH3s9PIeOLUO1 = cuakH3s9;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g5 = (androidx.compose.ui.layout.QChIE25g) obj5;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO4 = qChIE25g5 != null ? qChIE25g5.pIeOLUO0(jYxejkub) : null;
        int size6 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size6) {
                cuakH3s10 = cuakH3s9PIeOLUO4;
                obj6 = null;
                break;
            }
            obj6 = list2.get(i18);
            cuakH3s10 = cuakH3s9PIeOLUO4;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj6), "Supporting")) {
                break;
            }
            i18++;
            cuakH3s9PIeOLUO4 = cuakH3s10;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g6 = (androidx.compose.ui.layout.QChIE25g) obj6;
        int iOFBLnx7 = qChIE25g6 != null ? qChIE25g6.oFBLnx7(fxz8mb.AAnYcst.uYRSwDm(j10)) : 0;
        int iOyaOvpOs = androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s10) + iE0iijGfH;
        long j12 = j11;
        long jYxejkub2 = fxz8mb.RFQ3AA8.yxejkub(fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 11, null), i15, ((-iOyaOvpOs) - iE0iijGfH2) - iOFBLnx7);
        int size7 = list2.size();
        int i19 = 0;
        while (i19 < size7) {
            androidx.compose.ui.layout.QChIE25g qChIE25g7 = (androidx.compose.ui.layout.QChIE25g) list2.get(i19);
            int i20 = size7;
            int i21 = iOyaOvpOs;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g7), "TextField")) {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO5 = qChIE25g7.pIeOLUO0(jYxejkub2);
                long jZDWsfFRp2 = fxz8mb.AAnYcst.zDWsfFRp(jYxejkub2, 0, 0, 0, 0, 14, null);
                int size8 = list2.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size8) {
                        cuakH3s11 = cuakH3s9PIeOLUO5;
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i22);
                    cuakH3s11 = cuakH3s9PIeOLUO5;
                    int i23 = size8;
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj7), "Hint")) {
                        break;
                    }
                    i22++;
                    size8 = i23;
                    cuakH3s9PIeOLUO5 = cuakH3s11;
                }
                androidx.compose.ui.layout.QChIE25g qChIE25g8 = (androidx.compose.ui.layout.QChIE25g) obj7;
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO6 = qChIE25g8 != null ? qChIE25g8.pIeOLUO0(jZDWsfFRp2) : null;
                int iMax5 = Math.max(iMax4, Math.max(androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s11), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO6)) + i21 + iE0iijGfH2);
                int iOZ7qYn = ANa7XE.oZ7qYn(androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO2), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO0), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO3), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9), cuakH3s11.yeAakhkZ(), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s10), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO6), j10);
                int i24 = iOZ7qYn;
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO7 = qChIE25g6 != null ? qChIE25g6.pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(fxz8mb.RFQ3AA8.mTWLV(j12, 0, -iMax5, 1, null), 0, iOZ7qYn, 0, 0, 9, null)) : null;
                int iOyaOvpOs2 = androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO7);
                int iDUI84 = ANa7XE.dUI84(cuakH3s11.sxIF4R1(), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s10), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO2), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO0), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO3), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO6), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO7), cpUzy.aXYSYCVY, j10, qLaNltKD2.getDensity(), cpUzy.eLbhX59K);
                int i25 = iDUI84 - iOyaOvpOs2;
                int size9 = list2.size();
                int i26 = 0;
                while (i26 < size9) {
                    androidx.compose.ui.layout.QChIE25g qChIE25g9 = (androidx.compose.ui.layout.QChIE25g) list2.get(i26);
                    int i27 = iDUI84;
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g9), "Container")) {
                        int i28 = i24;
                        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i28, i27, null, new RFQ3AA8(cuakH3s10, i28, i27, cuakH3s11, cuakH3s9PIeOLUO6, cuakH3s9PIeOLUO2, cuakH3s9PIeOLUO0, cuakH3s9PIeOLUO3, cuakH3s9, qChIE25g9.pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(i24 != Integer.MAX_VALUE ? i24 : 0, i24, i25 != Integer.MAX_VALUE ? i25 : 0, i25)), cuakH3s9PIeOLUO7, cpUzy, iE0iijGfH, qLaNltKD2), 4, null);
                    }
                    i26++;
                    i24 = i24;
                    iDUI84 = i27;
                    cpUzy = this;
                    qLaNltKD2 = qLaNltKD;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i19++;
            cpUzy = this;
            qLaNltKD2 = qLaNltKD;
            iOyaOvpOs = i21;
            jYxejkub2 = jYxejkub2;
            size7 = i20;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return zDWsfFRp(nUIvmoc, list, i10, LNd998w.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return ivfTYNl(list, i10, N1vNRFSd.INSTANCE);
    }
}
