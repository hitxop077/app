package androidx.compose.ui.focus;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements H8UuVVi, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function1) {
            this.njNibPNp = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof H8UuVVi) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // androidx.compose.ui.focus.H8UuVVi
        public final /* synthetic */ void eszJ2B0a(NUIvmoc nUIvmoc) {
            this.njNibPNp.invoke(nUIvmoc);
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new FocusPropertiesElement(new MY3jR(function1)));
    }
}
