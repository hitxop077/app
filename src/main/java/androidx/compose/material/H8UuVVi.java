package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi extends androidx.compose.ui.node.VVpVRy implements androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.node.CuakH3s9 {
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
            CuakH3s9 cuakH3s9 = (CuakH3s9) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, D4KLUvX.zDWsfFRp());
            return (cuakH3s9 == null || (w7Cnq5AXYSYCVY = cuakH3s9.aXYSYCVY()) == null) ? IJQvNt.eszJ2B0a.eszJ2B0a(((androidx.compose.ui.graphics.ANa7XE) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, Gyx10a.eszJ2B0a())).sMxPLer(), ((JQAVH) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, Lx1jI.eLbhX59K())).yxejkub()) : w7Cnq5AXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.graphics.IDClkQ0 {
        public MY3jR() {
        }

        @Override // androidx.compose.ui.graphics.IDClkQ0
        /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
        public final long mo143invoke0d7_KjU() {
            long jMo143invoke0d7_KjU = H8UuVVi.this.qLTwSRg.mo143invoke0d7_KjU();
            if (jMo143invoke0d7_KjU != 16) {
                return jMo143invoke0d7_KjU;
            }
            CuakH3s9 cuakH3s9 = (CuakH3s9) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, D4KLUvX.zDWsfFRp());
            return (cuakH3s9 == null || cuakH3s9.eszJ2B0a() == 16) ? IJQvNt.eszJ2B0a.aXYSYCVY(((androidx.compose.ui.graphics.ANa7XE) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, Gyx10a.eszJ2B0a())).sMxPLer(), ((JQAVH) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, Lx1jI.eLbhX59K())).yxejkub()) : cuakH3s9.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m144invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m144invoke() {
            if (((CuakH3s9) androidx.compose.ui.node.HicDZW.eszJ2B0a(H8UuVVi.this, D4KLUvX.zDWsfFRp())) == null) {
                H8UuVVi.this.nuVNgEgU();
            } else if (H8UuVVi.this.kEFka3 == null) {
                H8UuVVi.this.lfkSI();
            }
        }
    }

    public /* synthetic */ H8UuVVi(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, androidx.compose.ui.graphics.IDClkQ0 iDClkQ0, DefaultConstructorMarker defaultConstructorMarker) {
        this(lx1jI, z10, f10, iDClkQ0);
    }

    @Override // androidx.compose.ui.node.CuakH3s9
    public void g6RGH0() {
        xh7Miikf();
    }

    public final void lfkSI() {
        this.kEFka3 = mbqfW(androidx.compose.material.ripple.SFMiYa.eLbhX59K(this.sRtu3PUY, this.ytgMq, this.lw3QOa, new MY3jR(), new AAnYcst()));
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        xh7Miikf();
    }

    public final void nuVNgEgU() {
        androidx.compose.ui.node.JQAVH jqavh = this.kEFka3;
        if (jqavh != null) {
            mpAwBV(jqavh);
        }
    }

    public final void xh7Miikf() {
        androidx.compose.ui.node.IJQvNt.eszJ2B0a(this, new RFQ3AA8());
    }

    public H8UuVVi(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, androidx.compose.ui.graphics.IDClkQ0 iDClkQ0) {
        this.sRtu3PUY = lx1jI;
        this.ytgMq = z10;
        this.lw3QOa = f10;
        this.qLTwSRg = iDClkQ0;
    }
}
