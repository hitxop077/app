package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final float aXYSYCVY;
    public static final float eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $minTouchTargetSize;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.foundation.text.selection.HicDZW $offsetProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.foundation.text.selection.HicDZW hicDZW, androidx.compose.ui.JQAVH jqavh, long j10, int i10, int i11) {
            super(2);
            this.$offsetProvider = hicDZW;
            this.$modifier = jqavh;
            this.$minTouchTargetSize = j10;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MY3jR.eszJ2B0a(this.$offsetProvider, this.$modifier, this.$minTouchTargetSize, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.ui.JQAVH jqavh, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MY3jR.aXYSYCVY(this.$modifier, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0395MY3jR extends Lambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.JQAVH $finalModifier;
        final /* synthetic */ long $minTouchTargetSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0395MY3jR(long j10, androidx.compose.ui.JQAVH jqavh) {
            super(2);
            this.$minTouchTargetSize = j10;
            this.$finalModifier = jqavh;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1653527038, i10, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:64)");
            }
            if (this.$minTouchTargetSize != 9205357640488583168L) {
                sFMiYa.rJCQt16(1828881000);
                androidx.compose.ui.JQAVH jqavhRJCQt16 = androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(this.$finalModifier, fxz8mb.Lx1jI.oZ7qYn(this.$minTouchTargetSize), fxz8mb.Lx1jI.dUI84(this.$minTouchTargetSize), 0.0f, 0.0f, 12, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhRJCQt16);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                MY3jR.aXYSYCVY(null, sFMiYa, 0, 1);
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1829217412);
                MY3jR.aXYSYCVY(this.$finalModifier, sFMiYa, 0, 0);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function3 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        /* JADX INFO: renamed from: androidx.compose.foundation.text.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0396MY3jR extends Lambda implements Function1 {
            final /* synthetic */ long $handleColor;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.MY3jR$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0397MY3jR extends Lambda implements Function1 {
                final /* synthetic */ CpUzy $colorFilter;
                final /* synthetic */ ZwLPSrZ $imageBitmap;
                final /* synthetic */ float $radius;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0397MY3jR(float f10, ZwLPSrZ zwLPSrZ, CpUzy cpUzy) {
                    super(1);
                    this.$radius = f10;
                    this.$imageBitmap = zwLPSrZ;
                    this.$colorFilter = cpUzy;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
                    rfq3aa8.rD35B();
                    float f10 = this.$radius;
                    ZwLPSrZ zwLPSrZ = this.$imageBitmap;
                    CpUzy cpUzy = this.$colorFilter;
                    androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = rfq3aa8.oG3PNj();
                    long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
                    lNd998wOG3PNj.zDWsfFRp().c1pvtY();
                    try {
                        androidx.compose.ui.graphics.drawscope.GU39Hcg gU39HcgDUI84 = lNd998wOG3PNj.dUI84();
                        androidx.compose.ui.graphics.drawscope.GU39Hcg.rjljd6i(gU39HcgDUI84, f10, 0.0f, 2, null);
                        gU39HcgDUI84.dUI84(45.0f, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
                        androidx.compose.ui.graphics.drawscope.XbU7b.supclA(rfq3aa8, zwLPSrZ, 0L, 0.0f, null, cpUzy, 0, 46, null);
                    } finally {
                        lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                        lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0396MY3jR(long j10) {
                super(1);
                this.$handleColor = j10;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.draw.Bv3FS invoke(androidx.compose.ui.draw.W7Cnq5 w7Cnq5) {
                float fRjljd6i = fu36n3.VVpVRy.rjljd6i(w7Cnq5.eszJ2B0a()) / 2.0f;
                return w7Cnq5.jAM6dcNA(new C0397MY3jR(fRjljd6i, androidx.compose.foundation.text.selection.MY3jR.zDWsfFRp(w7Cnq5, fRjljd6i), CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, this.$handleColor, 0, 2, null)));
            }
        }

        public N1vNRFSd() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-2126899193);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2126899193, i10, -1, "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)");
            }
            long jAXYSYCVY = ((androidx.compose.foundation.text.selection.RNKsLmd) sFMiYa.gA0EO(androidx.compose.foundation.text.selection.I1KGSb0S.aXYSYCVY())).aXYSYCVY();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zBsO5Vo = sFMiYa.bsO5Vo(jAXYSYCVY);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new C0396MY3jR(jAXYSYCVY);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(androidx.compose.ui.draw.Lx1jI.eLbhX59K(mY3jR, (Function1) objSgXstV));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.text.selection.HicDZW $offsetProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.foundation.text.selection.HicDZW hicDZW) {
            super(1);
            this.$offsetProvider = hicDZW;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            xR9Xco.eLbhX59K(androidx.compose.foundation.text.selection.Jg4Z0Io9.zDWsfFRp(), new androidx.compose.foundation.text.selection.JmXmcSi(VVpVRy.Cursor, this.$offsetProvider.eszJ2B0a(), androidx.compose.foundation.text.selection.AXWzg4r.Middle, true, null));
        }
    }

    static {
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(25);
        eszJ2B0a = fQLLw0g;
        aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g * 2.0f) / 2.4142137f);
    }

    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(694251107);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(694251107, i12, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            FjjWA4N.eszJ2B0a(zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(jqavh, aXYSYCVY, eszJ2B0a)), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(jqavh, i10, i11));
        }
    }

    public static final void eszJ2B0a(androidx.compose.foundation.text.selection.HicDZW hicDZW, androidx.compose.ui.JQAVH jqavh, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1776202187);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(hicDZW) : sFMiYaMK94T.aNB31q(hicDZW) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= ((i11 & 4) == 0 && sFMiYaMK94T.bsO5Vo(j10)) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0 && !sFMiYaMK94T.q1ORKN()) {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                j10 = fxz8mb.Lx1jI.aXYSYCVY.eszJ2B0a();
                i12 &= -897;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1776202187, i12, -1, "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)");
            }
            int i13 = i12 & 14;
            boolean z10 = i13 == 4 || ((i12 & 8) != 0 && sFMiYaMK94T.aNB31q(hicDZW));
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(hicDZW);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.text.selection.MY3jR.eszJ2B0a(hicDZW, androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1653527038, true, new C0395MY3jR(j10, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh, false, (Function1) objSgXstV, 1, null)), sFMiYaMK94T, 54), sFMiYaMK94T, i13 | 432);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        long j11 = j10;
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(hicDZW, jqavh, j11, i10, i11));
        }
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, N1vNRFSd.INSTANCE, 1, null);
    }
}
