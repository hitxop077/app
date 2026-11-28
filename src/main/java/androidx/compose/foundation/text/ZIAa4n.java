package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZIAa4n implements androidx.compose.ui.layout.AliKj1I {
    public final Function0 dUI84;
    public final int ivfTYNl;
    public final androidx.compose.ui.text.input.ZnYtB8l osx7Pl0E;
    public final AL02fFI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $height;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ ZIAa4n this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.QLaNltKD qLaNltKD, ZIAa4n zIAa4n, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i10) {
            super(1);
            this.$this_measure = qLaNltKD;
            this.this$0 = zIAa4n;
            this.$placeable = cuakH3s9;
            this.$height = i10;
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
            this.this$0.qLLw0g().zPJpxWz(androidx.compose.foundation.gestures.AliKj1I.Vertical, ZQB7k.aXYSYCVY(qLaNltKD, iZDWsfFRp, znYtB8lUTIfLNK0, b7egvu != null ? b7egvu.osx7Pl0E() : null, false, this.$placeable.yeAakhkZ()), this.$height, this.$placeable.sxIF4R1());
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, 0, Math.round(-this.this$0.qLLw0g().zDWsfFRp()), 0.0f, 4, null);
        }
    }

    public ZIAa4n(AL02fFI aL02fFI, int i10, androidx.compose.ui.text.input.ZnYtB8l znYtB8l, Function0 function0) {
        this.zDWsfFRp = aL02fFI;
        this.ivfTYNl = i10;
        this.osx7Pl0E = znYtB8l;
        this.dUI84 = function0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZIAa4n)) {
            return false;
        }
        ZIAa4n zIAa4n = (ZIAa4n) obj;
        return Intrinsics.areEqual(this.zDWsfFRp, zIAa4n.zDWsfFRp) && this.ivfTYNl == zIAa4n.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, zIAa4n.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, zIAa4n.dUI84);
    }

    public int hashCode() {
        return (((((this.zDWsfFRp.hashCode() * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode();
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, IntCompanionObject.MAX_VALUE, 7, null));
        int iMin = Math.min(cuakH3s9PIeOLUO0.sxIF4R1(), fxz8mb.AAnYcst.qLLw0g(j10));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), iMin, null, new MY3jR(qLaNltKD, this, cuakH3s9PIeOLUO0, iMin), 4, null);
    }

    public final Function0 q1ORKN() {
        return this.dUI84;
    }

    public final AL02fFI qLLw0g() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.zDWsfFRp + ", cursorOffset=" + this.ivfTYNl + ", transformedText=" + this.osx7Pl0E + ", textLayoutResultProvider=" + this.dUI84 + ')';
    }

    public final androidx.compose.ui.text.input.ZnYtB8l uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public final int zDWsfFRp() {
        return this.ivfTYNl;
    }
}
