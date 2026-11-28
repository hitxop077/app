package com.paytmbank.walletnew;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RZgNQ {
    public final Executor aXYSYCVY;
    public final Executor eLbhX59K;
    public final Executor eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Executor {
        public final Handler njNibPNp = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            Intrinsics.checkNotNullParameter(command, "command");
            this.njNibPNp.post(command);
        }
    }

    public RZgNQ() {
        this(null, null, null, 7, null);
    }

    public RZgNQ(Executor diskIO, Executor networkIO, Executor mainThread) {
        Intrinsics.checkNotNullParameter(diskIO, "diskIO");
        Intrinsics.checkNotNullParameter(networkIO, "networkIO");
        Intrinsics.checkNotNullParameter(mainThread, "mainThread");
        this.eszJ2B0a = diskIO;
        this.aXYSYCVY = networkIO;
        this.eLbhX59K = mainThread;
    }

    public /* synthetic */ RZgNQ(Executor executor, Executor executor2, Executor executor3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new SggC3CNl() : executor, (i10 & 2) != 0 ? Executors.newFixedThreadPool(3) : executor2, (i10 & 4) != 0 ? new MY3jR() : executor3);
    }
}
