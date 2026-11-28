package com.paytm.network.sse;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J$\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH&J'\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013"}, d2 = {"Lcom/paytm/network/sse/PaytmSseConnectionListener;", "", "onOpen", "", "onEvent", "id", "", "name", "data", "", "onError", "retryable", "", "cause", "", "responseCode", "", "(ZLjava/lang/Throwable;Ljava/lang/Integer;)V", "onClosed", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaytmSseConnectionListener {
    void onClosed();

    void onError(boolean retryable, Throwable cause, Integer responseCode);

    void onEvent(String id2, String name, byte[] data);

    void onOpen();
}
