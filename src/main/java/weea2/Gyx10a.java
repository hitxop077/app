package weea2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a {
    public final androidx.work.XbU7b aXYSYCVY;
    public final String eszJ2B0a;

    public Gyx10a(String workSpecId, androidx.work.XbU7b progress) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.eszJ2B0a = workSpecId;
        this.aXYSYCVY = progress;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final androidx.work.XbU7b eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
