package weea2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public MY3jR(String workSpecId, String prerequisiteId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        Intrinsics.checkNotNullParameter(prerequisiteId, "prerequisiteId");
        this.eszJ2B0a = workSpecId;
        this.aXYSYCVY = prerequisiteId;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
