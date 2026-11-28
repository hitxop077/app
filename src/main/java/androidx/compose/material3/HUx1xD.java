package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUx1xD implements FtzTzIH2 {
    public final Function0 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function2<androidx.compose.ui.draw.W7Cnq5, androidx.compose.ui.layout.Jg4Z0Io9, androidx.compose.ui.draw.Bv3FS> $draw;
        final /* synthetic */ HUx1xD this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super androidx.compose.ui.draw.W7Cnq5, ? super androidx.compose.ui.layout.Jg4Z0Io9, androidx.compose.ui.draw.Bv3FS> function2, HUx1xD hUx1xD) {
            super(1);
            this.$draw = function2;
            this.this$0 = hUx1xD;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.draw.Bv3FS invoke(androidx.compose.ui.draw.W7Cnq5 w7Cnq5) {
            return this.$draw.invoke(w7Cnq5, (androidx.compose.ui.layout.Jg4Z0Io9) this.this$0.aXYSYCVY().invoke());
        }
    }

    public HUx1xD(Function0 function0) {
        this.eszJ2B0a = function0;
    }

    public final Function0 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.material3.FtzTzIH2
    public androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function2 function2) {
        return androidx.compose.ui.draw.Lx1jI.eLbhX59K(jqavh, new MY3jR(function2, this));
    }
}
