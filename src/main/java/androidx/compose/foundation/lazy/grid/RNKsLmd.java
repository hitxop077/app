package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.O0DWnU;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RNKsLmd {
    public static final JmXmcSi eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final List<Pair<Integer, fxz8mb.AAnYcst>> invoke(int i10) {
            return CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ int $initialFirstVisibleItemIndex;
        final /* synthetic */ int $initialFirstVisibleItemScrollOffset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(int i10, int i11) {
            super(0);
            this.$initialFirstVisibleItemIndex = i10;
            this.$initialFirstVisibleItemScrollOffset = i11;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AfGFIA invoke() {
            return new AfGFIA(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset);
        }
    }

    static {
        MY3jR mY3jR = new MY3jR();
        List listEmptyList = CollectionsKt.emptyList();
        androidx.compose.foundation.gestures.AliKj1I aliKj1I = androidx.compose.foundation.gestures.AliKj1I.Vertical;
        eszJ2B0a = new JmXmcSi(null, 0, false, 0.0f, mY3jR, false, YcaGN.eszJ2B0a(EmptyCoroutineContext.INSTANCE), fxz8mb.XbU7b.aXYSYCVY(1.0f, 0.0f, 2, null), 0, AAnYcst.INSTANCE, listEmptyList, 0, 0, 0, false, aliKj1I, 0, 0);
    }

    public static final AfGFIA aXYSYCVY(int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(29186956, i12, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:71)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = AfGFIA.bsO5Vo.eszJ2B0a();
        boolean z10 = ((((i12 & 14) ^ 6) > 4 && sFMiYa.n84TFkA9(i10)) || (i12 & 6) == 4) | ((((i12 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i11)) || (i12 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new RFQ3AA8(i10, i11);
            sFMiYa.z3luKc(objSgXstV);
        }
        AfGFIA afGFIA = (AfGFIA) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return afGFIA;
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
