package com.paytm.android.pd.base.viewmodel;

import B3.MY3jR;
import O3.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\f\u001a\u00028\u00002\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0002\b\nH\u0004¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001a\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/paytm/android/pd/base/viewmodel/VPDBaseComposeViewModel;", "LB3/MY3jR;", "STATE", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseViewModel;", "initialState", "LO3/RFQ3AA8;", "communicator", "<init>", "(LB3/MY3jR;LO3/RFQ3AA8;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", SFMiYa.PARAM_TYPE_UPDATE, "ueK9oLv", "(Lkotlin/jvm/functions/Function1;)LB3/MY3jR;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "zYD7SXW6", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_state", "Lkotlinx/coroutines/flow/CWlPQz9u;", "xINpNt2d", "Lkotlinx/coroutines/flow/CWlPQz9u;", "n40GqHTQ", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "state", "pRC4y", "()LB3/MY3jR;", "currentState", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VPDBaseComposeViewModel<STATE extends MY3jR> extends VPDBaseViewModel {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final CWlPQz9u state;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final ItX6BnZf _state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDBaseComposeViewModel(STATE initialState, RFQ3AA8 communicator) {
        super(communicator);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(initialState);
        this._state = itX6BnZfEszJ2B0a;
        this.state = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final CWlPQz9u getState() {
        return this.state;
    }

    public final MY3jR pRC4y() {
        return (MY3jR) this.state.getValue();
    }

    public final MY3jR ueK9oLv(Function1 update) {
        Object value;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(update, "update");
        ItX6BnZf itX6BnZf = this._state;
        do {
            value = itX6BnZf.getValue();
            objInvoke = update.invoke(value);
        } while (!itX6BnZf.compareAndSet(value, objInvoke));
        return (MY3jR) objInvoke;
    }
}
