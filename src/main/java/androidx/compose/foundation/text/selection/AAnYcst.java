package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.ECK8f;
import androidx.compose.ui.text.Kuh1mAB7;
import androidx.compose.ui.text.QLaNltKD;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public final long aXYSYCVY;
    public androidx.compose.ui.text.LNd998w dUI84;
    public final QLaNltKD eLbhX59K;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;
    public final AfGFIA ivfTYNl;
    public long osx7Pl0E;
    public final androidx.compose.ui.text.input.AfGFIA zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AAnYcst(androidx.compose.ui.text.LNd998w lNd998w, long j10, QLaNltKD qLaNltKD, androidx.compose.ui.text.input.AfGFIA afGFIA, AfGFIA afGFIA2, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, j10, qLaNltKD, afGFIA, afGFIA2);
    }

    public static /* synthetic */ int oZ7qYn(AAnYcst aAnYcst, QLaNltKD qLaNltKD, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = aAnYcst.bzHsCEa();
        }
        return aAnYcst.dUI84(qLaNltKD, i10);
    }

    public static /* synthetic */ int qLLw0g(AAnYcst aAnYcst, QLaNltKD qLaNltKD, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = aAnYcst.jNLC3lHE();
        }
        return aAnYcst.zPJpxWz(qLaNltKD, i10);
    }

    public static /* synthetic */ int rtsRj(AAnYcst aAnYcst, QLaNltKD qLaNltKD, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i11 & 1) != 0) {
            i10 = aAnYcst.gOqrBax();
        }
        return aAnYcst.jAM6dcNA(qLaNltKD, i10);
    }

    public static /* synthetic */ int yxejkub(AAnYcst aAnYcst, QLaNltKD qLaNltKD, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = aAnYcst.gOqrBax();
        }
        return aAnYcst.uYRSwDm(qLaNltKD, i10);
    }

    public final AAnYcst aNB31q() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (c1pvtY()) {
                sgXstV();
            } else {
                fIz14cTt();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst aXYSYCVY(Function1 function1) {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (Kuh1mAB7.oZ7qYn(this.osx7Pl0E)) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseLeftOr$lambda$4");
                function1.invoke(this);
            } else if (c1pvtY()) {
                hOK23P5(Kuh1mAB7.q1ORKN(this.osx7Pl0E));
            } else {
                hOK23P5(Kuh1mAB7.qLLw0g(this.osx7Pl0E));
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AfGFIA bsO5Vo() {
        return this.ivfTYNl;
    }

    public final int bzHsCEa() {
        return this.zDWsfFRp.aXYSYCVY(Kuh1mAB7.qLLw0g(this.osx7Pl0E));
    }

    public final boolean c1pvtY() {
        QLaNltKD qLaNltKD = this.eLbhX59K;
        return (qLaNltKD != null ? qLaNltKD.eImdmIyv(gOqrBax()) : null) != androidx.compose.ui.text.style.HicDZW.Rtl;
    }

    public final AAnYcst ceTXybVl() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (c1pvtY()) {
                wtGiK9b();
            } else {
                fk0tr();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst d3penA() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (c1pvtY()) {
                gA0EO();
            } else {
                egsKh();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final int dUI84(QLaNltKD qLaNltKD, int i10) {
        return this.zDWsfFRp.eszJ2B0a(qLaNltKD.yxejkub(qLaNltKD.rJCQt16(i10), true));
    }

    public final int eImdmIyv(QLaNltKD qLaNltKD, int i10) {
        int iGOqrBax = gOqrBax();
        if (this.ivfTYNl.eszJ2B0a() == null) {
            this.ivfTYNl.eLbhX59K(Float.valueOf(qLaNltKD.ivfTYNl(iGOqrBax).rjljd6i()));
        }
        int iRJCQt16 = qLaNltKD.rJCQt16(iGOqrBax) + i10;
        if (iRJCQt16 < 0) {
            return 0;
        }
        if (iRJCQt16 >= qLaNltKD.uYRSwDm()) {
            return sMxPLer().length();
        }
        float fUTIfLNK0 = qLaNltKD.uTIfLNK0(iRJCQt16) - 1;
        Float fEszJ2B0a = this.ivfTYNl.eszJ2B0a();
        Intrinsics.checkNotNull(fEszJ2B0a);
        float fFloatValue = fEszJ2B0a.floatValue();
        if ((c1pvtY() && fFloatValue >= qLaNltKD.oyaOvpOs(iRJCQt16)) || (!c1pvtY() && fFloatValue <= qLaNltKD.rtsRj(iRJCQt16))) {
            return qLaNltKD.yxejkub(iRJCQt16, true);
        }
        return this.zDWsfFRp.eszJ2B0a(qLaNltKD.c1pvtY(fu36n3.GU39Hcg.eszJ2B0a(fEszJ2B0a.floatValue(), fUTIfLNK0)));
    }

    public final AAnYcst eLbhX59K(Function1 function1) {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (Kuh1mAB7.oZ7qYn(this.osx7Pl0E)) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseRightOr$lambda$5");
                function1.invoke(this);
            } else if (c1pvtY()) {
                hOK23P5(Kuh1mAB7.qLLw0g(this.osx7Pl0E));
            } else {
                hOK23P5(Kuh1mAB7.q1ORKN(this.osx7Pl0E));
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst eTQUrp() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (c1pvtY()) {
                fk0tr();
            } else {
                wtGiK9b();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst egsKh() {
        Integer numOyaOvpOs;
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0 && (numOyaOvpOs = oyaOvpOs()) != null) {
            hOK23P5(numOyaOvpOs.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final int eszJ2B0a(int i10) {
        return RangesKt.coerceAtMost(i10, sMxPLer().length() - 1);
    }

    public final AAnYcst f4bPf() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            hOK23P5(sMxPLer().length());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst fIz14cTt() {
        Integer numRjljd6i;
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0 && (numRjljd6i = rjljd6i()) != null) {
            hOK23P5(numRjljd6i.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst fk0tr() {
        int iRJCQt16;
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0 && (iRJCQt16 = rJCQt16()) != -1) {
            hOK23P5(iRJCQt16);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst gA0EO() {
        Integer numUTIfLNK0;
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0 && (numUTIfLNK0 = uTIfLNK0()) != null) {
            hOK23P5(numUTIfLNK0.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final int gOqrBax() {
        return this.zDWsfFRp.aXYSYCVY(Kuh1mAB7.rjljd6i(this.osx7Pl0E));
    }

    public final void hOK23P5(int i10) {
        yiLiUsMh(i10, i10);
    }

    public final androidx.compose.ui.text.LNd998w ivfTYNl() {
        return this.dUI84;
    }

    public final int jAM6dcNA(QLaNltKD qLaNltKD, int i10) {
        while (i10 > 0) {
            long jWtGiK9b = qLaNltKD.wtGiK9b(eszJ2B0a(i10));
            if (Kuh1mAB7.uYRSwDm(jWtGiK9b) < i10) {
                return this.zDWsfFRp.eszJ2B0a(Kuh1mAB7.uYRSwDm(jWtGiK9b));
            }
            i10--;
        }
        return 0;
    }

    public final int jNLC3lHE() {
        return this.zDWsfFRp.aXYSYCVY(Kuh1mAB7.q1ORKN(this.osx7Pl0E));
    }

    public final AAnYcst jdF33N() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            int iEszJ2B0a = androidx.compose.foundation.text.EY5bX.eszJ2B0a(sMxPLer(), Kuh1mAB7.qLLw0g(this.osx7Pl0E));
            if (iEszJ2B0a == Kuh1mAB7.qLLw0g(this.osx7Pl0E) && iEszJ2B0a != sMxPLer().length()) {
                iEszJ2B0a = androidx.compose.foundation.text.EY5bX.eszJ2B0a(sMxPLer(), iEszJ2B0a + 1);
            }
            hOK23P5(iEszJ2B0a);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst m7KrVcu() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            yiLiUsMh(0, sMxPLer().length());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst mK94T() {
        QLaNltKD qLaNltKD;
        if (sMxPLer().length() > 0 && (qLaNltKD = this.eLbhX59K) != null) {
            hOK23P5(eImdmIyv(qLaNltKD, 1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final androidx.compose.ui.text.input.AfGFIA mTWLV() {
        return this.zDWsfFRp;
    }

    public final AAnYcst myMyVU() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            hOK23P5(0);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final long n84TFkA9() {
        return this.osx7Pl0E;
    }

    public final AAnYcst nyeBEo() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (c1pvtY()) {
                egsKh();
            } else {
                gA0EO();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final Integer osx7Pl0E() {
        QLaNltKD qLaNltKD = this.eLbhX59K;
        if (qLaNltKD != null) {
            return Integer.valueOf(oZ7qYn(this, qLaNltKD, 0, 1, null));
        }
        return null;
    }

    public final Integer oyaOvpOs() {
        QLaNltKD qLaNltKD = this.eLbhX59K;
        if (qLaNltKD != null) {
            return Integer.valueOf(rtsRj(this, qLaNltKD, 0, 1, null));
        }
        return null;
    }

    public final int q1ORKN() {
        return androidx.compose.foundation.text.Qq2TyU2J.eszJ2B0a(this.dUI84.qLLw0g(), Kuh1mAB7.rjljd6i(this.osx7Pl0E));
    }

    public final int rJCQt16() {
        return androidx.compose.foundation.text.Qq2TyU2J.aXYSYCVY(this.dUI84.qLLw0g(), Kuh1mAB7.rjljd6i(this.osx7Pl0E));
    }

    public final Integer rjljd6i() {
        QLaNltKD qLaNltKD = this.eLbhX59K;
        if (qLaNltKD != null) {
            return Integer.valueOf(qLLw0g(this, qLaNltKD, 0, 1, null));
        }
        return null;
    }

    public final String sMxPLer() {
        return this.dUI84.qLLw0g();
    }

    public final AAnYcst sVizei() {
        QLaNltKD qLaNltKD;
        if (sMxPLer().length() > 0 && (qLaNltKD = this.eLbhX59K) != null) {
            hOK23P5(eImdmIyv(qLaNltKD, -1));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst sgXstV() {
        Integer numOsx7Pl0E;
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0 && (numOsx7Pl0E = osx7Pl0E()) != null) {
            hOK23P5(numOsx7Pl0E.intValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final Integer uTIfLNK0() {
        QLaNltKD qLaNltKD = this.eLbhX59K;
        if (qLaNltKD != null) {
            return Integer.valueOf(yxejkub(this, qLaNltKD, 0, 1, null));
        }
        return null;
    }

    public final int uYRSwDm(QLaNltKD qLaNltKD, int i10) {
        while (i10 < this.eszJ2B0a.length()) {
            long jWtGiK9b = qLaNltKD.wtGiK9b(eszJ2B0a(i10));
            if (Kuh1mAB7.rjljd6i(jWtGiK9b) > i10) {
                return this.zDWsfFRp.eszJ2B0a(Kuh1mAB7.rjljd6i(jWtGiK9b));
            }
            i10++;
        }
        return this.eszJ2B0a.length();
    }

    public final AAnYcst wtGiK9b() {
        int iQ1ORKN;
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0 && (iQ1ORKN = q1ORKN()) != -1) {
            hOK23P5(iQ1ORKN);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst ydGaB1bU() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            if (c1pvtY()) {
                fIz14cTt();
            } else {
                sgXstV();
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final void yiLiUsMh(int i10, int i11) {
        this.osx7Pl0E = ECK8f.aXYSYCVY(i10, i11);
    }

    public final AAnYcst z3luKc() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            int iAXYSYCVY = androidx.compose.foundation.text.EY5bX.aXYSYCVY(sMxPLer(), Kuh1mAB7.q1ORKN(this.osx7Pl0E));
            if (iAXYSYCVY == Kuh1mAB7.q1ORKN(this.osx7Pl0E) && iAXYSYCVY != 0) {
                iAXYSYCVY = androidx.compose.foundation.text.EY5bX.aXYSYCVY(sMxPLer(), iAXYSYCVY - 1);
            }
            hOK23P5(iAXYSYCVY);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final AAnYcst zDWsfFRp() {
        bsO5Vo().aXYSYCVY();
        if (sMxPLer().length() > 0) {
            hOK23P5(Kuh1mAB7.rjljd6i(this.osx7Pl0E));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final int zPJpxWz(QLaNltKD qLaNltKD, int i10) {
        return this.zDWsfFRp.eszJ2B0a(qLaNltKD.n84TFkA9(qLaNltKD.rJCQt16(i10)));
    }

    public AAnYcst(androidx.compose.ui.text.LNd998w lNd998w, long j10, QLaNltKD qLaNltKD, androidx.compose.ui.text.input.AfGFIA afGFIA, AfGFIA afGFIA2) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = j10;
        this.eLbhX59K = qLaNltKD;
        this.zDWsfFRp = afGFIA;
        this.ivfTYNl = afGFIA2;
        this.osx7Pl0E = j10;
        this.dUI84 = lNd998w;
    }

    public final AAnYcst rrOpSI() {
        if (sMxPLer().length() > 0) {
            this.osx7Pl0E = ECK8f.aXYSYCVY(Kuh1mAB7.uYRSwDm(this.aXYSYCVY), Kuh1mAB7.rjljd6i(this.osx7Pl0E));
        }
        Intrinsics.checkNotNull(this, gVZkz.IKWcgRhngvp);
        return this;
    }
}
