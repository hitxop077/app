package androidx.work.impl;

import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface FsJiNjAN {
    default void aXYSYCVY(RkdvoZ workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        eLbhX59K(workSpecId, null);
    }

    void eLbhX59K(RkdvoZ rkdvoZ, WorkerParameters.MY3jR mY3jR);

    default void eszJ2B0a(RkdvoZ workSpecId, int i10) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        zDWsfFRp(workSpecId, i10);
    }

    default void ivfTYNl(RkdvoZ workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        zDWsfFRp(workSpecId, -512);
    }

    void zDWsfFRp(RkdvoZ rkdvoZ, int i10);
}
