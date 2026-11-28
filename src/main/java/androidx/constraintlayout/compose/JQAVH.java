package androidx.constraintlayout.compose;

import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.layout.UvR31Td;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static final boolean eszJ2B0a = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements UvR31Td {
        public final /* synthetic */ U080F aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ XR9Xco eszJ2B0a;
        public final /* synthetic */ FjjWA4N zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ List<QChIE25g> $measurables;
            final /* synthetic */ XR9Xco $measurer;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(XR9Xco xR9Xco, List<? extends QChIE25g> list) {
                super(1);
                this.$measurer = xR9Xco;
                this.$measurables = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CuakH3s9.MY3jR layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                this.$measurer.qLLw0g(layout, this.$measurables);
            }
        }

        public AAnYcst(XR9Xco xR9Xco, U080F u080f, int i10, FjjWA4N fjjWA4N) {
            this.eszJ2B0a = xR9Xco;
            this.aXYSYCVY = u080f;
            this.eLbhX59K = i10;
            this.zDWsfFRp = fjjWA4N;
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int maxIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.MY3jR.eszJ2B0a(this, nUIvmoc, list, i10);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.MY3jR.aXYSYCVY(this, nUIvmoc, list, i10);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final O0DWnU mo12measure3p2s80s(QLaNltKD MeasurePolicy, List measurables, long j10) {
            Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            long jQ1ORKN = this.eszJ2B0a.q1ORKN(j10, MeasurePolicy.getLayoutDirection(), this.aXYSYCVY, measurables, this.eLbhX59K, MeasurePolicy);
            this.zDWsfFRp.getValue();
            return QLaNltKD.fJF5ikJ(MeasurePolicy, fxz8mb.NUIvmoc.dUI84(jQ1ORKN), fxz8mb.NUIvmoc.osx7Pl0E(jQ1ORKN), null, new MY3jR(this.eszJ2B0a, measurables), 4, null);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.MY3jR.eLbhX59K(this, nUIvmoc, list, i10);
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        public int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
            return UvR31Td.MY3jR.zDWsfFRp(this, nUIvmoc, list, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ U080F $constraintSet;
        final /* synthetic */ FjjWA4N $remeasureRequesterState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(FjjWA4N fjjWA4N, U080F u080f) {
            super(0);
            this.$remeasureRequesterState = fjjWA4N;
            this.$constraintSet = u080f;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m289invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m289invoke() {
            FjjWA4N fjjWA4N = this.$remeasureRequesterState;
            fjjWA4N.setValue(Boolean.valueOf(!((Boolean) fjjWA4N.getValue()).booleanValue()));
            this.$constraintSet.osx7Pl0E(true);
        }
    }

    public static final String dUI84(nxhfvpq.N1vNRFSd n1vNRFSd) {
        return ((Object) n1vNRFSd.bsO5Vo()) + " width " + n1vNRFSd.akPTh9t() + " minWidth " + n1vNRFSd.myMyVU() + " maxWidth " + n1vNRFSd.d3penA() + " height " + n1vNRFSd.mK94T() + " minHeight " + n1vNRFSd.f4bPf() + " maxHeight " + n1vNRFSd.ceTXybVl() + " HDB " + n1vNRFSd.wtGiK9b() + " VDB " + n1vNRFSd.jNLC3lHE() + " MCW " + n1vNRFSd.sMxPLer + " MCH " + n1vNRFSd.c1pvtY + " percentW " + n1vNRFSd.nyeBEo + " percentH " + n1vNRFSd.gA0EO;
    }

    public static final Object ivfTYNl() {
        return new MY3jR();
    }

    public static final String oZ7qYn(rygu31.AAnYcst.MY3jR mY3jR) {
        return "measure strategy is ";
    }

    public static final Pair osx7Pl0E(int i10, Bv3FS scope, FjjWA4N remeasureRequesterState, XR9Xco measurer, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(remeasureRequesterState, "remeasureRequesterState");
        Intrinsics.checkNotNullParameter(measurer, "measurer");
        sFMiYa.myMyVU(-441911751);
        sFMiYa.myMyVU(-3687241);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new U080F(scope);
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.bzHsCEa();
        U080F u080f = (U080F) objSgXstV;
        Integer numValueOf = Integer.valueOf(i10);
        sFMiYa.myMyVU(-3686930);
        boolean zMTWLV = sFMiYa.mTWLV(numValueOf);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = TuplesKt.to(new AAnYcst(measurer, u080f, i10, remeasureRequesterState), new RFQ3AA8(remeasureRequesterState, u080f));
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.bzHsCEa();
        Pair pair = (Pair) objSgXstV2;
        sFMiYa.bzHsCEa();
        return pair;
    }

    public static final void zDWsfFRp(H8UuVVi state, List measurables) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        int size = measurables.size() - 1;
        if (size < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            QChIE25g qChIE25g = (QChIE25g) measurables.get(i10);
            Object objEszJ2B0a = androidx.compose.ui.layout.H8UuVVi.eszJ2B0a(qChIE25g);
            if (objEszJ2B0a == null && (objEszJ2B0a = VVpVRy.eszJ2B0a(qChIE25g)) == null) {
                objEszJ2B0a = ivfTYNl();
            }
            state.oZ7qYn(objEszJ2B0a, qChIE25g);
            Object objAXYSYCVY = VVpVRy.aXYSYCVY(qChIE25g);
            if (objAXYSYCVY != null && (objAXYSYCVY instanceof String) && (objEszJ2B0a instanceof String)) {
                state.q1ORKN((String) objEszJ2B0a, (String) objAXYSYCVY);
            }
            if (i11 > size) {
                return;
            } else {
                i10 = i11;
            }
        }
    }
}
