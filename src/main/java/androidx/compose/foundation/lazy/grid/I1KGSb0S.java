package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.foundation.lazy.layout.RNKsLmd {
        public final /* synthetic */ AfGFIA eszJ2B0a;

        public MY3jR(AfGFIA afGFIA) {
            this.eszJ2B0a = afGFIA;
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public Object aXYSYCVY(int i10, Continuation continuation) {
            Object objD3penA = AfGFIA.d3penA(this.eszJ2B0a, i10, 0, continuation, 2, null);
            return objD3penA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD3penA : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public float eLbhX59K() {
            return androidx.compose.foundation.lazy.layout.I1KGSb0S.aXYSYCVY(this.eszJ2B0a.jAM6dcNA(), this.eszJ2B0a.rtsRj());
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public int eszJ2B0a() {
            return this.eszJ2B0a.bsO5Vo().osx7Pl0E() + this.eszJ2B0a.bsO5Vo().eLbhX59K();
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public androidx.compose.ui.semantics.AAnYcst ivfTYNl() {
            return new androidx.compose.ui.semantics.AAnYcst(-1, -1);
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public int osx7Pl0E() {
            return this.eszJ2B0a.bsO5Vo().eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? fxz8mb.NUIvmoc.osx7Pl0E(this.eszJ2B0a.bsO5Vo().aXYSYCVY()) : fxz8mb.NUIvmoc.dUI84(this.eszJ2B0a.bsO5Vo().aXYSYCVY());
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public float zDWsfFRp() {
            return androidx.compose.foundation.lazy.layout.I1KGSb0S.eszJ2B0a(this.eszJ2B0a.jAM6dcNA(), this.eszJ2B0a.rtsRj(), this.eszJ2B0a.aXYSYCVY());
        }
    }

    public static final androidx.compose.foundation.lazy.layout.RNKsLmd eszJ2B0a(AfGFIA afGFIA, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1247008005, i10, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridSemanticState (LazySemantics.kt:33)");
        }
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(afGFIA)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.rtsRj(z10)) || (i10 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new MY3jR(afGFIA);
            sFMiYa.z3luKc(objSgXstV);
        }
        MY3jR mY3jR = (MY3jR) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return mY3jR;
    }
}
