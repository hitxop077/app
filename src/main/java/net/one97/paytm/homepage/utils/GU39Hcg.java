package net.one97.paytm.homepage.utils;

import android.os.AsyncTask;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GU39Hcg {
    public static boolean aXYSYCVY(Runnable runnable, boolean z10) {
        try {
            (z10 ? AsyncTask.THREAD_POOL_EXECUTOR : AsyncTask.SERIAL_EXECUTOR).execute(runnable);
            return true;
        } catch (RejectedExecutionException e10) {
            e10.getMessage();
            return false;
        }
    }

    public static void eszJ2B0a(Runnable runnable) {
        aXYSYCVY(runnable, false);
    }
}
