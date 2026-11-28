package net.one97.storefront.threading;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Task {
    private Task() {
    }

    public static void runOnComputation(Runnable runnable) {
        WorkExecutorImpl.getInstance().executeOnComputationThread(runnable);
    }

    public static void runOnIOThread(Runnable runnable) {
        WorkExecutorImpl.getInstance().executeOnIOThread(runnable);
    }

    public static void runOnMainThread(Runnable runnable) {
        WorkExecutorImpl.getInstance().executeOnMainThread(runnable);
    }
}
