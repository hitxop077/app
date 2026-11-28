package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.RNKsLmd;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ AliKj1I eszJ2B0a;

        public MY3jR(AliKj1I aliKj1I, boolean z10) {
            this.eszJ2B0a = aliKj1I;
            this.aXYSYCVY = z10;
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public Object aXYSYCVY(int i10, Continuation continuation) {
            Object objWZvYQ = AliKj1I.wZvYQ(this.eszJ2B0a, i10, 0.0f, continuation, 2, null);
            return objWZvYQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWZvYQ : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public float eLbhX59K() {
            return LksRT6.eszJ2B0a(this.eszJ2B0a);
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public int eszJ2B0a() {
            return this.eszJ2B0a.wtGiK9b().osx7Pl0E() + this.eszJ2B0a.wtGiK9b().eLbhX59K();
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public androidx.compose.ui.semantics.AAnYcst ivfTYNl() {
            return this.aXYSYCVY ? new androidx.compose.ui.semantics.AAnYcst(this.eszJ2B0a.fk0tr(), 1) : new androidx.compose.ui.semantics.AAnYcst(1, this.eszJ2B0a.fk0tr());
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public int osx7Pl0E() {
            return this.eszJ2B0a.wtGiK9b().eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical ? fxz8mb.NUIvmoc.osx7Pl0E(this.eszJ2B0a.wtGiK9b().aXYSYCVY()) : fxz8mb.NUIvmoc.dUI84(this.eszJ2B0a.wtGiK9b().aXYSYCVY());
        }

        @Override // androidx.compose.foundation.lazy.layout.RNKsLmd
        public float zDWsfFRp() {
            return ItX6BnZf.dUI84(this.eszJ2B0a.wtGiK9b(), this.eszJ2B0a.fk0tr());
        }
    }

    public static final RNKsLmd eszJ2B0a(AliKj1I aliKj1I, boolean z10) {
        return new MY3jR(aliKj1I, z10);
    }
}
