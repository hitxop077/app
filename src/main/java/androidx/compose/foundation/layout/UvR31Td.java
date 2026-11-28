package androidx.compose.foundation.layout;

import androidx.compose.runtime.AWBQ0Hz;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td implements androidx.compose.ui.layout.AliKj1I, androidx.compose.ui.modifier.LNd998w, androidx.compose.ui.modifier.JQAVH {
    public final androidx.compose.runtime.FjjWA4N ivfTYNl;
    public final androidx.compose.runtime.FjjWA4N osx7Pl0E;
    public final ANa7XE zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $left;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ int $top;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i10, int i11) {
            super(1);
            this.$placeable = cuakH3s9;
            this.$left = i10;
            this.$top = i11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, this.$placeable, this.$left, this.$top, 0.0f, 4, null);
        }
    }

    public UvR31Td(ANa7XE aNa7XE) {
        this.zDWsfFRp = aNa7XE;
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(aNa7XE, null, 2, null);
        this.osx7Pl0E = AWBQ0Hz.ivfTYNl(aNa7XE, null, 2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UvR31Td) {
            return Intrinsics.areEqual(((UvR31Td) obj).zDWsfFRp, this.zDWsfFRp);
        }
        return false;
    }

    @Override // androidx.compose.ui.modifier.JQAVH
    public androidx.compose.ui.modifier.Bv3FS getKey() {
        return IDClkQ0.eszJ2B0a();
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode();
    }

    @Override // androidx.compose.ui.modifier.LNd998w
    public void oZ7qYn(androidx.compose.ui.modifier.Lx1jI lx1jI) {
        ANa7XE aNa7XE = (ANa7XE) lx1jI.yxejkub(IDClkQ0.eszJ2B0a());
        uYRSwDm(IvVqPzQ.dUI84(this.zDWsfFRp, aNa7XE));
        uTIfLNK0(IvVqPzQ.rjljd6i(aNa7XE, this.zDWsfFRp));
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        int iEszJ2B0a = qLLw0g().eszJ2B0a(qLaNltKD, qLaNltKD.getLayoutDirection());
        int iAXYSYCVY = qLLw0g().aXYSYCVY(qLaNltKD);
        int iELbhX59K = qLLw0g().eLbhX59K(qLaNltKD, qLaNltKD.getLayoutDirection()) + iEszJ2B0a;
        int iZDWsfFRp = qLLw0g().zDWsfFRp(qLaNltKD) + iAXYSYCVY;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(j10, -iELbhX59K, -iZDWsfFRp));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.RFQ3AA8.rjljd6i(j10, cuakH3s9PIeOLUO0.yeAakhkZ() + iELbhX59K), fxz8mb.RFQ3AA8.oZ7qYn(j10, cuakH3s9PIeOLUO0.sxIF4R1() + iZDWsfFRp), null, new MY3jR(cuakH3s9PIeOLUO0, iEszJ2B0a, iAXYSYCVY), 4, null);
    }

    @Override // androidx.compose.ui.modifier.JQAVH
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public ANa7XE getValue() {
        return zDWsfFRp();
    }

    public final ANa7XE qLLw0g() {
        return (ANa7XE) this.ivfTYNl.getValue();
    }

    public final void uTIfLNK0(ANa7XE aNa7XE) {
        this.osx7Pl0E.setValue(aNa7XE);
    }

    public final void uYRSwDm(ANa7XE aNa7XE) {
        this.ivfTYNl.setValue(aNa7XE);
    }

    public final ANa7XE zDWsfFRp() {
        return (ANa7XE) this.osx7Pl0E.getValue();
    }
}
