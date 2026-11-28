package androidx.constraintlayout.compose;

import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.Y1YjOjK6;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XR9Xco implements rygu31.AAnYcst.InterfaceC2225AAnYcst, NUIvmoc {
    public final nxhfvpq.XbU7b aXYSYCVY;
    public QLaNltKD dUI84;
    public final Map eLbhX59K;
    public String eszJ2B0a = "";
    public final Map ivfTYNl;
    public final Lazy oZ7qYn;
    public fxz8mb.LNd998w osx7Pl0E;
    public int q1ORKN;
    public float qLLw0g;
    public final int[] rjljd6i;
    public int uTIfLNK0;
    public ArrayList uYRSwDm;
    public final Map zDWsfFRp;
    public final int[] zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ vdb0zgj.XbU7b $frame;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(vdb0zgj.XbU7b xbU7b) {
            super(1);
            this.$frame = xbU7b;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JmDWKvbs) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JmDWKvbs jmDWKvbs) {
            Intrinsics.checkNotNullParameter(jmDWKvbs, "$this$null");
            if (!Float.isNaN(this.$frame.osx7Pl0E) || !Float.isNaN(this.$frame.dUI84)) {
                jmDWKvbs.oqgjooY(Y1YjOjK6.eszJ2B0a(Float.isNaN(this.$frame.osx7Pl0E) ? 0.5f : this.$frame.osx7Pl0E, Float.isNaN(this.$frame.dUI84) ? 0.5f : this.$frame.dUI84));
            }
            if (!Float.isNaN(this.$frame.oZ7qYn)) {
                jmDWKvbs.dUI84(this.$frame.oZ7qYn);
            }
            if (!Float.isNaN(this.$frame.rjljd6i)) {
                jmDWKvbs.oZ7qYn(this.$frame.rjljd6i);
            }
            if (!Float.isNaN(this.$frame.zPJpxWz)) {
                jmDWKvbs.rjljd6i(this.$frame.zPJpxWz);
            }
            if (!Float.isNaN(this.$frame.qLLw0g)) {
                jmDWKvbs.uTIfLNK0(this.$frame.qLLw0g);
            }
            if (!Float.isNaN(this.$frame.q1ORKN)) {
                jmDWKvbs.zDWsfFRp(this.$frame.q1ORKN);
            }
            if (!Float.isNaN(this.$frame.uTIfLNK0)) {
                jmDWKvbs.rtsRj(this.$frame.uTIfLNK0);
            }
            if (!Float.isNaN(this.$frame.uYRSwDm) || !Float.isNaN(this.$frame.yxejkub)) {
                jmDWKvbs.zPJpxWz(Float.isNaN(this.$frame.uYRSwDm) ? 1.0f : this.$frame.uYRSwDm);
                jmDWKvbs.q1ORKN(Float.isNaN(this.$frame.yxejkub) ? 1.0f : this.$frame.yxejkub);
            }
            if (Float.isNaN(this.$frame.mTWLV)) {
                return;
            }
            jmDWKvbs.eLbhX59K(this.$frame.mTWLV);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[nxhfvpq.N1vNRFSd.AAnYcst.values().length];
            iArr[nxhfvpq.N1vNRFSd.AAnYcst.FIXED.ordinal()] = 1;
            iArr[nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT.ordinal()] = 2;
            iArr[nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT.ordinal()] = 3;
            iArr[nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT.ordinal()] = 4;
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final H8UuVVi invoke() {
            return new H8UuVVi(XR9Xco.this.osx7Pl0E());
        }
    }

    public XR9Xco() {
        nxhfvpq.XbU7b xbU7b = new nxhfvpq.XbU7b(0, 0);
        xbU7b.rOicYIrx(this);
        Unit unit = Unit.INSTANCE;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = new LinkedHashMap();
        this.zDWsfFRp = new LinkedHashMap();
        this.ivfTYNl = new LinkedHashMap();
        this.oZ7qYn = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new RFQ3AA8());
        this.rjljd6i = new int[2];
        this.zPJpxWz = new int[2];
        this.qLLw0g = Float.NaN;
        this.uYRSwDm = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0151  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0170  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x0194  */
    /* JADX WARN: Code duplicated, block: B:74:0x019a  */
    @Override // rygu31.AAnYcst.InterfaceC2225AAnYcst
    public void aXYSYCVY(nxhfvpq.N1vNRFSd constraintWidget, rygu31.AAnYcst.MY3jR measure) {
        Integer num;
        Integer num2;
        QChIE25g qChIE25g;
        CuakH3s9 cuakH3s9PIeOLUO0;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        Integer numValueOf3;
        Integer numValueOf4;
        int iIntValue2;
        boolean z10;
        Intrinsics.checkNotNullParameter(constraintWidget, "constraintWidget");
        Intrinsics.checkNotNullParameter(measure, "measure");
        Object objN84TFkA9 = constraintWidget.n84TFkA9();
        if (objN84TFkA9 instanceof QChIE25g) {
            if (JQAVH.eszJ2B0a) {
                Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((QChIE25g) objN84TFkA9));
                JQAVH.dUI84(constraintWidget);
                JQAVH.oZ7qYn(measure);
            }
            Integer[] numArr = (Integer[]) this.zDWsfFRp.get(objN84TFkA9);
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = measure.eszJ2B0a;
            Intrinsics.checkNotNullExpressionValue(aAnYcst, "measure.horizontalBehavior");
            boolean z11 = true;
            zPJpxWz(aAnYcst, measure.eLbhX59K, constraintWidget.sMxPLer, measure.zPJpxWz, ((numArr != null && (num = numArr[1]) != null) ? num.intValue() : 0) == constraintWidget.mK94T(), constraintWidget.pGHyP(), fxz8mb.AAnYcst.q1ORKN(rjljd6i().rJCQt16()), this.rjljd6i);
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = measure.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(aAnYcst2, "measure.verticalBehavior");
            zPJpxWz(aAnYcst2, measure.zDWsfFRp, constraintWidget.c1pvtY, measure.zPJpxWz, ((numArr != null && (num2 = numArr[0]) != null) ? num2.intValue() : 0) == constraintWidget.akPTh9t(), constraintWidget.zgyCN88q(), fxz8mb.AAnYcst.qLLw0g(rjljd6i().rJCQt16()), this.zPJpxWz);
            int[] iArr = this.rjljd6i;
            int i10 = iArr[0];
            int i11 = iArr[1];
            int[] iArr2 = this.zPJpxWz;
            long jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(i10, i11, iArr2[0], iArr2[1]);
            int i12 = measure.zPJpxWz;
            if (i12 == rygu31.AAnYcst.MY3jR.q1ORKN || i12 == rygu31.AAnYcst.MY3jR.uTIfLNK0) {
                if (JQAVH.eszJ2B0a) {
                    Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((QChIE25g) objN84TFkA9));
                    fxz8mb.AAnYcst.rJCQt16(jEszJ2B0a);
                }
                qChIE25g = (QChIE25g) objN84TFkA9;
                cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(jEszJ2B0a);
                oZ7qYn().put(objN84TFkA9, cuakH3s9PIeOLUO0);
                constraintWidget.bYzRfh(false);
                if (JQAVH.eszJ2B0a) {
                    Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g));
                    cuakH3s9PIeOLUO0.yeAakhkZ();
                    cuakH3s9PIeOLUO0.sxIF4R1();
                }
                Integer numValueOf5 = Integer.valueOf(cuakH3s9PIeOLUO0.yeAakhkZ());
                numValueOf = Integer.valueOf(constraintWidget.mK94T);
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                numValueOf2 = Integer.valueOf(constraintWidget.eTQUrp);
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                iIntValue = ((Number) RangesKt.coerceIn(numValueOf5, numValueOf, numValueOf2)).intValue();
                Integer numValueOf6 = Integer.valueOf(cuakH3s9PIeOLUO0.sxIF4R1());
                numValueOf3 = Integer.valueOf(constraintWidget.wtGiK9b);
                if (numValueOf3.intValue() <= 0) {
                    numValueOf3 = null;
                }
                numValueOf4 = Integer.valueOf(constraintWidget.jdF33N);
                if (numValueOf4.intValue() <= 0) {
                    numValueOf4 = null;
                }
                iIntValue2 = ((Number) RangesKt.coerceIn(numValueOf6, numValueOf3, numValueOf4)).intValue();
                if (iIntValue != cuakH3s9PIeOLUO0.yeAakhkZ()) {
                    jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(iIntValue, iIntValue, fxz8mb.AAnYcst.uTIfLNK0(jEszJ2B0a), fxz8mb.AAnYcst.qLLw0g(jEszJ2B0a));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (iIntValue2 != cuakH3s9PIeOLUO0.sxIF4R1()) {
                    jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(fxz8mb.AAnYcst.uYRSwDm(jEszJ2B0a), fxz8mb.AAnYcst.q1ORKN(jEszJ2B0a), iIntValue2, iIntValue2);
                    z10 = true;
                }
                if (z10) {
                    if (JQAVH.eszJ2B0a) {
                        Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g));
                        fxz8mb.AAnYcst.rJCQt16(jEszJ2B0a);
                    }
                    oZ7qYn().put(objN84TFkA9, qChIE25g.pIeOLUO0(jEszJ2B0a));
                    constraintWidget.bYzRfh(false);
                }
            } else {
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = measure.eszJ2B0a;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcst3 != aAnYcst4 || constraintWidget.sMxPLer != 0 || measure.aXYSYCVY != aAnYcst4 || constraintWidget.c1pvtY != 0) {
                    if (JQAVH.eszJ2B0a) {
                        Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((QChIE25g) objN84TFkA9));
                        fxz8mb.AAnYcst.rJCQt16(jEszJ2B0a);
                    }
                    qChIE25g = (QChIE25g) objN84TFkA9;
                    cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(jEszJ2B0a);
                    oZ7qYn().put(objN84TFkA9, cuakH3s9PIeOLUO0);
                    constraintWidget.bYzRfh(false);
                    if (JQAVH.eszJ2B0a) {
                        Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g));
                        cuakH3s9PIeOLUO0.yeAakhkZ();
                        cuakH3s9PIeOLUO0.sxIF4R1();
                    }
                    Integer numValueOf7 = Integer.valueOf(cuakH3s9PIeOLUO0.yeAakhkZ());
                    numValueOf = Integer.valueOf(constraintWidget.mK94T);
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    numValueOf2 = Integer.valueOf(constraintWidget.eTQUrp);
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    iIntValue = ((Number) RangesKt.coerceIn(numValueOf7, numValueOf, numValueOf2)).intValue();
                    Integer numValueOf8 = Integer.valueOf(cuakH3s9PIeOLUO0.sxIF4R1());
                    numValueOf3 = Integer.valueOf(constraintWidget.wtGiK9b);
                    if (numValueOf3.intValue() <= 0) {
                        numValueOf3 = null;
                    }
                    numValueOf4 = Integer.valueOf(constraintWidget.jdF33N);
                    if (numValueOf4.intValue() <= 0) {
                        numValueOf4 = null;
                    }
                    iIntValue2 = ((Number) RangesKt.coerceIn(numValueOf8, numValueOf3, numValueOf4)).intValue();
                    if (iIntValue != cuakH3s9PIeOLUO0.yeAakhkZ()) {
                        jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(iIntValue, iIntValue, fxz8mb.AAnYcst.uTIfLNK0(jEszJ2B0a), fxz8mb.AAnYcst.qLLw0g(jEszJ2B0a));
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (iIntValue2 != cuakH3s9PIeOLUO0.sxIF4R1()) {
                        jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(fxz8mb.AAnYcst.uYRSwDm(jEszJ2B0a), fxz8mb.AAnYcst.q1ORKN(jEszJ2B0a), iIntValue2, iIntValue2);
                        z10 = true;
                    }
                    if (z10) {
                        if (JQAVH.eszJ2B0a) {
                            Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g));
                            fxz8mb.AAnYcst.rJCQt16(jEszJ2B0a);
                        }
                        oZ7qYn().put(objN84TFkA9, qChIE25g.pIeOLUO0(jEszJ2B0a));
                        constraintWidget.bYzRfh(false);
                    }
                }
            }
            CuakH3s9 cuakH3s9 = (CuakH3s9) this.eLbhX59K.get(objN84TFkA9);
            Integer numValueOf9 = cuakH3s9 == null ? null : Integer.valueOf(cuakH3s9.yeAakhkZ());
            measure.ivfTYNl = numValueOf9 == null ? constraintWidget.akPTh9t() : numValueOf9.intValue();
            Integer numValueOf10 = cuakH3s9 != null ? Integer.valueOf(cuakH3s9.sxIF4R1()) : null;
            measure.osx7Pl0E = numValueOf10 == null ? constraintWidget.mK94T() : numValueOf10.intValue();
            int iCNOKsX = (cuakH3s9 == null || !rjljd6i().jAM6dcNA(constraintWidget)) ? Integer.MIN_VALUE : cuakH3s9.cNOKsX(androidx.compose.ui.layout.AAnYcst.eszJ2B0a());
            measure.oZ7qYn = iCNOKsX != Integer.MIN_VALUE;
            measure.dUI84 = iCNOKsX;
            Map map = this.zDWsfFRp;
            Object obj = map.get(objN84TFkA9);
            Object obj2 = obj;
            if (obj == null) {
                Integer[] numArr2 = {0, 0, Integer.MIN_VALUE};
                map.put(objN84TFkA9, numArr2);
                obj2 = numArr2;
            }
            ivfTYNl((Integer[]) obj2, measure);
            if (measure.ivfTYNl == measure.eLbhX59K && measure.osx7Pl0E == measure.zDWsfFRp) {
                z11 = false;
            }
            measure.rjljd6i = z11;
        }
    }

    public final Map dUI84() {
        return this.ivfTYNl;
    }

    public final void eLbhX59K(long j10) {
        this.aXYSYCVY.tF6en9aP(fxz8mb.AAnYcst.q1ORKN(j10));
        this.aXYSYCVY.tV9jQB5(fxz8mb.AAnYcst.qLLw0g(j10));
        this.qLLw0g = Float.NaN;
        this.q1ORKN = this.aXYSYCVY.akPTh9t();
        this.uTIfLNK0 = this.aXYSYCVY.mK94T();
    }

    public final void ivfTYNl(Integer[] numArr, rygu31.AAnYcst.MY3jR mY3jR) {
        numArr[0] = Integer.valueOf(mY3jR.ivfTYNl);
        numArr[1] = Integer.valueOf(mY3jR.osx7Pl0E);
        numArr[2] = Integer.valueOf(mY3jR.dUI84);
    }

    public final Map oZ7qYn() {
        return this.eLbhX59K;
    }

    public final fxz8mb.LNd998w osx7Pl0E() {
        fxz8mb.LNd998w lNd998w = this.osx7Pl0E;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("density");
        throw null;
    }

    public final long q1ORKN(long j10, fxz8mb.AXWzg4r layoutDirection, SFMiYa constraintSet, List measurables, int i10, QLaNltKD measureScope) {
        String string;
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        Intrinsics.checkNotNullParameter(measureScope, "measureScope");
        uYRSwDm(measureScope);
        yxejkub(measureScope);
        rjljd6i().yxejkub(fxz8mb.AAnYcst.zPJpxWz(j10) ? vdb0zgj.AAnYcst.eszJ2B0a(fxz8mb.AAnYcst.q1ORKN(j10)) : vdb0zgj.AAnYcst.ivfTYNl().q1ORKN(fxz8mb.AAnYcst.uYRSwDm(j10)));
        rjljd6i().dUI84(fxz8mb.AAnYcst.rjljd6i(j10) ? vdb0zgj.AAnYcst.eszJ2B0a(fxz8mb.AAnYcst.qLLw0g(j10)) : vdb0zgj.AAnYcst.ivfTYNl().q1ORKN(fxz8mb.AAnYcst.uTIfLNK0(j10)));
        rjljd6i().oyaOvpOs(j10);
        rjljd6i().rtsRj(layoutDirection);
        uTIfLNK0();
        if (constraintSet.eszJ2B0a(measurables)) {
            rjljd6i().zPJpxWz();
            constraintSet.aXYSYCVY(rjljd6i(), measurables);
            JQAVH.zDWsfFRp(rjljd6i(), measurables);
            rjljd6i().eszJ2B0a(this.aXYSYCVY);
        } else {
            JQAVH.zDWsfFRp(rjljd6i(), measurables);
        }
        eLbhX59K(j10);
        this.aXYSYCVY.hOufK();
        if (JQAVH.eszJ2B0a) {
            this.aXYSYCVY.pfHToxF("ConstraintLayout");
            ArrayList<nxhfvpq.N1vNRFSd> arrayListOwktvLvb = this.aXYSYCVY.owktvLvb();
            Intrinsics.checkNotNullExpressionValue(arrayListOwktvLvb, "root.children");
            for (nxhfvpq.N1vNRFSd n1vNRFSd : arrayListOwktvLvb) {
                Object objN84TFkA9 = n1vNRFSd.n84TFkA9();
                QChIE25g qChIE25g = objN84TFkA9 instanceof QChIE25g ? (QChIE25g) objN84TFkA9 : null;
                Object objEszJ2B0a = qChIE25g == null ? null : androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g);
                String str = "NOTAG";
                if (objEszJ2B0a != null && (string = objEszJ2B0a.toString()) != null) {
                    str = string;
                }
                n1vNRFSd.pfHToxF(str);
            }
            Intrinsics.stringPlus("ConstraintLayout is asked to measure with ", fxz8mb.AAnYcst.rJCQt16(j10));
            JQAVH.dUI84(this.aXYSYCVY);
            for (nxhfvpq.N1vNRFSd child : this.aXYSYCVY.owktvLvb()) {
                Intrinsics.checkNotNullExpressionValue(child, "child");
                JQAVH.dUI84(child);
            }
        }
        this.aXYSYCVY.dQccS3(i10);
        nxhfvpq.XbU7b xbU7b = this.aXYSYCVY;
        xbU7b.lAA5v0F(xbU7b.t6NhO2(), 0, 0, 0, 0, 0, 0, 0, 0);
        for (nxhfvpq.N1vNRFSd n1vNRFSd2 : this.aXYSYCVY.owktvLvb()) {
            Object objN84TFkA10 = n1vNRFSd2.n84TFkA9();
            if (objN84TFkA10 instanceof QChIE25g) {
                CuakH3s9 cuakH3s9 = (CuakH3s9) this.eLbhX59K.get(objN84TFkA10);
                Integer numValueOf = cuakH3s9 == null ? null : Integer.valueOf(cuakH3s9.yeAakhkZ());
                Integer numValueOf2 = cuakH3s9 == null ? null : Integer.valueOf(cuakH3s9.sxIF4R1());
                int iAkPTh9t = n1vNRFSd2.akPTh9t();
                if (numValueOf != null && iAkPTh9t == numValueOf.intValue()) {
                    int iMK94T = n1vNRFSd2.mK94T();
                    if (numValueOf2 != null && iMK94T == numValueOf2.intValue()) {
                    }
                }
                if (JQAVH.eszJ2B0a) {
                    Objects.toString(androidx.compose.ui.layout.H8UuVVi.eszJ2B0a((QChIE25g) objN84TFkA10));
                    n1vNRFSd2.akPTh9t();
                    n1vNRFSd2.mK94T();
                }
                oZ7qYn().put(objN84TFkA10, ((QChIE25g) objN84TFkA10).pIeOLUO0(fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(n1vNRFSd2.akPTh9t(), n1vNRFSd2.mK94T())));
            }
        }
        if (JQAVH.eszJ2B0a) {
            this.aXYSYCVY.akPTh9t();
            this.aXYSYCVY.mK94T();
        }
        return fxz8mb.O5Z56VT6.eszJ2B0a(this.aXYSYCVY.akPTh9t(), this.aXYSYCVY.mK94T());
    }

    public final void qLLw0g(CuakH3s9.MY3jR mY3jR, List measurables) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        if (this.ivfTYNl.isEmpty()) {
            for (nxhfvpq.N1vNRFSd n1vNRFSd : this.aXYSYCVY.owktvLvb()) {
                Object objN84TFkA9 = n1vNRFSd.n84TFkA9();
                if (objN84TFkA9 instanceof QChIE25g) {
                    this.ivfTYNl.put(objN84TFkA9, new vdb0zgj.XbU7b(n1vNRFSd.uYRSwDm.oZ7qYn()));
                }
            }
        }
        int size = measurables.size() - 1;
        if (size >= 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                QChIE25g qChIE25g = (QChIE25g) measurables.get(i10);
                vdb0zgj.XbU7b xbU7b = (vdb0zgj.XbU7b) dUI84().get(qChIE25g);
                if (xbU7b == null) {
                    return;
                }
                if (xbU7b.eLbhX59K()) {
                    vdb0zgj.XbU7b xbU7b2 = (vdb0zgj.XbU7b) dUI84().get(qChIE25g);
                    Intrinsics.checkNotNull(xbU7b2);
                    int i12 = xbU7b2.aXYSYCVY;
                    vdb0zgj.XbU7b xbU7b3 = (vdb0zgj.XbU7b) dUI84().get(qChIE25g);
                    Intrinsics.checkNotNull(xbU7b3);
                    int i13 = xbU7b3.eLbhX59K;
                    CuakH3s9 cuakH3s9 = (CuakH3s9) oZ7qYn().get(qChIE25g);
                    if (cuakH3s9 != null) {
                        CuakH3s9.MY3jR.qLLw0g(mY3jR, cuakH3s9, fxz8mb.U080F.eszJ2B0a(i12, i13), 0.0f, 2, null);
                    }
                } else {
                    AAnYcst aAnYcst = new AAnYcst(xbU7b);
                    vdb0zgj.XbU7b xbU7b4 = (vdb0zgj.XbU7b) dUI84().get(qChIE25g);
                    Intrinsics.checkNotNull(xbU7b4);
                    int i14 = xbU7b4.aXYSYCVY;
                    vdb0zgj.XbU7b xbU7b5 = (vdb0zgj.XbU7b) dUI84().get(qChIE25g);
                    Intrinsics.checkNotNull(xbU7b5);
                    int i15 = xbU7b5.eLbhX59K;
                    float f10 = Float.isNaN(xbU7b.uTIfLNK0) ? 0.0f : xbU7b.uTIfLNK0;
                    CuakH3s9 cuakH3s10 = (CuakH3s9) oZ7qYn().get(qChIE25g);
                    if (cuakH3s10 != null) {
                        mY3jR.bsO5Vo(cuakH3s10, i14, i15, f10, aAnYcst);
                    }
                }
                if (i11 > size) {
                    break;
                } else {
                    i10 = i11;
                }
            }
        }
        if (Jg4Z0Io9.BOUNDS == null) {
            zDWsfFRp();
        }
    }

    public final H8UuVVi rjljd6i() {
        return (H8UuVVi) this.oZ7qYn.getValue();
    }

    public final void uTIfLNK0() {
        this.eLbhX59K.clear();
        this.zDWsfFRp.clear();
        this.ivfTYNl.clear();
    }

    public final void uYRSwDm(fxz8mb.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(lNd998w, "<set-?>");
        this.osx7Pl0E = lNd998w;
    }

    public final void yxejkub(QLaNltKD qLaNltKD) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<set-?>");
        this.dUI84 = qLaNltKD;
    }

    public void zDWsfFRp() {
        nxhfvpq.N1vNRFSd n1vNRFSd;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{ ");
        sb2.append("  root: {");
        sb2.append("interpolated: { left:  0,");
        sb2.append("  top:  0,");
        sb2.append("  right:   " + this.aXYSYCVY.akPTh9t() + " ,");
        sb2.append("  bottom:  " + this.aXYSYCVY.mK94T() + " ,");
        sb2.append(" } }");
        for (nxhfvpq.N1vNRFSd n1vNRFSd2 : this.aXYSYCVY.owktvLvb()) {
            Object objN84TFkA9 = n1vNRFSd2.n84TFkA9();
            if (objN84TFkA9 instanceof QChIE25g) {
                vdb0zgj.XbU7b xbU7b = null;
                if (n1vNRFSd2.yxejkub == null) {
                    QChIE25g qChIE25g = (QChIE25g) objN84TFkA9;
                    Object objEszJ2B0a = androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g);
                    if (objEszJ2B0a == null) {
                        objEszJ2B0a = VVpVRy.eszJ2B0a(qChIE25g);
                    }
                    n1vNRFSd2.yxejkub = objEszJ2B0a == null ? null : objEszJ2B0a.toString();
                }
                vdb0zgj.XbU7b xbU7b2 = (vdb0zgj.XbU7b) this.ivfTYNl.get(objN84TFkA9);
                if (xbU7b2 != null && (n1vNRFSd = xbU7b2.eszJ2B0a) != null) {
                    xbU7b = n1vNRFSd.uYRSwDm;
                }
                if (xbU7b != null) {
                    sb2.append(' ' + ((Object) n1vNRFSd2.yxejkub) + ": {");
                    sb2.append(" interpolated : ");
                    xbU7b.zDWsfFRp(sb2, true);
                    sb2.append("}, ");
                }
            } else if (n1vNRFSd2 instanceof nxhfvpq.GU39Hcg) {
                sb2.append(' ' + ((Object) n1vNRFSd2.yxejkub) + ": {");
                nxhfvpq.GU39Hcg gU39Hcg = (nxhfvpq.GU39Hcg) n1vNRFSd2;
                if (gU39Hcg.jAMNa31d() == 0) {
                    sb2.append(" type: 'hGuideline', ");
                } else {
                    sb2.append(" type: 'vGuideline', ");
                }
                sb2.append(" interpolated: ");
                sb2.append(" { left: " + gU39Hcg.oqgjooY() + ", top: " + gU39Hcg.htsFy() + ", right: " + (gU39Hcg.oqgjooY() + gU39Hcg.akPTh9t()) + ", bottom: " + (gU39Hcg.htsFy() + gU39Hcg.mK94T()) + " }");
                sb2.append("}, ");
            }
        }
        sb2.append(" }");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "json.toString()");
        this.eszJ2B0a = string;
    }

    public final boolean zPJpxWz(nxhfvpq.N1vNRFSd.AAnYcst aAnYcst, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int[] iArr) {
        int i14 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i14 == 1) {
            iArr[0] = i10;
            iArr[1] = i10;
            return false;
        }
        if (i14 == 2) {
            iArr[0] = 0;
            iArr[1] = i13;
            return true;
        }
        if (i14 != 3) {
            if (i14 == 4) {
                iArr[0] = i13;
                iArr[1] = i13;
                return false;
            }
            throw new IllegalStateException((aAnYcst + " is not supported").toString());
        }
        if (JQAVH.eszJ2B0a) {
            Intrinsics.stringPlus("Measure strategy ", Integer.valueOf(i12));
            Intrinsics.stringPlus("DW ", Integer.valueOf(i11));
            Intrinsics.stringPlus("ODR ", Boolean.valueOf(z10));
            Intrinsics.stringPlus("IRH ", Boolean.valueOf(z11));
        }
        boolean z12 = z11 || ((i12 == rygu31.AAnYcst.MY3jR.q1ORKN || i12 == rygu31.AAnYcst.MY3jR.uTIfLNK0) && (i12 == rygu31.AAnYcst.MY3jR.uTIfLNK0 || i11 != 1 || z10));
        if (JQAVH.eszJ2B0a) {
            Intrinsics.stringPlus("UD ", Boolean.valueOf(z12));
        }
        iArr[0] = z12 ? i10 : 0;
        if (!z12) {
            i10 = i13;
        }
        iArr[1] = i10;
        return !z12;
    }

    @Override // rygu31.AAnYcst.InterfaceC2225AAnYcst
    public void eszJ2B0a() {
    }
}
