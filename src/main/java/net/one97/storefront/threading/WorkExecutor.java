package net.one97.storefront.threading;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface WorkExecutor {
    void executeOnComputationThread(Runnable runnable);

    void executeOnIOThread(Runnable runnable);

    void executeOnMainThread(Runnable runnable);

    boolean isMainThread();
}
