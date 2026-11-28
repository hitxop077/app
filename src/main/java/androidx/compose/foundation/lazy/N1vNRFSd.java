package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.I1KGSb0S;
import androidx.compose.foundation.lazy.layout.RNKsLmd;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ PGzD6265 eszJ2B0a;

        public MY3jR(PGzD6265 pGzD6265, boolean z10) {
            this.eszJ2B0a = pGzD6265;
            this.aXYSYCVY = z10;
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public Object aXYSYCVY(int i10, Continuation continuation) {
            Object objMyMyVU = PGzD6265.myMyVU(this.eszJ2B0a, i10, 0, continuation, 2, null);
            return objMyMyVU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMyMyVU : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public float eLbhX59K() {
            return I1KGSb0S.aXYSYCVY(this.eszJ2B0a.rtsRj(), this.eszJ2B0a.oyaOvpOs());
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public int eszJ2B0a() {
            return this.eszJ2B0a.c1pvtY().osx7Pl0E() + this.eszJ2B0a.c1pvtY().eLbhX59K();
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public androidx.compose.ui.semantics.AAnYcst ivfTYNl() {
            return this.aXYSYCVY ? new androidx.compose.ui.semantics.AAnYcst(-1, 1) : new androidx.compose.ui.semantics.AAnYcst(1, -1);
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public int osx7Pl0E() {
            return this.eszJ2B0a.c1pvtY().eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? fxz8mb.NUIvmoc.osx7Pl0E(this.eszJ2B0a.c1pvtY().aXYSYCVY()) : fxz8mb.NUIvmoc.dUI84(this.eszJ2B0a.c1pvtY().aXYSYCVY());
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public float zDWsfFRp() {
            return I1KGSb0S.eszJ2B0a(this.eszJ2B0a.rtsRj(), this.eszJ2B0a.oyaOvpOs(), this.eszJ2B0a.aXYSYCVY());
        }
    }

    public static final RNKsLmd eszJ2B0a(PGzD6265 pGzD6265, boolean z10) {
        return new MY3jR(pGzD6265, z10);
    }
}
