package androidx.compose.material.ripple;

import android.view.ViewGroup;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.B7jyquGm;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.Qq2TyU2J;
import androidx.compose.ui.graphics.Wg91SLQ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends VVpVRy implements B7jyquGm, JQAVH {
    public final Function0 bBHqyf;
    public int ca3iT;
    public final FjjWA4N dNE3s;
    public final QwG7ExJ fdmP9GD;
    public final boolean gmzPK;
    public final FjjWA4N i2VlO;
    public RippleContainer pz7TsV;
    public final ViewGroup vskcqLTQ;
    public final QwG7ExJ xINpNt2d;
    public final float zYD7SXW6;
    public long zigsCJW;

    /* JADX INFO: renamed from: androidx.compose.material.ripple.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0458MY3jR extends Lambda implements Function0 {
        public C0458MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m154invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m154invoke() {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.q1ORKN(!mY3jR.rjljd6i());
        }
    }

    public /* synthetic */ MY3jR(boolean z10, float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, qwG7ExJ, qwG7ExJ2, viewGroup);
    }

    private final void oZ7qYn() {
        RippleContainer rippleContainer = this.pz7TsV;
        if (rippleContainer != null) {
            rippleContainer.eszJ2B0a(this);
        }
    }

    private final void uTIfLNK0(RippleHostView rippleHostView) {
        this.dNE3s.setValue(rippleHostView);
    }

    private final RippleContainer zPJpxWz() {
        RippleContainer rippleContainer = this.pz7TsV;
        if (rippleContainer != null) {
            Intrinsics.checkNotNull(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerELbhX59K = NUIvmoc.eLbhX59K(this.vskcqLTQ);
        this.pz7TsV = rippleContainerELbhX59K;
        Intrinsics.checkNotNull(rippleContainerELbhX59K);
        return rippleContainerELbhX59K;
    }

    @Override // androidx.compose.material.ripple.VVpVRy
    public void aXYSYCVY(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, QLaNltKD qLaNltKD) {
        RippleHostView rippleHostViewAXYSYCVY = zPJpxWz().aXYSYCVY(this);
        rippleHostViewAXYSYCVY.aXYSYCVY(aAnYcst, this.gmzPK, this.zigsCJW, this.ca3iT, ((ANa7XE) this.xINpNt2d.getValue()).sMxPLer(), ((W7Cnq5) this.fdmP9GD.getValue()).zDWsfFRp(), this.bBHqyf);
        uTIfLNK0(rippleHostViewAXYSYCVY);
    }

    @Override // androidx.compose.foundation.YcaGN
    public void eszJ2B0a(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        this.zigsCJW = rfq3aa8.eszJ2B0a();
        this.ca3iT = Float.isNaN(this.zYD7SXW6) ? MathKt.roundToInt(HicDZW.eszJ2B0a(rfq3aa8, this.gmzPK, rfq3aa8.eszJ2B0a())) : rfq3aa8.e0iijGfH(this.zYD7SXW6);
        long jSMxPLer = ((ANa7XE) this.xINpNt2d.getValue()).sMxPLer();
        float fZDWsfFRp = ((W7Cnq5) this.fdmP9GD.getValue()).zDWsfFRp();
        rfq3aa8.rD35B();
        eLbhX59K(rfq3aa8, this.zYD7SXW6, jSMxPLer);
        Wg91SLQ wg91SLQZDWsfFRp = rfq3aa8.oG3PNj().zDWsfFRp();
        rjljd6i();
        RippleHostView rippleHostViewQLLw0g = qLLw0g();
        if (rippleHostViewQLLw0g != null) {
            rippleHostViewQLLw0g.m155setRippleProperties07v42R4(rfq3aa8.eszJ2B0a(), jSMxPLer, fZDWsfFRp);
            rippleHostViewQLLw0g.draw(Qq2TyU2J.zDWsfFRp(wg91SLQZDWsfFRp));
        }
    }

    @Override // androidx.compose.material.ripple.JQAVH
    public void iH2Sq1o7() {
        uTIfLNK0(null);
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
        oZ7qYn();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        oZ7qYn();
    }

    public final void q1ORKN(boolean z10) {
        this.i2VlO.setValue(Boolean.valueOf(z10));
    }

    public final RippleHostView qLLw0g() {
        return (RippleHostView) this.dNE3s.getValue();
    }

    public final boolean rjljd6i() {
        return ((Boolean) this.i2VlO.getValue()).booleanValue();
    }

    @Override // androidx.compose.material.ripple.VVpVRy
    public void zDWsfFRp(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst) {
        RippleHostView rippleHostViewQLLw0g = qLLw0g();
        if (rippleHostViewQLLw0g != null) {
            rippleHostViewQLLw0g.ivfTYNl();
        }
    }

    public MY3jR(boolean z10, float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, ViewGroup viewGroup) {
        super(z10, qwG7ExJ2);
        this.gmzPK = z10;
        this.zYD7SXW6 = f10;
        this.xINpNt2d = qwG7ExJ;
        this.fdmP9GD = qwG7ExJ2;
        this.vskcqLTQ = viewGroup;
        this.dNE3s = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.i2VlO = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
        this.zigsCJW = fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
        this.ca3iT = -1;
        this.bBHqyf = new C0458MY3jR();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
    }
}
