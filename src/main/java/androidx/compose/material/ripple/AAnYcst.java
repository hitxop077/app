package androidx.compose.material.ripple;

import android.view.View;
import androidx.compose.ui.graphics.IDClkQ0;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends U080F implements JQAVH {
    public RippleContainer c7YX1WU9;
    public RippleHostView unpHX;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m153invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m153invoke() {
            androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(AAnYcst.this);
        }
    }

    public /* synthetic */ AAnYcst(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(lx1jI, z10, f10, iDClkQ0, function0);
    }

    @Override // androidx.compose.material.ripple.JQAVH
    public void iH2Sq1o7() {
        roOlr(null);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        RippleContainer rippleContainer = this.c7YX1WU9;
        if (rippleContainer != null) {
            rippleContainer.eszJ2B0a(this);
        }
    }

    @Override // androidx.compose.material.ripple.U080F
    public void mtvoSHYx(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, long j10, float f10) {
        RippleHostView rippleHostViewAXYSYCVY = yFlnvGrD().aXYSYCVY(this);
        rippleHostViewAXYSYCVY.aXYSYCVY(aAnYcst, j7Fl83(), j10, MathKt.roundToInt(f10), rFPiQv6(), ((W7Cnq5) ywA25jds().invoke()).zDWsfFRp(), new MY3jR());
        roOlr(rippleHostViewAXYSYCVY);
    }

    public final void roOlr(RippleHostView rippleHostView) {
        this.unpHX = rippleHostView;
        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this);
    }

    @Override // androidx.compose.material.ripple.U080F
    public void xh7Miikf(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst) {
        RippleHostView rippleHostView = this.unpHX;
        if (rippleHostView != null) {
            rippleHostView.ivfTYNl();
        }
    }

    @Override // androidx.compose.material.ripple.U080F
    public void xtQACAHT(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        Wg91SLQ wg91SLQZDWsfFRp = xbU7b.oG3PNj().zDWsfFRp();
        RippleHostView rippleHostView = this.unpHX;
        if (rippleHostView != null) {
            rippleHostView.m155setRippleProperties07v42R4(lfkSI(), rFPiQv6(), ((W7Cnq5) ywA25jds().invoke()).zDWsfFRp());
            rippleHostView.draw(Qq2TyU2J.zDWsfFRp(wg91SLQZDWsfFRp));
        }
    }

    public final RippleContainer yFlnvGrD() {
        RippleContainer rippleContainer = this.c7YX1WU9;
        if (rippleContainer != null) {
            Intrinsics.checkNotNull(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerELbhX59K = NUIvmoc.eLbhX59K(NUIvmoc.ivfTYNl((View) androidx.compose.ui.node.HicDZW.eszJ2B0a(this, AndroidCompositionLocals_androidKt.qLLw0g())));
        this.c7YX1WU9 = rippleContainerELbhX59K;
        Intrinsics.checkNotNull(rippleContainerELbhX59K);
        return rippleContainerELbhX59K;
    }

    public AAnYcst(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0) {
        super(lx1jI, z10, f10, iDClkQ0, function0, null);
    }
}
