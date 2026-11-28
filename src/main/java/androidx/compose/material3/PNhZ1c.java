package androidx.compose.material3;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PNhZ1c {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(22);
    public static final androidx.compose.animation.core.HicDZW aXYSYCVY = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ROakya rOakya) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.input.nestedscroll.MY3jR {
        public final /* synthetic */ androidx.compose.foundation.gestures.AliKj1I gmzPK;
        public final /* synthetic */ VaiTyLF njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public MY3jR(VaiTyLF vaiTyLF, Function1 function1, androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
            this.njNibPNp = vaiTyLF;
            this.vo5p9AUA = function1;
            this.gmzPK = aliKj1I;
        }

        public final long aXYSYCVY(float f10) {
            androidx.compose.foundation.gestures.AliKj1I aliKj1I = this.gmzPK;
            float f11 = aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? f10 : 0.0f;
            if (aliKj1I != androidx.compose.foundation.gestures.AliKj1I.Vertical) {
                f10 = 0.0f;
            }
            return fu36n3.GU39Hcg.eszJ2B0a(f11, f10);
        }

        public final float eLbhX59K(long j10) {
            return this.gmzPK == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fxz8mb.LksRT6.oZ7qYn(j10) : fxz8mb.LksRT6.rjljd6i(j10);
        }

        public final float eszJ2B0a(long j10) {
            return this.gmzPK == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fu36n3.W7Cnq5.uTIfLNK0(j10) : fu36n3.W7Cnq5.uYRSwDm(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.MY3jR
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
        public Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
            this.vo5p9AUA.invoke(Boxing.boxFloat(eLbhX59K(j11)));
            return fxz8mb.LksRT6.aXYSYCVY(j11);
        }

        @Override // androidx.compose.ui.input.nestedscroll.MY3jR
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
        public long mo77onPostScrollDzOQY0M(long j10, long j11, int i10) {
            return androidx.compose.ui.input.nestedscroll.XbU7b.zDWsfFRp(i10, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY()) ? aXYSYCVY(this.njNibPNp.zDWsfFRp().uYRSwDm(eszJ2B0a(j11))) : fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }

        @Override // androidx.compose.ui.input.nestedscroll.MY3jR
        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public Object mo164onPreFlingQWom1Mo(long j10, Continuation continuation) {
            float fELbhX59K = eLbhX59K(j10);
            float fUTIfLNK0 = this.njNibPNp.uTIfLNK0();
            float fZDWsfFRp = this.njNibPNp.zDWsfFRp().yxejkub().zDWsfFRp();
            if (fELbhX59K >= 0.0f || fUTIfLNK0 <= fZDWsfFRp) {
                j10 = fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a();
            } else {
                this.vo5p9AUA.invoke(Boxing.boxFloat(fELbhX59K));
            }
            return fxz8mb.LksRT6.aXYSYCVY(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.MY3jR
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
        public long mo96onPreScrollOzD1aCk(long j10, int i10) {
            float fEszJ2B0a = eszJ2B0a(j10);
            return (fEszJ2B0a >= 0.0f || !androidx.compose.ui.input.nestedscroll.XbU7b.zDWsfFRp(i10, androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY())) ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : aXYSYCVY(this.njNibPNp.zDWsfFRp().uYRSwDm(fEszJ2B0a));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ Function1<ROakya, Boolean> $confirmValueChange;
        final /* synthetic */ fxz8mb.LNd998w $density;
        final /* synthetic */ ROakya $initialValue;
        final /* synthetic */ boolean $skipHiddenState;
        final /* synthetic */ boolean $skipPartiallyExpanded;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(boolean z10, fxz8mb.LNd998w lNd998w, ROakya rOakya, Function1<? super ROakya, Boolean> function1, boolean z11) {
            super(0);
            this.$skipPartiallyExpanded = z10;
            this.$density = lNd998w;
            this.$initialValue = rOakya;
            this.$confirmValueChange = function1;
            this.$skipHiddenState = z11;
        }

        @Override // kotlin.jvm.functions.Function0
        public final VaiTyLF invoke() {
            return new VaiTyLF(this.$skipPartiallyExpanded, this.$density, this.$initialValue, this.$confirmValueChange, this.$skipHiddenState);
        }
    }

    public static final androidx.compose.ui.input.nestedscroll.MY3jR eszJ2B0a(VaiTyLF vaiTyLF, androidx.compose.foundation.gestures.AliKj1I aliKj1I, Function1 function1) {
        return new MY3jR(vaiTyLF, function1, aliKj1I);
    }

    public static final VaiTyLF zDWsfFRp(boolean z10, Function1 function1, ROakya rOakya, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        boolean z12 = (i11 & 1) != 0 ? false : z10;
        if ((i11 & 2) != 0) {
            function1 = AAnYcst.INSTANCE;
        }
        Function1 function2 = function1;
        ROakya rOakya2 = (i11 & 4) != 0 ? ROakya.Hidden : rOakya;
        boolean z13 = (i11 & 8) != 0 ? false : z11;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1032784200, i10, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:407)");
        }
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
        Object[] objArr = {Boolean.valueOf(z12), function2, Boolean.valueOf(z13)};
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = VaiTyLF.zDWsfFRp.eszJ2B0a(z12, function2, lNd998w, z13);
        boolean zMTWLV = ((((i10 & 14) ^ 6) > 4 && sFMiYa.rtsRj(z12)) || (i10 & 6) == 4) | sFMiYa.mTWLV(lNd998w) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.mTWLV(rOakya2)) || (i10 & 384) == 256) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(function2)) || (i10 & 48) == 32) | ((((i10 & 7168) ^ 3072) > 2048 && sFMiYa.rtsRj(z13)) || (i10 & 3072) == 2048);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            Object rfq3aa8 = new RFQ3AA8(z12, lNd998w, rOakya2, function2, z13);
            sFMiYa.z3luKc(rfq3aa8);
            objSgXstV = rfq3aa8;
        }
        VaiTyLF vaiTyLF = (VaiTyLF) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return vaiTyLF;
    }
}
