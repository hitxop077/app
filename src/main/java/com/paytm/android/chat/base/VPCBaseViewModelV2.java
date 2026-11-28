package com.paytm.android.chat.base;

import com.paytm.android.chat.base.JQAVH;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\u000e\u001a\u00028\u00002!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/paytm/android/chat/base/VPCBaseViewModelV2;", "Lcom/paytm/android/chat/base/JQAVH;", "STATE", "Lcom/paytm/android/chat/base/BaseViewModel;", "initialState", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/base/JQAVH;Lcom/paytm/android/chat/AAnYcst;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "current", SFMiYa.PARAM_TYPE_UPDATE, "pRC4y", "(Lkotlin/jvm/functions/Function1;)Lcom/paytm/android/chat/base/JQAVH;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "vo5p9AUA", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_state", "Lkotlinx/coroutines/flow/CWlPQz9u;", "gmzPK", "Lkotlinx/coroutines/flow/CWlPQz9u;", "mdZSo", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "state", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VPCBaseViewModelV2<STATE extends JQAVH> extends BaseViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final CWlPQz9u state;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ItX6BnZf _state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCBaseViewModelV2(STATE initialState, com.paytm.android.chat.AAnYcst chatCommunicator) {
        super(chatCommunicator);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(initialState);
        this._state = itX6BnZfEszJ2B0a;
        this.state = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final CWlPQz9u getState() {
        return this.state;
    }

    public final JQAVH pRC4y(Function1 update) {
        Object value;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(update, "update");
        ItX6BnZf itX6BnZf = this._state;
        do {
            value = itX6BnZf.getValue();
            objInvoke = update.invoke(value);
        } while (!itX6BnZf.compareAndSet(value, objInvoke));
        return (JQAVH) objInvoke;
    }
}
