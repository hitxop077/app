package p762z5;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements XbU7b {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final boolean eszJ2B0a(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new File(path).exists();
    }
}
