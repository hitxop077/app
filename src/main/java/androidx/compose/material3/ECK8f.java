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
public final class ECK8f implements androidx.compose.ui.layout.UvR31Td {
    public final boolean aXYSYCVY;
    public final float eLbhX59K;
    public final Function1 eszJ2B0a;
    public final androidx.compose.foundation.layout.Q5YIo zDWsfFRp;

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
        final /* synthetic */ int $totalHeight;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $trailingPlaceable;
        final /* synthetic */ int $width;
        final /* synthetic */ ECK8f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(int i10, int i11, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9 cuakH3s10, androidx.compose.ui.layout.CuakH3s9 cuakH3s11, androidx.compose.ui.layout.CuakH3s9 cuakH3s12, androidx.compose.ui.layout.CuakH3s9 cuakH3s13, androidx.compose.ui.layout.CuakH3s9 cuakH3s14, androidx.compose.ui.layout.CuakH3s9 cuakH3s15, androidx.compose.ui.layout.CuakH3s9 cuakH3s16, androidx.compose.ui.layout.CuakH3s9 cuakH3s17, ECK8f eCK8f, androidx.compose.ui.layout.QLaNltKD qLaNltKD) {
            super(1);
            this.$totalHeight = i10;
            this.$width = i11;
            this.$leadingPlaceable = cuakH3s9;
            this.$trailingPlaceable = cuakH3s10;
            this.$prefixPlaceable = cuakH3s11;
            this.$suffixPlaceable = cuakH3s12;
            this.$textFieldPlaceable = cuakH3s13;
            this.$labelPlaceable = cuakH3s14;
            this.$placeholderPlaceable = cuakH3s15;
            this.$containerPlaceable = cuakH3s16;
            this.$supportingPlaceable = cuakH3s17;
            this.this$0 = eCK8f;
            this.$this_measure = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            Kuh1mAB7.uTIfLNK0(mY3jR, this.$totalHeight, this.$width, this.$leadingPlaceable, this.$trailingPlaceable, this.$prefixPlaceable, this.$suffixPlaceable, this.$textFieldPlaceable, this.$labelPlaceable, this.$placeholderPlaceable, this.$containerPlaceable, this.$supportingPlaceable, this.this$0.eLbhX59K, this.this$0.aXYSYCVY, this.$this_measure.getDensity(), this.$this_measure.getLayoutDirection(), this.this$0.zDWsfFRp);
        }
    }

    public ECK8f(Function1 function1, boolean z10, float f10, androidx.compose.foundation.layout.Q5YIo q5YIo) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = z10;
        this.eLbhX59K = f10;
        this.zDWsfFRp = q5YIo;
    }

    public final int ivfTYNl(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10, Function2 function2) {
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
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj4), "Leading")) {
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
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj5), "Prefix")) {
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
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj6), "Suffix")) {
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
                return Kuh1mAB7.zPJpxWz(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, gyx10a6 != null ? ((Number) function2.invoke(gyx10a6, Integer.valueOf(i10))).intValue() : 0, this.eLbhX59K, androidx.compose.material3.internal.XR9Xco.rtsRj(), nUIvmoc.getDensity(), this.zDWsfFRp);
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
        return ivfTYNl(nUIvmoc, list, i10, AAnYcst.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9;
        Object obj5;
        Object obj6;
        Object obj7;
        ECK8f eCK8f = this;
        androidx.compose.ui.layout.QLaNltKD qLaNltKD2 = qLaNltKD;
        int iE0iijGfH = qLaNltKD2.e0iijGfH(eCK8f.zDWsfFRp.aXYSYCVY());
        long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj), "Leading")) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g = (androidx.compose.ui.layout.QChIE25g) obj;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g != null ? qChIE25g.pIeOLUO0(jZDWsfFRp) : null;
        int iBsO5Vo = androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO0);
        int iMax = Math.max(0, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO0));
        int size2 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i11);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj2), "Trailing")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g2 = (androidx.compose.ui.layout.QChIE25g) obj2;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO1 = qChIE25g2 != null ? qChIE25g2.pIeOLUO0(fxz8mb.RFQ3AA8.mTWLV(jZDWsfFRp, -iBsO5Vo, 0, 2, null)) : null;
        int iBsO5Vo2 = iBsO5Vo + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO1);
        int iMax2 = Math.max(iMax, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO1));
        int size3 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i12);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj3), "Prefix")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g3 = (androidx.compose.ui.layout.QChIE25g) obj3;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO2 = qChIE25g3 != null ? qChIE25g3.pIeOLUO0(fxz8mb.RFQ3AA8.mTWLV(jZDWsfFRp, -iBsO5Vo2, 0, 2, null)) : null;
        int iBsO5Vo3 = iBsO5Vo2 + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO2);
        int iMax3 = Math.max(iMax2, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO2));
        int size4 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i13);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj4), "Suffix")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g4 = (androidx.compose.ui.layout.QChIE25g) obj4;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO3 = qChIE25g4 != null ? qChIE25g4.pIeOLUO0(fxz8mb.RFQ3AA8.mTWLV(jZDWsfFRp, -iBsO5Vo3, 0, 2, null)) : null;
        int iBsO5Vo4 = iBsO5Vo3 + androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO3);
        int iMax4 = Math.max(iMax3, androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO3));
        int iE0iijGfH2 = qLaNltKD2.e0iijGfH(eCK8f.zDWsfFRp.eszJ2B0a(qLaNltKD2.getLayoutDirection())) + qLaNltKD2.e0iijGfH(eCK8f.zDWsfFRp.eLbhX59K(qLaNltKD2.getLayoutDirection()));
        int i14 = -iBsO5Vo4;
        int i15 = -iE0iijGfH;
        long jYxejkub = fxz8mb.RFQ3AA8.yxejkub(jZDWsfFRp, bz1me5.AAnYcst.eLbhX59K(i14 - iE0iijGfH2, -iE0iijGfH2, eCK8f.eLbhX59K), i15);
        int size5 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                cuakH3s9 = cuakH3s9PIeOLUO0;
                obj5 = null;
                break;
            }
            obj5 = list.get(i16);
            int i17 = i16;
            cuakH3s9 = cuakH3s9PIeOLUO0;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj5), "Label")) {
                break;
            }
            i16 = i17 + 1;
            cuakH3s9PIeOLUO0 = cuakH3s9;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g5 = (androidx.compose.ui.layout.QChIE25g) obj5;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO4 = qChIE25g5 != null ? qChIE25g5.pIeOLUO0(jYxejkub) : null;
        eCK8f.eszJ2B0a.invoke(fu36n3.VVpVRy.eLbhX59K(cuakH3s9PIeOLUO4 != null ? fu36n3.SFMiYa.eszJ2B0a(cuakH3s9PIeOLUO4.yeAakhkZ(), cuakH3s9PIeOLUO4.sxIF4R1()) : fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY()));
        int size6 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i18);
            int i19 = size6;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj6), "Supporting")) {
                break;
            }
            i18++;
            size6 = i19;
        }
        androidx.compose.ui.layout.QChIE25g qChIE25g6 = (androidx.compose.ui.layout.QChIE25g) obj6;
        int iOFBLnx7 = qChIE25g6 != null ? qChIE25g6.oFBLnx7(fxz8mb.AAnYcst.uYRSwDm(j10)) : 0;
        int iMax5 = Math.max(androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO4) / 2, qLaNltKD2.e0iijGfH(eCK8f.zDWsfFRp.zDWsfFRp()));
        long jZDWsfFRp2 = fxz8mb.AAnYcst.zDWsfFRp(fxz8mb.RFQ3AA8.yxejkub(j10, i14, (i15 - iMax5) - iOFBLnx7), 0, 0, 0, 0, 11, null);
        int size7 = list.size();
        androidx.compose.ui.layout.CuakH3s9 cuakH3s10 = cuakH3s9PIeOLUO2;
        int i20 = 0;
        while (i20 < size7) {
            int i21 = size7;
            androidx.compose.ui.layout.QChIE25g qChIE25g7 = (androidx.compose.ui.layout.QChIE25g) list.get(i20);
            androidx.compose.ui.layout.CuakH3s9 cuakH3s11 = cuakH3s9PIeOLUO3;
            androidx.compose.ui.layout.CuakH3s9 cuakH3s12 = cuakH3s9PIeOLUO1;
            if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g7), "TextField")) {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO5 = qChIE25g7.pIeOLUO0(jZDWsfFRp2);
                long jZDWsfFRp3 = fxz8mb.AAnYcst.zDWsfFRp(jZDWsfFRp2, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i22);
                    int i23 = size8;
                    int i24 = i22;
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((androidx.compose.ui.layout.QChIE25g) obj7), "Hint")) {
                        break;
                    }
                    i22 = i24 + 1;
                    size8 = i23;
                }
                androidx.compose.ui.layout.QChIE25g qChIE25g8 = (androidx.compose.ui.layout.QChIE25g) obj7;
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO6 = qChIE25g8 != null ? qChIE25g8.pIeOLUO0(jZDWsfFRp3) : null;
                int iMax6 = Math.max(iMax4, Math.max(androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO5), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO6)) + iMax5 + iE0iijGfH);
                int iZPJpxWz = Kuh1mAB7.zPJpxWz(androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s12), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s10), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s11), cuakH3s9PIeOLUO5.yeAakhkZ(), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO4), androidx.compose.material3.internal.XR9Xco.bsO5Vo(cuakH3s9PIeOLUO6), eCK8f.eLbhX59K, j10, qLaNltKD2.getDensity(), eCK8f.zDWsfFRp);
                int i25 = iZPJpxWz;
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO7 = qChIE25g6 != null ? qChIE25g6.pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(fxz8mb.RFQ3AA8.mTWLV(jZDWsfFRp, 0, -iMax6, 1, null), 0, iZPJpxWz, 0, 0, 9, null)) : null;
                int iOyaOvpOs = androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO7);
                int iRjljd6i = Kuh1mAB7.rjljd6i(androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s12), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s10), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s11), cuakH3s9PIeOLUO5.sxIF4R1(), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO4), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO6), androidx.compose.material3.internal.XR9Xco.oyaOvpOs(cuakH3s9PIeOLUO7), eCK8f.eLbhX59K, j10, qLaNltKD2.getDensity(), eCK8f.zDWsfFRp);
                int i26 = iRjljd6i - iOyaOvpOs;
                int size9 = list.size();
                int i27 = 0;
                while (i27 < size9) {
                    androidx.compose.ui.layout.QChIE25g qChIE25g9 = (androidx.compose.ui.layout.QChIE25g) list.get(i27);
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g9), "Container")) {
                        int i28 = i25;
                        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i28, iRjljd6i, null, new RFQ3AA8(iRjljd6i, i28, cuakH3s9, cuakH3s12, cuakH3s10, cuakH3s11, cuakH3s9PIeOLUO5, cuakH3s9PIeOLUO4, cuakH3s9PIeOLUO6, qChIE25g9.pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(i25 != Integer.MAX_VALUE ? i25 : 0, i25, i26 != Integer.MAX_VALUE ? i26 : 0, i26)), cuakH3s9PIeOLUO7, eCK8f, qLaNltKD2), 4, null);
                    }
                    i27++;
                    eCK8f = this;
                    qLaNltKD2 = qLaNltKD;
                    i25 = i25;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i20++;
            eCK8f = this;
            qLaNltKD2 = qLaNltKD;
            cuakH3s9PIeOLUO1 = cuakH3s12;
            size7 = i21;
            cuakH3s9PIeOLUO3 = cuakH3s11;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return zDWsfFRp(nUIvmoc, list, i10, LNd998w.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return ivfTYNl(nUIvmoc, list, i10, N1vNRFSd.INSTANCE);
    }

    public final int zDWsfFRp(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10, Function2 function2) {
        Object obj;
        int iYxejkub;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int i11;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i12);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj), "Leading")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a = (androidx.compose.ui.layout.Gyx10a) obj;
        if (gyx10a != null) {
            iYxejkub = Kuh1mAB7.yxejkub(i10, gyx10a.ax4dV(IntCompanionObject.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(gyx10a, Integer.valueOf(i10))).intValue();
        } else {
            iYxejkub = i10;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i13);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj2), "Trailing")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a2 = (androidx.compose.ui.layout.Gyx10a) obj2;
        if (gyx10a2 != null) {
            iYxejkub = Kuh1mAB7.yxejkub(iYxejkub, gyx10a2.ax4dV(IntCompanionObject.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(gyx10a2, Integer.valueOf(i10))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i14);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj3), "Label")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a3 = (androidx.compose.ui.layout.Gyx10a) obj3;
        int iIntValue4 = gyx10a3 != null ? ((Number) function2.invoke(gyx10a3, Integer.valueOf(bz1me5.AAnYcst.eLbhX59K(iYxejkub, i10, this.eLbhX59K)))).intValue() : 0;
        int size4 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i15);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj4), "Prefix")) {
                break;
            }
            i15++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a4 = (androidx.compose.ui.layout.Gyx10a) obj4;
        if (gyx10a4 != null) {
            iIntValue3 = ((Number) function2.invoke(gyx10a4, Integer.valueOf(iYxejkub))).intValue();
            iYxejkub = Kuh1mAB7.yxejkub(iYxejkub, gyx10a4.ax4dV(IntCompanionObject.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i16);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj5), "Suffix")) {
                break;
            }
            i16++;
        }
        androidx.compose.ui.layout.Gyx10a gyx10a5 = (androidx.compose.ui.layout.Gyx10a) obj5;
        if (gyx10a5 != null) {
            int iIntValue5 = ((Number) function2.invoke(gyx10a5, Integer.valueOf(iYxejkub))).intValue();
            iYxejkub = Kuh1mAB7.yxejkub(iYxejkub, gyx10a5.ax4dV(IntCompanionObject.MAX_VALUE));
            i11 = iIntValue5;
        } else {
            i11 = 0;
        }
        int size6 = list.size();
        for (int i17 = 0; i17 < size6; i17++) {
            Object obj8 = list.get(i17);
            if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj8), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj8, Integer.valueOf(iYxejkub))).intValue();
                int size7 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i18);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj6), "Hint")) {
                        break;
                    }
                    i18++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a6 = (androidx.compose.ui.layout.Gyx10a) obj6;
                int iIntValue7 = gyx10a6 != null ? ((Number) function2.invoke(gyx10a6, Integer.valueOf(iYxejkub))).intValue() : 0;
                int size8 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj9 = list.get(i19);
                    if (Intrinsics.areEqual(androidx.compose.material3.internal.XR9Xco.q1ORKN((androidx.compose.ui.layout.Gyx10a) obj9), "Supporting")) {
                        obj7 = obj9;
                        break;
                    }
                    i19++;
                }
                androidx.compose.ui.layout.Gyx10a gyx10a7 = (androidx.compose.ui.layout.Gyx10a) obj7;
                return Kuh1mAB7.rjljd6i(iIntValue, iIntValue2, iIntValue3, i11, iIntValue6, iIntValue4, iIntValue7, gyx10a7 != null ? ((Number) function2.invoke(gyx10a7, Integer.valueOf(i10))).intValue() : 0, this.eLbhX59K, androidx.compose.material3.internal.XR9Xco.rtsRj(), nUIvmoc.getDensity(), this.zDWsfFRp);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
