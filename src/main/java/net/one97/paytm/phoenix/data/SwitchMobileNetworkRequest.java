package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/phoenix/data/SwitchMobileNetworkRequest;", "", "func", "Lnet/one97/paytm/phoenix/data/NetworkBindingFunc;", "onResult", "Lkotlin/Function1;", "", "", "<init>", "(Lnet/one97/paytm/phoenix/data/NetworkBindingFunc;Lkotlin/jvm/functions/Function1;)V", "getFunc", "()Lnet/one97/paytm/phoenix/data/NetworkBindingFunc;", "getOnResult", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SwitchMobileNetworkRequest {
    public static final int $stable = 0;
    private final NetworkBindingFunc func;
    private final Function1<Boolean, Unit> onResult;

    /* JADX WARN: Multi-variable type inference failed */
    public SwitchMobileNetworkRequest(NetworkBindingFunc func, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.func = func;
        this.onResult = onResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SwitchMobileNetworkRequest copy$default(SwitchMobileNetworkRequest switchMobileNetworkRequest, NetworkBindingFunc networkBindingFunc, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            networkBindingFunc = switchMobileNetworkRequest.func;
        }
        if ((i10 & 2) != 0) {
            function1 = switchMobileNetworkRequest.onResult;
        }
        return switchMobileNetworkRequest.copy(networkBindingFunc, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NetworkBindingFunc getFunc() {
        return this.func;
    }

    public final Function1<Boolean, Unit> component2() {
        return this.onResult;
    }

    public final SwitchMobileNetworkRequest copy(NetworkBindingFunc func, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        return new SwitchMobileNetworkRequest(func, onResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwitchMobileNetworkRequest)) {
            return false;
        }
        SwitchMobileNetworkRequest switchMobileNetworkRequest = (SwitchMobileNetworkRequest) other;
        return this.func == switchMobileNetworkRequest.func && Intrinsics.areEqual(this.onResult, switchMobileNetworkRequest.onResult);
    }

    public final NetworkBindingFunc getFunc() {
        return this.func;
    }

    public final Function1<Boolean, Unit> getOnResult() {
        return this.onResult;
    }

    public int hashCode() {
        return (this.func.hashCode() * 31) + this.onResult.hashCode();
    }

    public String toString() {
        return "SwitchMobileNetworkRequest(func=" + this.func + ", onResult=" + this.onResult + ")";
    }
}
