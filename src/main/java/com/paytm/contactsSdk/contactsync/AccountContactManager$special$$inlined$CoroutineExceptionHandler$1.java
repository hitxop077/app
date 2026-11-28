package com.paytm.contactsSdk.contactsync;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AccountContactManager$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements QChIE25g {
    public AccountContactManager$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.MY3jR mY3jR) {
        super(mY3jR);
    }

    @Override // kotlinx.coroutines.QChIE25g
    public final void handleException(CoroutineContext coroutineContext, Throwable th2) {
        String unused = AccountContactManager.TAG;
        String localizedMessage = th2.getLocalizedMessage();
        if (localizedMessage == null) {
            return;
        }
        Intrinsics.checkNotNull(localizedMessage);
    }
}
