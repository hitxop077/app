package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IDClkQ0 {
    public static final androidx.compose.ui.modifier.Bv3FS eszJ2B0a = androidx.compose.ui.modifier.N1vNRFSd.eszJ2B0a(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Function1 $block$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function1 function1) {
            super(1);
            this.$block$inlined = function1;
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ ANa7XE $insets$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ANa7XE aNa7XE) {
            super(1);
            this.$insets$inlined = aNa7XE;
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ANa7XE invoke() {
            return IvVqPzQ.eszJ2B0a(0, 0, 0, 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function3 {
        final /* synthetic */ ANa7XE $insets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ANa7XE aNa7XE) {
            super(3);
            this.$insets = aNa7XE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1415685722);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1415685722, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.kt:61)");
            }
            boolean zMTWLV = sFMiYa.mTWLV(this.$insets);
            ANa7XE aNa7XE = this.$insets;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new UvR31Td(aNa7XE);
                sFMiYa.z3luKc(objSgXstV);
            }
            UvR31Td uvR31Td = (UvR31Td) objSgXstV;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return uvR31Td;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function3 {
        final /* synthetic */ Function1<ANa7XE, Unit> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function1<? super ANa7XE, Unit> function1) {
            super(3);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1608161351);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1608161351, i10, -1, "androidx.compose.foundation.layout.onConsumedWindowInsetsChanged.<anonymous> (WindowInsetsPadding.kt:125)");
            }
            boolean zMTWLV = sFMiYa.mTWLV(this.$block);
            Function1<ANa7XE, Unit> function1 = this.$block;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AXWzg4r(function1);
                sFMiYa.z3luKc(objSgXstV);
            }
            AXWzg4r aXWzg4r = (AXWzg4r) objSgXstV;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return aXWzg4r;
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new AAnYcst(function1) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a(), new RFQ3AA8(function1));
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, ANa7XE aNa7XE) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new LNd998w(aNa7XE) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a(), new N1vNRFSd(aNa7XE));
    }

    public static final androidx.compose.ui.modifier.Bv3FS eszJ2B0a() {
        return eszJ2B0a;
    }
}
