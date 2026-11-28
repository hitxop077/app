package M8;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class FUFQHvXg implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
    public final /* synthetic */ Function1 njNibPNp;

    public FUFQHvXg(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.njNibPNp = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.njNibPNp;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.RNKsLmd
    public final /* synthetic */ void onChanged(Object obj) {
        this.njNibPNp.invoke(obj);
    }
}
