package androidx.fragment.app;

import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.VaiTyLF;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BgOcqi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_createViewModelLazy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Fragment fragment) {
            super(0);
            this.$this_createViewModelLazy = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_createViewModelLazy.getDefaultViewModelProviderFactory();
        }
    }

    public static final Lazy aXYSYCVY(Fragment fragment, KClass kClass, Function0 function0, Function0 function1, Function0 function2) {
        if (function2 == null) {
            function2 = new MY3jR(fragment);
        }
        return new D4KLUvX(kClass, function0, function2, function1);
    }

    public static final VaiTyLF eLbhX59K(Lazy lazy) {
        return (VaiTyLF) lazy.getValue();
    }
}
