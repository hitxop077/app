package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui;

import androidx.lifecycle.RNKsLmd;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DcEmiMobileNumberEligibilityCheckFragment$sam$androidx_lifecycle_Observer$0 implements RNKsLmd, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    public DcEmiMobileNumberEligibilityCheckFragment$sam$androidx_lifecycle_Observer$0(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.RNKsLmd
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
