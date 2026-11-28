package androidx.compose.foundation.text;

import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk implements androidx.compose.ui.layout.AliKj1I {
    public final Function0 dUI84;
    public final int ivfTYNl;
    public final androidx.compose.ui.text.input.ZnYtB8l osx7Pl0E;
    public final AL02fFI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ int $width;
        final /* synthetic */ VI3TfJlk this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.QLaNltKD qLaNltKD, VI3TfJlk vI3TfJlk, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i10) {
            super(1);
            this.$this_measure = qLaNltKD;
            this.this$0 = vI3TfJlk;
            this.$placeable = cuakH3s9;
            this.$width = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.QLaNltKD qLaNltKD = this.$this_measure;
            int iZDWsfFRp = this.this$0.zDWsfFRp();
            androidx.compose.ui.text.input.ZnYtB8l znYtB8lUTIfLNK0 = this.this$0.uTIfLNK0();
            B7egvu b7egvu = (B7egvu) this.this$0.q1ORKN().invoke();
            this.this$0.qLLw0g().zPJpxWz(androidx.compose.foundation.gestures.AliKj1I.Horizontal, ZQB7k.aXYSYCVY(qLaNltKD, iZDWsfFRp, znYtB8lUTIfLNK0, b7egvu != null ? b7egvu.osx7Pl0E() : null, this.$this_measure.getLayoutDirection() == fxz8mb.AXWzg4r.Rtl, this.$placeable.yeAakhkZ()), this.$width, this.$placeable.yeAakhkZ());
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, Math.round(-this.this$0.qLLw0g().zDWsfFRp()), 0, 0.0f, 4, null);
        }
    }

    public VI3TfJlk(AL02fFI aL02fFI, int i10, androidx.compose.ui.text.input.ZnYtB8l znYtB8l, Function0 function0) {
        this.zDWsfFRp = aL02fFI;
        this.ivfTYNl = i10;
        this.osx7Pl0E = znYtB8l;
        this.dUI84 = function0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Intrinsics.areEqual(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) && this.ivfTYNl == vI3TfJlk.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, vI3TfJlk.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, vI3TfJlk.dUI84);
    }

    public int hashCode() {
        return (((((this.zDWsfFRp.hashCode() * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode();
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        long j11;
        if (qChIE25g.ax4dV(fxz8mb.AAnYcst.qLLw0g(j10)) < fxz8mb.AAnYcst.q1ORKN(j10)) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = fxz8mb.AAnYcst.zDWsfFRp(j11, 0, IntCompanionObject.MAX_VALUE, 0, 0, 13, null);
        }
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        int iMin = Math.min(cuakH3s9PIeOLUO0.yeAakhkZ(), fxz8mb.AAnYcst.q1ORKN(j11));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iMin, cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(qLaNltKD, this, cuakH3s9PIeOLUO0, iMin), 4, null);
    }

    public final Function0 q1ORKN() {
        return this.dUI84;
    }

    public final AL02fFI qLLw0g() {
        return this.zDWsfFRp;
    }

    public final androidx.compose.ui.text.input.ZnYtB8l uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public final int zDWsfFRp() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.zDWsfFRp + ", cursorOffset=" + this.ivfTYNl + ", transformedText=" + this.osx7Pl0E + fhlIYZ.XVOSCLdNGCOtx + this.dUI84 + ')';
    }
}
