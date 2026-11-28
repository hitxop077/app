package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.O0DWnU;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AliKj1I {
    public static final O5Z56VT6 aXYSYCVY = new O5Z56VT6(null, 0, false, 0.0f, new MY3jR(), 0.0f, false, YcaGN.eszJ2B0a(EmptyCoroutineContext.INSTANCE), fxz8mb.XbU7b.aXYSYCVY(1.0f, 0.0f, 2, null), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null), CollectionsKt.emptyList(), 0, 0, 0, false, androidx.compose.foundation.gestures.AliKj1I.Vertical, 0, 0, null);
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(1);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ int $initialFirstVisibleItemIndex;
        final /* synthetic */ int $initialFirstVisibleItemScrollOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, int i11) {
            super(0);
            this.$initialFirstVisibleItemIndex = i10;
            this.$initialFirstVisibleItemScrollOffset = i11;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PGzD6265 invoke() {
            return new PGzD6265(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset);
        }
    }

    public static final PGzD6265 eLbhX59K(int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1470655220, i12, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:80)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = PGzD6265.eImdmIyv.eszJ2B0a();
        boolean z10 = ((((i12 & 14) ^ 6) > 4 && sFMiYa.n84TFkA9(i10)) || (i12 & 6) == 4) | ((((i12 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i11)) || (i12 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new AAnYcst(i10, i11);
            sFMiYa.z3luKc(objSgXstV);
        }
        PGzD6265 pGzD6265 = (PGzD6265) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return pGzD6265;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O0DWnU {
        public final int aXYSYCVY;
        public final Map eLbhX59K = MapsKt.emptyMap();
        public final int eszJ2B0a;

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getHeight() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getWidth() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Map jAM6dcNA() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public void oyaOvpOs() {
        }
    }
}
