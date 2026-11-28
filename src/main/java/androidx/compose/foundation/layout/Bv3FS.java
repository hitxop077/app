package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements Lx1jI {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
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
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.RFQ3AA8 rfq3aa8) {
            super(1);
            this.$alignment$inlined = rfq3aa8;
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

    @Override // androidx.compose.foundation.layout.Lx1jI
    public androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        return jqavh.ivfTYNl(new BoxChildDataElement(rfq3aa8, false, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new MY3jR(rfq3aa8) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a()));
    }

    @Override // androidx.compose.foundation.layout.Lx1jI
    public androidx.compose.ui.JQAVH zPJpxWz(androidx.compose.ui.JQAVH jqavh) {
        return jqavh.ivfTYNl(new BoxChildDataElement(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), true, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new AAnYcst() : androidx.compose.ui.platform.Ctz0A.eszJ2B0a()));
    }
}
