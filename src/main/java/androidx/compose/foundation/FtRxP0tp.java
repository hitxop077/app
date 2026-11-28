package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FtRxP0tp {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.supclA(xR9Xco, androidx.compose.ui.semantics.XbU7b.zDWsfFRp.eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $steps;
        final /* synthetic */ float $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10) {
            super(1);
            this.$value = f10;
            this.$valueRange = closedFloatingPointRange;
            this.$steps = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.supclA(xR9Xco, new androidx.compose.ui.semantics.XbU7b(((Number) RangesKt.coerceIn(Float.valueOf(this.$value), this.$valueRange)).floatValue(), this.$valueRange, this.$steps));
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10) {
        return androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh, true, new MY3jR(f10, closedFloatingPointRange, i10));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            closedFloatingPointRange = RangesKt.rangeTo(0.0f, 1.0f);
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return aXYSYCVY(jqavh, f10, closedFloatingPointRange, i10);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh) {
        return androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh, true, AAnYcst.INSTANCE);
    }
}
