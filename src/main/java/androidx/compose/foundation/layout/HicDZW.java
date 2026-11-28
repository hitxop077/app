package androidx.compose.foundation.layout;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final HashMap eszJ2B0a = zDWsfFRp(true);
    public static final HashMap aXYSYCVY = zDWsfFRp(false);
    public static final androidx.compose.ui.layout.UvR31Td eLbhX59K = new JQAVH(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
    public static final androidx.compose.ui.layout.UvR31Td zDWsfFRp = AAnYcst.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.compose.ui.layout.UvR31Td {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            }
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), null, MY3jR.INSTANCE, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.JQAVH jqavh, int i10) {
            super(2);
            this.$modifier = jqavh;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            HicDZW.eszJ2B0a(this.$modifier, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final boolean dUI84(androidx.compose.ui.layout.QChIE25g qChIE25g) {
        GU39Hcg gU39HcgOsx7Pl0E = osx7Pl0E(qChIE25g);
        if (gU39HcgOsx7Pl0E != null) {
            return gU39HcgOsx7Pl0E.aJzbOa5L();
        }
        return false;
    }

    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-211209833);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-211209833, i11, -1, "androidx.compose.foundation.layout.Box (Box.kt:236)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31Td = zDWsfFRp;
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh, i10));
        }
    }

    public static final void ivfTYNl(HashMap map, boolean z10, androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        map.put(rfq3aa8, new JQAVH(rfq3aa8, z10));
    }

    public static final androidx.compose.ui.layout.UvR31Td oZ7qYn(androidx.compose.ui.RFQ3AA8 rfq3aa8, boolean z10) {
        androidx.compose.ui.layout.UvR31Td uvR31Td = (androidx.compose.ui.layout.UvR31Td) (z10 ? eszJ2B0a : aXYSYCVY).get(rfq3aa8);
        return uvR31Td == null ? new JQAVH(rfq3aa8, z10) : uvR31Td;
    }

    public static final GU39Hcg osx7Pl0E(androidx.compose.ui.layout.QChIE25g qChIE25g) {
        Object objOsx7Pl0E = qChIE25g.osx7Pl0E();
        if (objOsx7Pl0E instanceof GU39Hcg) {
            return (GU39Hcg) objOsx7Pl0E;
        }
        return null;
    }

    public static final void rjljd6i(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.QChIE25g qChIE25g, fxz8mb.AXWzg4r aXWzg4r, int i10, int i11, androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.RFQ3AA8 rfq3aa8MbqfW;
        GU39Hcg gU39HcgOsx7Pl0E = osx7Pl0E(qChIE25g);
        androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, cuakH3s9, ((gU39HcgOsx7Pl0E == null || (rfq3aa8MbqfW = gU39HcgOsx7Pl0E.mbqfW()) == null) ? rfq3aa8 : rfq3aa8MbqfW).eszJ2B0a(fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9.yeAakhkZ(), cuakH3s9.sxIF4R1()), fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11), aXWzg4r), 0.0f, 2, null);
    }

    public static final HashMap zDWsfFRp(boolean z10) {
        HashMap map = new HashMap(9);
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
        ivfTYNl(map, z10, mY3jR.yxejkub());
        ivfTYNl(map, z10, mY3jR.uTIfLNK0());
        ivfTYNl(map, z10, mY3jR.uYRSwDm());
        ivfTYNl(map, z10, mY3jR.oZ7qYn());
        ivfTYNl(map, z10, mY3jR.ivfTYNl());
        ivfTYNl(map, z10, mY3jR.osx7Pl0E());
        ivfTYNl(map, z10, mY3jR.zDWsfFRp());
        ivfTYNl(map, z10, mY3jR.aXYSYCVY());
        ivfTYNl(map, z10, mY3jR.eLbhX59K());
        return map;
    }
}
