package androidx.work;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BgOcqi {
    public final WorkerParameters aXYSYCVY;
    public final Throwable eLbhX59K;
    public final String eszJ2B0a;

    public BgOcqi(String workerClassName, WorkerParameters workerParameters, Throwable throwable) {
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.eszJ2B0a = workerClassName;
        this.aXYSYCVY = workerParameters;
        this.eLbhX59K = throwable;
    }
}
