package androidx.compose.foundation.text;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ int $maxLines;
        final /* synthetic */ int $minLines;
        final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $textStyle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, int i11, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
            super(3);
            this.$minLines = i10;
            this.$maxLines = i11;
            this.$textStyle = zTkvew3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(408240218);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(408240218, i10, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:59)");
            }
            U080F.aXYSYCVY(this.$minLines, this.$maxLines);
            if (this.$minLines == 1 && this.$maxLines == Integer.MAX_VALUE) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa.uYRSwDm();
                return mY3jR;
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst = (androidx.compose.ui.text.font.VI3TfJlk.AAnYcst) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.dUI84());
            fxz8mb.AXWzg4r aXWzg4r = (fxz8mb.AXWzg4r) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
            boolean zMTWLV = sFMiYa.mTWLV(this.$textStyle) | sFMiYa.mTWLV(aXWzg4r);
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = this.$textStyle;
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
            boolean zMTWLV3 = sFMiYa.mTWLV(qwG7ExJ.getValue()) | sFMiYa.mTWLV(lNd998w) | sFMiYa.mTWLV(aAnYcst) | sFMiYa.mTWLV(this.$textStyle) | sFMiYa.mTWLV(aXWzg4r);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = Integer.valueOf(fxz8mb.NUIvmoc.osx7Pl0E(YcaGN.eszJ2B0a(zTkvew4, lNd998w, aAnYcst, YcaGN.eLbhX59K(), 1)));
                sFMiYa.z3luKc(objSgXstV3);
            }
            int iIntValue = ((Number) objSgXstV3).intValue();
            boolean zMTWLV4 = sFMiYa.mTWLV(aXWzg4r) | sFMiYa.mTWLV(lNd998w) | sFMiYa.mTWLV(aAnYcst) | sFMiYa.mTWLV(this.$textStyle) | sFMiYa.mTWLV(qwG7ExJ.getValue());
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = Integer.valueOf(fxz8mb.NUIvmoc.osx7Pl0E(YcaGN.eszJ2B0a(zTkvew4, lNd998w, aAnYcst, YcaGN.eLbhX59K() + '\n' + YcaGN.eLbhX59K(), 2)));
                sFMiYa.z3luKc(objSgXstV4);
            }
            int iIntValue2 = ((Number) objSgXstV4).intValue() - iIntValue;
            int i11 = this.$minLines;
            Integer numValueOf = i11 == 1 ? null : Integer.valueOf(((i11 - 1) * iIntValue2) + iIntValue);
            int i12 = this.$maxLines;
            Integer numValueOf2 = i12 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i12 - 1))) : null;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Wg91SLQ.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, numValueOf != null ? lNd998w.n84TFkA9(numValueOf.intValue()) : fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K(), numValueOf2 != null ? lNd998w.n84TFkA9(numValueOf2.intValue()) : fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K());
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhZPJpxWz;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $maxLines$inlined;
        final /* synthetic */ int $minLines$inlined;
        final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $textStyle$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, int i11, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
            super(1);
            this.$minLines$inlined = i10;
            this.$maxLines$inlined = i11;
            this.$textStyle$inlined = zTkvew3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    public static final void aXYSYCVY(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException(("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero").toString());
        }
        if (i10 <= i11) {
            return;
        }
        throw new IllegalArgumentException(("minLines " + i10 + " must be less than or equal to maxLines " + i11).toString());
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new MY3jR(i10, i11, zTkvew3) : Ctz0A.eszJ2B0a(), new AAnYcst(i10, i11, zTkvew3));
    }
}
