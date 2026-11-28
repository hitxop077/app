package androidx.compose.foundation.text;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZnYtB8l {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $style;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.ZnYtB8l$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0408MY3jR extends Lambda implements Function3 {
            final /* synthetic */ VX4rr $minSizeState;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.ZnYtB8l$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0409MY3jR extends Lambda implements Function1 {
                final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $measured;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0409MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
                    super(1);
                    this.$measured = cuakH3s9;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$measured, 0, 0, 0.0f, 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0408MY3jR(VX4rr vX4rr) {
                super(3);
                this.$minSizeState = vX4rr;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m118invoke3p2s80s((androidx.compose.ui.layout.QLaNltKD) obj, (androidx.compose.ui.layout.QChIE25g) obj2, ((fxz8mb.AAnYcst) obj3).jAM6dcNA());
            }

            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final androidx.compose.ui.layout.O0DWnU m118invoke3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
                long jAXYSYCVY = this.$minSizeState.aXYSYCVY();
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(j10, RangesKt.coerceIn(fxz8mb.NUIvmoc.dUI84(jAXYSYCVY), fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10)), 0, RangesKt.coerceIn(fxz8mb.NUIvmoc.osx7Pl0E(jAXYSYCVY), fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10)), 0, 10, null));
                return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new C0409MY3jR(cuakH3s9PIeOLUO0), 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.text.ZTkvew3 zTkvew3) {
            super(3);
            this.$style = zTkvew3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1582736677);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1582736677, i10, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst = (androidx.compose.ui.text.font.VI3TfJlk.AAnYcst) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.dUI84());
            fxz8mb.AXWzg4r aXWzg4r = (fxz8mb.AXWzg4r) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
            boolean zMTWLV = sFMiYa.mTWLV(this.$style) | sFMiYa.mTWLV(aXWzg4r);
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = this.$style;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.ui.text.ZQB7k.zDWsfFRp(zTkvew3, aXWzg4r);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew4 = (androidx.compose.ui.text.ZTkvew3) objSgXstV;
            boolean zMTWLV2 = sFMiYa.mTWLV(aAnYcst) | sFMiYa.mTWLV(zTkvew4);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN = zTkvew4.q1ORKN();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt16 = zTkvew4.rJCQt16();
                if (zKBAdRJCQt16 == null) {
                    zKBAdRJCQt16 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84();
                }
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub = zTkvew4.yxejkub();
                int iRjljd6i = iMpOqqnYxejkub != null ? iMpOqqnYxejkub.rjljd6i() : androidx.compose.ui.text.font.IMpOqqn.aXYSYCVY.aXYSYCVY();
                androidx.compose.ui.text.font.PGzD6265 pGzD6265MTWLV = zTkvew4.mTWLV();
                objSgXstV2 = aAnYcst.eszJ2B0a(vI3TfJlkQ1ORKN, zKBAdRJCQt16, iRjljd6i, pGzD6265MTWLV != null ? pGzD6265MTWLV.uTIfLNK0() : androidx.compose.ui.text.font.PGzD6265.aXYSYCVY.eszJ2B0a());
                sFMiYa.z3luKc(objSgXstV2);
            }
            QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV2;
            androidx.compose.ui.text.ZTkvew3 zTkvew5 = this.$style;
            Object objSgXstV3 = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new VX4rr(aXWzg4r, lNd998w, aAnYcst, zTkvew5, qwG7ExJ.getValue());
                sFMiYa.z3luKc(objSgXstV3);
            }
            VX4rr vX4rr = (VX4rr) objSgXstV3;
            vX4rr.eLbhX59K(aXWzg4r, lNd998w, aAnYcst, zTkvew4, qwG7ExJ.getValue());
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zANB31q = sFMiYa.aNB31q(vX4rr);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new C0408MY3jR(vX4rr);
                sFMiYa.z3luKc(objSgXstV4);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.layout.GMtmhHQ.eszJ2B0a(mY3jR2, (Function3) objSgXstV4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhEszJ2B0a;
        }
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new MY3jR(zTkvew3), 1, null);
    }
}
