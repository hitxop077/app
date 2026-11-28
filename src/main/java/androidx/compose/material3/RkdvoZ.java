package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ extends androidx.compose.ui.node.VVpVRy implements androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.node.CuakH3s9 {
    public androidx.compose.ui.node.JQAVH kEFka3;
    public final float lw3QOa;
    public final androidx.compose.ui.graphics.IDClkQ0 qLTwSRg;
    public final androidx.compose.foundation.interaction.Lx1jI sRtu3PUY;
    public final boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.material.ripple.W7Cnq5 invoke() {
            androidx.compose.material.ripple.W7Cnq5 w7Cnq5AXYSYCVY;
            DrXCNOo9 drXCNOo9 = (DrXCNOo9) androidx.compose.ui.node.HicDZW.eszJ2B0a(RkdvoZ.this, Db8eU7XV.eszJ2B0a());
            return (drXCNOo9 == null || (w7Cnq5AXYSYCVY = drXCNOo9.aXYSYCVY()) == null) ? B7egvu.eszJ2B0a.eszJ2B0a() : w7Cnq5AXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.graphics.IDClkQ0 {
        public MY3jR() {
        }

        @Override // androidx.compose.ui.graphics.IDClkQ0
        /* JADX INFO: renamed from: invoke-0d7_KjU */
        public final long mo143invoke0d7_KjU() {
            long jMo143invoke0d7_KjU = RkdvoZ.this.qLTwSRg.mo143invoke0d7_KjU();
            if (jMo143invoke0d7_KjU != 16) {
                return jMo143invoke0d7_KjU;
            }
            DrXCNOo9 drXCNOo9 = (DrXCNOo9) androidx.compose.ui.node.HicDZW.eszJ2B0a(RkdvoZ.this, Db8eU7XV.eszJ2B0a());
            return (drXCNOo9 == null || drXCNOo9.eszJ2B0a() == 16) ? ((androidx.compose.ui.graphics.ANa7XE) androidx.compose.ui.node.HicDZW.eszJ2B0a(RkdvoZ.this, LksRT6.eszJ2B0a())).sMxPLer() : drXCNOo9.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m165invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m165invoke() {
            if (((DrXCNOo9) androidx.compose.ui.node.HicDZW.eszJ2B0a(RkdvoZ.this, Db8eU7XV.eszJ2B0a())) == null) {
                RkdvoZ.this.nuVNgEgU();
            } else if (RkdvoZ.this.kEFka3 == null) {
                RkdvoZ.this.lfkSI();
            }
        }
    }

    public /* synthetic */ RkdvoZ(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, androidx.compose.ui.graphics.IDClkQ0 iDClkQ0, DefaultConstructorMarker defaultConstructorMarker) {
        this(lx1jI, z10, f10, iDClkQ0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lfkSI() {
        this.kEFka3 = mbqfW(androidx.compose.material.ripple.SFMiYa.eLbhX59K(this.sRtu3PUY, this.ytgMq, this.lw3QOa, new MY3jR(), new AAnYcst()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nuVNgEgU() {
        androidx.compose.ui.node.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            mpAwBV(jqavh);
        }
    }

    private final void xh7Miikf() {
        androidx.compose.ui.node.IJQvNt.eszJ2B0a(this, new RFQ3AA8());
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        xh7Miikf();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        xh7Miikf();
    }

    public RkdvoZ(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, androidx.compose.ui.graphics.IDClkQ0 iDClkQ0) {
        this.sRtu3PUY = lx1jI;
        this.ytgMq = z10;
        this.lw3QOa = f10;
        this.qLTwSRg = iDClkQ0;
    }
}
