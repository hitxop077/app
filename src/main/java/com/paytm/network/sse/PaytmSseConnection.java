package com.paytm.network.sse;

import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/paytm/network/sse/PaytmSseConnection;", "", "setDeliveryExecutor", "", "executor", "Ljava/util/concurrent/Executor;", "setConnectionListener", "listener", "Lcom/paytm/network/sse/PaytmSseConnectionListener;", "openConnection", "closeConnection", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaytmSseConnection {
    void closeConnection();

    void openConnection();

    void setConnectionListener(PaytmSseConnectionListener listener);

    void setDeliveryExecutor(Executor executor);
}
