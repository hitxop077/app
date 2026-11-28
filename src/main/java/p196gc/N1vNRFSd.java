package p196gc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final void aXYSYCVY(String stage, String detail) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        eszJ2B0a("load", stage, detail);
    }

    public final String eszJ2B0a(String str, String str2, String str3) {
        if (str3.length() == 0) {
            return str + " stage=" + str2;
        }
        return str + " stage=" + str2 + " " + str3;
    }
}
