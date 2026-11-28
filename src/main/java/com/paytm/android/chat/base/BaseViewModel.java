package com.paytm.android.chat.base;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/paytm/android/chat/base/BaseViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "<init>", "(Lcom/paytm/android/chat/AAnYcst;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/IDClkQ0;", "q621agW", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/IDClkQ0;", "njNibPNp", "Lcom/paytm/android/chat/AAnYcst;", "hdY4U1I", "()Lcom/paytm/android/chat/AAnYcst;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final com.paytm.android.chat.AAnYcst chatCommunicator;

    public BaseViewModel(com.paytm.android.chat.AAnYcst chatCommunicator) {
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.chatCommunicator = chatCommunicator;
    }

    public static /* synthetic */ IDClkQ0 wsnPLH(BaseViewModel baseViewModel, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
        }
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return baseViewModel.q621agW(coroutineContext, function2);
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final com.paytm.android.chat.AAnYcst getChatCommunicator() {
        return this.chatCommunicator;
    }

    public final IDClkQ0 q621agW(CoroutineContext context, Function2 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), context.plus(Bv3FS.eszJ2B0a()), null, block, 2, null);
    }
}
