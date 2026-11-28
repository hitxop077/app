package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CWlPQz9u {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ FsJiNjAN $intrinsicSize$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(FsJiNjAN fsJiNjAN) {
            super(1);
            this.$intrinsicSize$inlined = fsJiNjAN;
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
        final /* synthetic */ FsJiNjAN $intrinsicSize$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(FsJiNjAN fsJiNjAN) {
            super(1);
            this.$intrinsicSize$inlined = fsJiNjAN;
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

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, FsJiNjAN fsJiNjAN) {
        return jqavh.ivfTYNl(new IntrinsicWidthElement(fsJiNjAN, true, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new AAnYcst(fsJiNjAN) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a()));
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, FsJiNjAN fsJiNjAN) {
        return jqavh.ivfTYNl(new IntrinsicHeightElement(fsJiNjAN, true, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new MY3jR(fsJiNjAN) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a()));
    }
}
