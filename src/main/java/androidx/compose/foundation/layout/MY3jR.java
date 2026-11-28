package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ float $after$inlined;
        final /* synthetic */ androidx.compose.ui.layout.MY3jR $alignmentLine$inlined;
        final /* synthetic */ float $before$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.ui.layout.MY3jR mY3jR, float f10, float f11) {
            super(1);
            this.$alignmentLine$inlined = mY3jR;
            this.$before$inlined = f10;
            this.$after$inlined = f11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0352MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.MY3jR $alignmentLine;
        final /* synthetic */ float $before;
        final /* synthetic */ int $height;
        final /* synthetic */ int $paddingAfter;
        final /* synthetic */ int $paddingBefore;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0352MY3jR(androidx.compose.ui.layout.MY3jR mY3jR, float f10, int i10, int i11, int i12, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i13) {
            super(1);
            this.$alignmentLine = mY3jR;
            this.$before = f10;
            this.$paddingBefore = i10;
            this.$width = i11;
            this.$paddingAfter = i12;
            this.$placeable = cuakH3s9;
            this.$height = i13;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            int iYeAakhkZ;
            int iSxIF4R1 = 0;
            if (MY3jR.zDWsfFRp(this.$alignmentLine)) {
                iYeAakhkZ = 0;
            } else {
                iYeAakhkZ = !fxz8mb.GU39Hcg.uTIfLNK0(this.$before, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) ? this.$paddingBefore : (this.$width - this.$paddingAfter) - this.$placeable.yeAakhkZ();
            }
            if (MY3jR.zDWsfFRp(this.$alignmentLine)) {
                iSxIF4R1 = !fxz8mb.GU39Hcg.uTIfLNK0(this.$before, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) ? this.$paddingBefore : (this.$height - this.$paddingAfter) - this.$placeable.sxIF4R1();
            }
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, iYeAakhkZ, iSxIF4R1, 0.0f, 4, null);
        }
    }

    public static final androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, float f10, float f11) {
        fxz8mb.GU39Hcg.MY3jR mY3jR = fxz8mb.GU39Hcg.vo5p9AUA;
        return jqavh.ivfTYNl(!fxz8mb.GU39Hcg.uTIfLNK0(f10, mY3jR.eLbhX59K()) ? osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.ui.layout.AAnYcst.eszJ2B0a(), f10, 0.0f, 4, null) : androidx.compose.ui.JQAVH.eszJ2B0a).ivfTYNl(!fxz8mb.GU39Hcg.uTIfLNK0(f11, mY3jR.eLbhX59K()) ? osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.ui.layout.AAnYcst.aXYSYCVY(), 0.0f, f11, 2, null) : androidx.compose.ui.JQAVH.eszJ2B0a);
    }

    public static final androidx.compose.ui.layout.O0DWnU eLbhX59K(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.MY3jR mY3jR, float f10, float f11, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(zDWsfFRp(mY3jR) ? fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 11, null) : fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 14, null));
        int iCNOKsX = cuakH3s9PIeOLUO0.cNOKsX(mY3jR);
        if (iCNOKsX == Integer.MIN_VALUE) {
            iCNOKsX = 0;
        }
        int iSxIF4R1 = zDWsfFRp(mY3jR) ? cuakH3s9PIeOLUO0.sxIF4R1() : cuakH3s9PIeOLUO0.yeAakhkZ();
        int iQLLw0g = zDWsfFRp(mY3jR) ? fxz8mb.AAnYcst.qLLw0g(j10) : fxz8mb.AAnYcst.q1ORKN(j10);
        fxz8mb.GU39Hcg.MY3jR mY3jR2 = fxz8mb.GU39Hcg.vo5p9AUA;
        int i10 = iQLLw0g - iSxIF4R1;
        int iCoerceIn = RangesKt.coerceIn((!fxz8mb.GU39Hcg.uTIfLNK0(f10, mY3jR2.eLbhX59K()) ? qLaNltKD.e0iijGfH(f10) : 0) - iCNOKsX, 0, i10);
        int iCoerceIn2 = RangesKt.coerceIn(((!fxz8mb.GU39Hcg.uTIfLNK0(f11, mY3jR2.eLbhX59K()) ? qLaNltKD.e0iijGfH(f11) : 0) - iSxIF4R1) + iCNOKsX, 0, i10 - iCoerceIn);
        int iYeAakhkZ = zDWsfFRp(mY3jR) ? cuakH3s9PIeOLUO0.yeAakhkZ() : Math.max(cuakH3s9PIeOLUO0.yeAakhkZ() + iCoerceIn + iCoerceIn2, fxz8mb.AAnYcst.uYRSwDm(j10));
        int iMax = zDWsfFRp(mY3jR) ? Math.max(cuakH3s9PIeOLUO0.sxIF4R1() + iCoerceIn + iCoerceIn2, fxz8mb.AAnYcst.uTIfLNK0(j10)) : cuakH3s9PIeOLUO0.sxIF4R1();
        int i11 = iYeAakhkZ;
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i11, iMax, null, new C0352MY3jR(mY3jR, f10, iCoerceIn, i11, iCoerceIn2, cuakH3s9PIeOLUO0, iMax), 4, null);
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.layout.MY3jR mY3jR, float f10, float f11) {
        return jqavh.ivfTYNl(new AlignmentLineOffsetDpElement(mY3jR, f10, f11, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new AAnYcst(mY3jR, f10, f11) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a(), null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        return dUI84(jqavh, f10, f11);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.layout.MY3jR mY3jR, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        if ((i10 & 4) != 0) {
            f11 = fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K();
        }
        return ivfTYNl(jqavh, mY3jR, f10, f11);
    }

    public static final boolean zDWsfFRp(androidx.compose.ui.layout.MY3jR mY3jR) {
        return mY3jR instanceof androidx.compose.ui.layout.VI3TfJlk;
    }
}
